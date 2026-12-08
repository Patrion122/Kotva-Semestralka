package logika;

import io.PoskozenaHraException;
import io.UkladaniHry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy příkazů {@code uloz} a {@code nacti} a kontroly souboru {@code save.txt}.
 * Každý test ukládá do vlastní dočasné složky.
 */
class UkladaniHryTest {

    /** Uložená nová hra: hráč na člunu, prázdný batoh, výchozí věci na zemi. */
    private static final String NOVA_HRA = String.join("\n",
            "misto clun",
            "inventar prazdny",
            "zem dok:karta",
            "zem sklenik:rukavice,hadr",
            "klic neni",
            "pojistka neni",
            "zasuvka zavrena",
            "denik neprecten",
            "proud ne",
            "truhla zavrena",
            "laborator zavrena",
            "kryt nahore",
            "zaznam neni",
            "svorka drzi") + "\n";

    private static final String POSKOZENA = "Uložená hra je poškozená.";

    @TempDir
    Path slozka;

    private Path soubor;
    private Hra hra;
    private HerniPlan plan;

    @BeforeEach
    void setUp() {
        soubor = slozka.resolve("save.txt");
        hra = new Hra(soubor);
        plan = hra.getHerniPlan();
    }

    private void zapis(String obsah) throws IOException {
        Files.writeString(soubor, obsah, StandardCharsets.UTF_8);
    }

    // ------------------------------------------------------------------ uloz

    private List<String> radkySouboru() throws IOException {
        // konce řádků se liší podle systému, proto se porovnávají řádky
        return Files.readAllLines(soubor, StandardCharsets.UTF_8);
    }

    @Test
    void ulozeniNoveHryMaPresnyFormat() throws IOException {
        assertEquals("Hra uložena do save.txt.", hra.zpracujPrikaz("uloz"));
        assertEquals(List.of(NOVA_HRA.split("\n")), radkySouboru());
    }

    @Test
    void ulozeniPrepiseStarySoubor() throws IOException {
        zapis("cokoli stareho");
        hra.zpracujPrikaz("uloz");
        assertEquals(List.of(NOVA_HRA.split("\n")), radkySouboru());
    }

    @Test
    void ulozeniDoSlozkyMistoSouboruSeNepovede() {
        Hra spatna = new Hra(slozka);
        assertEquals("Hru se nepodařilo uložit.", spatna.zpracujPrikaz("uloz"));
    }

    // ------------------------------------------------------------------ uloz + nacti

    @Test
    void ulozeniANacteniZachovaStav() {
        // rozehraná hra: proud jde, truhla otevřená, karta a nářadí v batohu
        plan.getProstor("dok").odeberVec("karta");
        plan.getBatoh().pridej(plan.getVec("karta"));
        plan.getBatoh().pridej(plan.getVec("naradi"));
        plan.getProstor("sklenik").odeberVec("hadr");
        plan.getProstor("sklad").polozVec(plan.getVec("hadr"));
        plan.setKlicStav(StavVeci.SPOTREBOVAN);
        plan.setZasuvkaOtevrena(true);
        plan.setDenikPrecten(true);
        plan.setTruhlaOtevrena(true);
        plan.setPojistkaStav(StavVeci.SPOTREBOVAN);
        plan.setProud(true);
        plan.setAktualniProstor(plan.getProstor("velin"));
        assertEquals("Hra uložena do save.txt.", hra.zpracujPrikaz("uloz"));

        Hra nova = new Hra(soubor);
        HerniPlan novyPlan = nova.getHerniPlan();
        String odpoved = nova.zpracujPrikaz("nacti");
        // popis velínu se počítá až po načtení, kdy už jde proud
        assertEquals("Hra načtena.\n" + novyPlan.getProstor("velin").dlouhyPopis(), odpoved);
        assertTrue(odpoved.contains("Pult svítí nouzově."));

        assertEquals("velin", novyPlan.getAktualniProstor().getNazev());
        assertEquals("Neseš: karta, naradi.\nObsazeno: 2/3.", novyPlan.getBatoh().vypis());
        assertTrue(novyPlan.getProstor("dok").getVeciNaZemi().isEmpty());
        assertTrue(novyPlan.getProstor("sklad").najdiVecNaZemi("hadr").isPresent());
        assertEquals(StavVeci.SPOTREBOVAN, novyPlan.getKlicStav());
        assertEquals(StavVeci.SPOTREBOVAN, novyPlan.getPojistkaStav());
        assertTrue(novyPlan.isZasuvkaOtevrena());
        assertTrue(novyPlan.isDenikPrecten());
        assertTrue(novyPlan.isTruhlaOtevrena());
        assertTrue(novyPlan.isProud());
        assertFalse(novyPlan.isLaboratorOtevrena());

        // znovu uložená načtená hra dá stejný soubor
        UkladaniHry ukladani = new UkladaniHry(soubor);
        assertEquals(ukladani.vytvorRadky(plan), ukladani.vytvorRadky(novyPlan));
    }

