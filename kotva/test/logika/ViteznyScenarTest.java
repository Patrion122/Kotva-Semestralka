package logika;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integrační test celého 44krokového vítězného scénáře z GDD (kapitola 3 a 4).
 * <p>
 * Testuje hru výhradně přes {@link Hra#zpracujPrikaz(String)} bez přímého nastavování stavu.
 * U každého kroku ověří přesný výstupní text, aktuální prostor a obsah batohu
 * a nakonec ověří výhru, konec hry i použití všech 11 herních příkazů.
 */
class ViteznyScenarTest {

    /**
     * Jeden krok scénáře a očekávaný stav po jeho provedení.
     */
    record Krok(String prikaz, String prostor, List<String> batoh, String ocekavanyVystup) {
    }

    static final String CLUN = """
            ČLUN
            Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.
            Východy: dok""";

    static final String DOK_S_KARTOU = """
            DOK 2
            Přistávací modul je prázdný. Člun posádky chybí. U stěny je roztržený štítek.
            Na zemi leží: karta.
            Východy: clun, prstenec""";

    static final String DOK_PRAZDNY = """
            DOK 2
            Přistávací modul je prázdný. Člun posádky chybí. U stěny je roztržený štítek.
            Východy: clun, prstenec""";

    static final String PRSTENEC_ZAVRENY = """
            PRSTENEC
            Kruhová chodba. Na zdi je nouzové schéma. Dveře laboratoře jsou zavřené.
            Východy: dok, kajuty, dilna, velin, sklad, laborator""";

    static final String PRSTENEC_OTEVRENY = """
            PRSTENEC
            Kruhová chodba. Na zdi je nouzové schéma. Dveře laboratoře jsou otevřené.
            Východy: dok, kajuty, dilna, velin, sklad, laborator""";

    static final String KAJUTY_ZAVRENE = """
            KAJUTY
            Dvě kóje, otevřené skříňky a nedopitý hrnek. V jedné kóji je zamčená zásuvka.
            Východy: prstenec, osetrovna""";

    static final String OSETROVNA = """
            OŠETŘOVNA
            Převržené lehátko a skříň s obvazy. U stěny stojí Eva.
            Východy: kajuty""";

    static final String SKLAD_ZAVRENY = """
            SKLAD
            Regály a zelená truhla u zdi. Na víku je číselník.
            Východy: prstenec, sklenik""";

    static final String SKLENIK_PLNY = """
            SKLENÍK
            Vypnuté lampy a suché truhlíky.
            Na zemi leží: rukavice, hadr.
            Východy: sklad""";

    static final String VELIN_BEZ_PROUDU = """
            VELÍN
            Tmavý pult. Obrazovky jsou mrtvé. Uprostřed je rozvodný panel. Dveře komory jsou bez proudu.
            Východy: prstenec, strojovna, komora""";

    static final String VELIN_S_PROUDEM = """
            VELÍN
            Pult svítí nouzově. Rozvodný panel drží pojistku. Dveře komory jsou otevřené.
            Východy: prstenec, strojovna, komora""";

    static final String STROJOVNA = """
            STROJOVNA
            Generátor běží naprázdno. Na zdi je rozvaděč s odklopenými dvířky.
            Východy: velin""";

    static final String LABORATOR = """
            LABORATOŘ
            Nouzové světlo, čidlo s červenou kontrolkou a displej. U zdi je zavřená schránka s nápisem NEOTEVÍRAT.
            Východy: prstenec""";

    static final String DILNA_PRED_PREDANIM = """
            DÍLNA
            Ponk a vnitřní dveře. Zpoza nich je slyšet Marek.
            Východy: prstenec""";

    static final String KOMORA_CERVENA = """
            KOMORA
            Úzká přechodová komora. Na stěně je svorková konzole. Světlo na ní je červené.
            Východy: velin""";

    /** Všech 44 kroků vítězného scénáře přesně podle kapitol 3 a 4 v GDD. */
    static final List<Krok> KROKY = List.of(
            // 1
            new Krok("precist sos", "clun", List.of(),
                    "„Únik. Dok 2. Neotevírej laboratoř.“ Pod tím je čas 03:10 a pak už nic. Signál spadl."),
            // 2
            new Krok("jdi dok", "dok", List.of(), DOK_S_KARTOU),
            // 3
            new Krok("seber karta", "dok", List.of("karta"),
                    "Sebral jsi kartu.\nNeseš: karta.\nObsazeno: 1/3."),
            // 4
            new Krok("jdi prstenec", "prstenec", List.of("karta"), PRSTENEC_ZAVRENY),
            // 5
            new Krok("jdi kajuty", "kajuty", List.of("karta"), KAJUTY_ZAVRENE),
            // 6
            new Krok("jdi osetrovna", "osetrovna", List.of("karta"), OSETROVNA),
            // 7
            new Krok("mluv eva", "osetrovna", List.of("karta"),
                    "„Jsem Eva, ošetřovna. Klíč od zásuvky v kajutách mám u sebe. "
                            + "Kapitán řekl, ať deník nikomu nedávám, ale vy jste záchrana. Nechám ho na zemi.“"),
            // 8
            new Krok("seber klic", "osetrovna", List.of("karta", "klic"),
                    "Sebral jsi klíč.\nNeseš: karta, klic.\nObsazeno: 2/3."),
            // 9
            new Krok("jdi kajuty", "kajuty", List.of("karta", "klic"), KAJUTY_ZAVRENE),
            // 10
            new Krok("pouzij klic zasuvka", "kajuty", List.of("karta"),
                    "Klíč se v zámku otočí a zůstane v něm. Zásuvka je otevřená."),
            // 11
            new Krok("precist denik", "kajuty", List.of("karta"),
                    "03:02 Čidlo v laboratoři hlásí únik. Jen to jedno. "
                            + "03:04 Kapitán: laboratoř neotvírat, jedeme záchranným modulem. "
                            + "03:06 Marek nejde. Zavřel se v dílně a nikomu neotevře, dokud neuvidí důkaz. "
                            + "03:08 Kód truhly ve skladu: 4402."),
            // 12
            new Krok("jdi prstenec", "prstenec", List.of("karta"), PRSTENEC_ZAVRENY),
            // 13
            new Krok("jdi sklad", "sklad", List.of("karta"), SKLAD_ZAVRENY),
            // 14
            new Krok("jdi sklenik", "sklenik", List.of("karta"), SKLENIK_PLNY),
            // 15
            new Krok("seber rukavice", "sklenik", List.of("karta", "rukavice"),
                    "Sebral jsi rukavice.\nNeseš: karta, rukavice.\nObsazeno: 2/3."),
            // 16
            new Krok("jdi sklad", "sklad", List.of("karta", "rukavice"), SKLAD_ZAVRENY),
            // 17
            new Krok("otevri truhla", "sklad", List.of("karta", "rukavice"),
                    "Číselník cvakne. V truhle je nářadí. Vypadlo na zem."),
            // 18
            new Krok("seber naradi", "sklad", List.of("karta", "rukavice", "naradi"),
                    "Sebral jsi nářadí.\nNeseš: karta, rukavice, naradi.\nObsazeno: 3/3."),
            // 19
            new Krok("jdi prstenec", "prstenec", List.of("karta", "rukavice", "naradi"), PRSTENEC_ZAVRENY),
            // 20
            new Krok("jdi velin", "velin", List.of("karta", "rukavice", "naradi"), VELIN_BEZ_PROUDU),
            // 21
            new Krok("jdi strojovna", "strojovna", List.of("karta", "rukavice", "naradi"), STROJOVNA),
            // 22
            new Krok("prozkoumej rozvadec", "strojovna", List.of("karta", "rukavice", "naradi"),
                    "V rozvaděči chybí pojistka. Leží pod ním na zemi."),
            // 23
            new Krok("poloz rukavice", "strojovna", List.of("karta", "naradi"),
                    "Položil jsi rukavice.\nNeseš: karta, naradi.\nObsazeno: 2/3."),
            // 24
            new Krok("seber pojistka", "strojovna", List.of("karta", "naradi", "pojistka"),
                    "Sebral jsi pojistku.\nNeseš: karta, naradi, pojistka.\nObsazeno: 3/3."),
            // 25
            new Krok("jdi velin", "velin", List.of("karta", "naradi", "pojistka"), VELIN_BEZ_PROUDU),
            // 26
            new Krok("pouzij pojistka panel", "velin", List.of("karta", "naradi"),
                    "Pojistku zasuneš. Rozvod naskočí. Dveře laboratoře a komory dostanou proud."),
            // 27
            new Krok("jdi prstenec", "prstenec", List.of("karta", "naradi"), PRSTENEC_ZAVRENY),
            // 28
            new Krok("pouzij karta", "prstenec", List.of("karta", "naradi"),
                    "Zámek laboratoře cvakne. Dveře zůstávají otevřené."),
            // 29
            new Krok("jdi laborator", "laborator", List.of("karta", "naradi"), LABORATOR),
            // 30
            new Krok("pouzij naradi cidlo", "laborator", List.of("karta", "naradi"),
                    "Odšroubuješ kryt. Uvnitř není trhlina ani pěna, jen záznamová karta čidla. Vypadla na zem."),
            // 31
            new Krok("seber zaznam", "laborator", List.of("karta", "naradi", "zaznam"),
                    "Sebral jsi záznam.\nNeseš: karta, naradi, zaznam.\nObsazeno: 3/3."),
            // 32
            new Krok("jdi prstenec", "prstenec", List.of("karta", "naradi", "zaznam"), PRSTENEC_OTEVRENY),
            // 33
            new Krok("jdi dilna", "dilna", List.of("karta", "naradi", "zaznam"), DILNA_PRED_PREDANIM),
            // 34
            new Krok("mluv marek", "dilna", List.of("karta", "naradi", "zaznam"),
                    "„Slyším, že něco neseš. Dej mi ten záznam pode dveře.“"),
            // 35
            new Krok("dej zaznam marek", "dilna", List.of("karta", "naradi"),
                    "„Stejná hodnota pořád dokola. Schránka držela. Čidlo je mrtvé. "
                            + "Svorku ti pustím, ale kód zadáš ty. V komoře, 0310. "
                            + "Do člunu vlezu servisní šachtou, dveře dílny nechám zavřené.“"),
            // 36
            new Krok("jdi prstenec", "prstenec", List.of("karta", "naradi"), PRSTENEC_OTEVRENY),
            // 37
            new Krok("jdi velin", "velin", List.of("karta", "naradi"), VELIN_S_PROUDEM),
            // 38
            new Krok("jdi komora", "komora", List.of("karta", "naradi"), KOMORA_CERVENA),
            // 39
            new Krok("zadej 0310", "komora", List.of("karta", "naradi"),
                    "Konzole pípne. Karanténní svorka povolí. Člun už nic nedrží."),
            // 40
            new Krok("jdi velin", "velin", List.of("karta", "naradi"), VELIN_S_PROUDEM),
            // 41
            new Krok("jdi prstenec", "prstenec", List.of("karta", "naradi"), PRSTENEC_OTEVRENY),
            // 42
            new Krok("jdi dok", "dok", List.of("karta", "naradi"), DOK_PRAZDNY),
            // 43
            new Krok("jdi clun", "clun", List.of("karta", "naradi"), CLUN),
            // 44
            new Krok("odlet", "clun", List.of("karta", "naradi"),
                    "Svorka je volná. Než se odlepíš, v přechodové komoře cvakne poklop "
                            + "a Marek si sedne na sedačku. Nic neříká. Vyhrál jsi.")
    );

    /**
     * Provede zadané kroky a u každého ověří výstup, prostor, batoh a že hra předčasně neskončila.
     *
     * @param hra         instance hry
     * @param kroky       seznam kroků k provedení
     * @param koncitPosledni {@code true}, pokud poslední krok v seznamu hru ukončí
     * @return množina použitých názvů příkazů (první slovo každého kroku)
     */
    static Set<String> provedKroky(Hra hra, List<Krok> kroky, boolean koncitPosledni) {
        HerniPlan plan = hra.getHerniPlan();
        Set<String> pouzitePrikazy = new HashSet<>();
        for (int i = 0; i < kroky.size(); i++) {
            Krok krok = kroky.get(i);
            int cislo = i + 1;
            String vystup = hra.zpracujPrikaz(krok.prikaz());
            pouzitePrikazy.add(krok.prikaz().split("\\s+")[0]);

            assertEquals(krok.ocekavanyVystup(), vystup,
                    "Krok " + cislo + " (" + krok.prikaz() + "): nesedí výstup");
            assertEquals(krok.prostor(), plan.getAktualniProstor().getNazev(),
                    "Krok " + cislo + " (" + krok.prikaz() + "): nesedí prostor");
            List<String> aktualniBatoh = plan.getBatoh().getVeci().stream()
                    .map(Vec::getNazev)
                    .toList();
            assertEquals(krok.batoh(), aktualniBatoh,
                    "Krok " + cislo + " (" + krok.prikaz() + "): nesedí batoh");

            boolean jePosledni = (i == kroky.size() - 1);
            if (!koncitPosledni || !jePosledni) {
                assertFalse(hra.jeKonec(),
                        "Krok " + cislo + " (" + krok.prikaz() + "): hra skončila předčasně");
            }
        }
        return pouzitePrikazy;
    }

    @Test
    void viteznyScenar44Kroku() {
        assertEquals(44, KROKY.size(), "Vítězný scénář musí mít přesně 44 kroků");

        Hra hra = new Hra();
        assertEquals("""
                Stanice Kotva. 03:10, automatické SOS: „Únik. Dok 2. Neotevírej laboratoř.“
                Než jsi doletěl, signál spadl. Jsi přisátý k doku 2. Napiš pomoc.

                ČLUN
                Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.
                Východy: dok""", hra.vratUvitani());

        Set<String> pouzitePrikazy = provedKroky(hra, KROKY, true);

        HerniPlan plan = hra.getHerniPlan();
        assertTrue(hra.jeKonec(), "Po 44. kroku musí hra skončit");
        assertTrue(plan.isVyhra(), "Po 44. kroku musí být nastavena výhra");
        assertFalse(plan.isProhra(), "Při výhře nesmí být nastavena prohra");

        Set<String> ocekavanePrikazy = Set.of(
                "jdi", "seber", "poloz", "prozkoumej", "precist",
                "pouzij", "otevri", "mluv", "dej", "zadej", "odlet"
        );
        assertEquals(ocekavanePrikazy, pouzitePrikazy,
                "Vítězný scénář musí použít právě všech 11 herních příkazů");
    }
}
