package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy příkazů {@code uloz} a {@code nacti}. Hra se ovládá jen příkazy,
 * jako by ji hrál hráč. Každý test ukládá do vlastní dočasné složky.
 */
class UkladaniHryTest {

    /** Kroky 1–39 vítězného scénáře z GDD: hráč stojí v komoře a svorka je volná. */
    private static final List<String> SCENAR_DO_SVORKY = List.of(
            "precist sos", "jdi dok", "seber karta", "jdi prstenec", "jdi kajuty", "jdi osetrovna",
            "mluv eva", "seber klic", "jdi kajuty", "pouzij klic zasuvka", "precist denik",
            "jdi prstenec", "jdi sklad", "jdi sklenik", "seber rukavice", "jdi sklad", "otevri truhla",
            "seber naradi", "jdi prstenec", "jdi velin", "jdi strojovna", "prozkoumej rozvadec",
            "poloz rukavice", "seber pojistka", "jdi velin", "pouzij pojistka panel", "jdi prstenec",
            "pouzij karta", "jdi laborator", "pouzij naradi cidlo", "seber zaznam", "jdi prstenec",
            "jdi dilna", "mluv marek", "dej zaznam marek", "jdi prstenec", "jdi velin", "jdi komora",
            "zadej 0310");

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

    @Test
    void nactiVratiHruDoUlozenehoStavu() {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("seber karta");
        hra.zpracujPrikaz("jdi prstenec");
        assertEquals("Hra uložena do save.txt.", hra.zpracujPrikaz("uloz"));

        // hráč hraje dál a něco změní
        hra.zpracujPrikaz("jdi kajuty");
        hra.zpracujPrikaz("poloz karta");

        assertTrue(hra.zpracujPrikaz("nacti").startsWith("Hra načtena.\nPRSTENEC"));
        assertEquals("prstenec", plan.getAktualniProstor().getNazev());
        assertTrue(plan.getBatoh().obsahuje("karta"));
        assertTrue(plan.getProstor("kajuty").getVeciNaZemi().isEmpty());
    }

    @Test
    void ulozenaHraSeDaDohratPoNovemSpusteni() {
        SCENAR_DO_SVORKY.forEach(hra::zpracujPrikaz);
        hra.zpracujPrikaz("uloz");

        // nové spuštění: načte se uložený postup a hra jde dohrát
        Hra nova = new Hra(soubor);
        nova.zpracujPrikaz("nacti");
        assertEquals("komora", nova.getHerniPlan().getAktualniProstor().getNazev());
        List.of("jdi velin", "jdi prstenec", "jdi dok", "jdi clun", "odlet").forEach(nova::zpracujPrikaz);

        assertTrue(nova.getHerniPlan().isVyhra());
        assertTrue(nova.jeKonec());
    }

    @Test
    void nactiBezUlozeneHry() {
        hra.zpracujPrikaz("jdi dok");
        assertEquals("Žádná uložená hra.", hra.zpracujPrikaz("nacti"));
        assertEquals("dok", plan.getAktualniProstor().getNazev());
    }

    /**
     * Hráč ručně upraví {@code save.txt}. Hra soubor odmítne a zůstane, jak byla.
     */
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "neplatná hodnota,          proud ne,       proud mozna",
            "chybějící řádek,           svorka drzi,    ''",
            "podvod: volná svorka,      svorka drzi,    svorka volna",
            "podvod: nářadí bez truhly, inventar karta, 'inventar karta,naradi'"
    })
    void upravenySouborHruNezmeni(String popis, String puvodniRadek, String novyRadek) throws IOException {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("seber karta");
        hra.zpracujPrikaz("uloz");
        hra.zpracujPrikaz("jdi prstenec");

        List<String> radky = Files.readAllLines(soubor, StandardCharsets.UTF_8);
        radky.replaceAll(radek -> radek.equals(puvodniRadek) ? novyRadek : radek);
        Files.write(soubor, radky, StandardCharsets.UTF_8);

        assertEquals("Uložená hra je poškozená.", hra.zpracujPrikaz("nacti"));
        assertEquals("prstenec", plan.getAktualniProstor().getNazev());
        assertEquals("Neseš: karta.\nObsazeno: 1/3.", plan.getBatoh().vypis());
        assertFalse(plan.isSvorkaVolna());
    }
}