    @Test
    void nacteniVraciHraceDoUlozenehoMista() {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("seber karta");
        hra.zpracujPrikaz("uloz");
        hra.zpracujPrikaz("jdi prstenec");
        hra.zpracujPrikaz("poloz karta");

        String odpoved = hra.zpracujPrikaz("nacti");
        assertTrue(odpoved.startsWith("Hra načtena.\nDOK 2\n"));
        assertEquals("dok", plan.getAktualniProstor().getNazev());
        assertTrue(plan.getBatoh().obsahuje("karta"));
        assertTrue(plan.getProstor("prstenec").getVeciNaZemi().isEmpty());
    }

    @Test
    void souborSBomZPoznamkovehoBlokuSeNacte() throws IOException {
        zapis("﻿" + NOVA_HRA.replace("misto clun", "misto dok"));
        assertTrue(hra.zpracujPrikaz("nacti").startsWith("Hra načtena.\nDOK 2"));
    }

    // ------------------------------------------------------------------ chybějící a poškozený soubor

    @Test
    void chybejiciSoubor() {
        assertEquals("Žádná uložená hra.", hra.zpracujPrikaz("nacti"));
        assertEquals("clun", plan.getAktualniProstor().getNazev());
    }

    @Test
    void souborKteryNeniUtf8() throws IOException {
        Files.write(soubor, new byte[] {'m', 'i', 's', 't', 'o', ' ', (byte) 0xC3, (byte) 0x28});
        assertEquals(POSKOZENA, hra.zpracujPrikaz("nacti"));
    }

    /**
     * Poškozené soubory: popis, obsah souboru a část důvodu, kterou musí kontrola nahlásit.
     */
    static Stream<Arguments> poskozeneSoubory() {
        return Stream.of(
                Arguments.of("prázdný soubor", "", "chybí povinný řádek"),
                Arguments.of("chybí řádek", NOVA_HRA.replace("svorka drzi\n", ""), "chybí povinný řádek"),
                Arguments.of("zdvojený řádek", NOVA_HRA + "proud ne\n", "zdvojený řádek proud"),
                Arguments.of("neznámý řádek", NOVA_HRA + "zivoty 3\n", "neznámý řádek"),
                Arguments.of("řádek bez hodnoty", NOVA_HRA + "proud\n", "řádek bez hodnoty"),
                Arguments.of("neznámé místo", NOVA_HRA.replace("misto clun", "misto kuchyne"), "neznámé místo"),
                Arguments.of("neplatná hodnota", NOVA_HRA.replace("proud ne", "proud mozna"), "neplatná hodnota proud"),
                Arguments.of("neznámá věc", NOVA_HRA.replace("inventar prazdny", "inventar mec"), "neznámá věc"),
                Arguments.of("prázdný řádek zem", NOVA_HRA + "zem sklad:\n", "neznámá věc"),
                Arguments.of("zem v neznámém prostoru", NOVA_HRA.replace("zem dok", "zem kuchyne"), "neznámý prostor"),
                Arguments.of("dva řádky zem pro jeden prostor", NOVA_HRA + "zem dok:hadr\n", "víc řádků zem"),
                Arguments.of("víc než 3 věci v batohu", NOVA_HRA
                        .replace("inventar prazdny", "inventar karta,rukavice,hadr,naradi")
                        .replace("zem dok:karta\n", "")
                        .replace("zem sklenik:rukavice,hadr\n", ""), "víc než 3"),
                Arguments.of("věc dvakrát", NOVA_HRA.replace("inventar prazdny", "inventar karta"), "vícekrát"),
                Arguments.of("chybí karta", NOVA_HRA.replace("zem dok:karta\n", ""), "karta chybí"),
                Arguments.of("nářadí bez otevřené truhly", NOVA_HRA.replace("zem dok:karta", "zem dok:karta,naradi"),
                        "nářadí neodpovídá truhle"),
                Arguments.of("klíč v batohu, který tam není", NOVA_HRA.replace("klic neni", "klic inventar"),
                        "klic neodpovídá batohu"),
                Arguments.of("pojistka na zemi, která tam není", NOVA_HRA.replace("pojistka neni", "pojistka zeme"),
                        "pojistka neodpovídá zemi"),
                Arguments.of("otevřená zásuvka bez klíče", NOVA_HRA.replace("zasuvka zavrena", "zasuvka otevrena"),
                        "zásuvka neodpovídá klíči"),
                Arguments.of("proud bez pojistky", NOVA_HRA.replace("proud ne", "proud ano"),
                        "proud neodpovídá pojistce"),
                Arguments.of("kryt dole bez záznamu", NOVA_HRA.replace("kryt nahore", "kryt dole"),
                        "kryt neodpovídá záznamu"),
                Arguments.of("deník bez otevřené zásuvky", NOVA_HRA.replace("denik neprecten", "denik precten"),
                        "deník přečtený bez otevřené zásuvky"),
                Arguments.of("truhla bez deníku", NOVA_HRA
                        .replace("zem dok:karta", "zem dok:karta,naradi")
                        .replace("truhla zavrena", "truhla otevrena"), "truhla otevřená bez přečteného deníku"),
                Arguments.of("laboratoř bez proudu", NOVA_HRA.replace("laborator zavrena", "laborator otevrena"),
                        "laboratoř otevřená bez proudu"),
                Arguments.of("svorka bez Marka", NOVA_HRA.replace("svorka drzi", "svorka volna"),
                        "svorka volná bez Marka"),
                Arguments.of("hráč v zavřené laboratoři", NOVA_HRA.replace("misto clun", "misto laborator"),
                        "zavřené laboratoři"),
                Arguments.of("hráč v komoře bez proudu", NOVA_HRA.replace("misto clun", "misto komora"),
                        "komoře bez proudu"));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("poskozeneSoubory")
    void poskozenySouborHruNezmeni(String popis, String obsah, String duvod) throws IOException {
        // kontrola nahlásí ten správný důvod
        PoskozenaHraException chyba = assertThrows(PoskozenaHraException.class,
                () -> new UkladaniHry(soubor).zkontroluj(List.of(obsah.split("\n")), plan));
        assertTrue(chyba.getMessage().contains(duvod), "čekal jsem '" + duvod + "', ale je: " + chyba.getMessage());

        // rozehraná hra se po nacti nezmění ani částečně
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("seber karta");
        zapis(obsah);
        assertEquals(POSKOZENA, hra.zpracujPrikaz("nacti"));
        assertEquals("dok", plan.getAktualniProstor().getNazev());
        assertEquals("Neseš: karta.\nObsazeno: 1/3.", plan.getBatoh().vypis());
        assertTrue(plan.getProstor("dok").getVeciNaZemi().isEmpty());
        assertEquals(2, plan.getProstor("sklenik").getVeciNaZemi().size());
        assertFalse(plan.isProud());
    }
}
