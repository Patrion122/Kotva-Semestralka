package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy postav Eva a Marek a příkazů {@code mluv} a {@code dej}.
 * <p>
 * Stav, který vzniká v částech kolegů (záznam, zásuvka, svorka), se nastavuje
 * přímo přes settery a katalog v {@link HerniPlan}.
 */
class PostavyMluvDejTest {

    private static final String EVA_PRVNI = "„Jsem Eva, ošetřovna. Klíč od zásuvky v kajutách mám u sebe. "
            + "Kapitán řekl, ať deník nikomu nedávám, ale vy jste záchrana. Nechám ho na zemi.“";
    private static final String EVA_KLIC_UZ_MAS = "„Klíč už máš. Deník je v kajutách, v zásuvce.“";
    private static final String EVA_ZASUVKA = "„Zásuvka je otevřená. "
            + "Já odsud nejdu, dokud neuvidím, že poplach byl falešný.“";
    private static final String EVA_ODMITNUTI = "„To si nech. Já nic nepotřebuju.“";

    private static final String MAREK_UVOD = "Zpoza dveří: „Jestli jsi záchrana, laboratoř neotvírej. "
            + "Čidlo řve od tří. Já odsud nevylezu, dokud neuvidím záznam z čidla. Pode dveře. Nikam nejdu.“";
    private static final String MAREK_NESES = "„Slyším, že něco neseš. Dej mi ten záznam pode dveře.“";
    private static final String MAREK_MA_ZAZNAM = "„Záznam sedí. Čidlo lže. Svorku ti pustím, "
            + "ale kód musíš zadat ty. V komoře, 0310. Dveře dílny nechám zavřené.“";
    private static final String MAREK_SVORKA = "„Svorka je volná. Běž na člun a odleť, já tam budu.“";
    private static final String MAREK_PREVZETI = "„Stejná hodnota pořád dokola. Schránka držela. "
            + "Čidlo je mrtvé. Svorku ti pustím, ale kód zadáš ty. V komoře, 0310. "
            + "Do člunu vlezu servisní šachtou, dveře dílny nechám zavřené.“";
    private static final String MAREK_ODMITNUTI = "„To si nevezmu. Chci záznam z čidla.“";

    private Hra hra;
    private HerniPlan plan;

    @BeforeEach
    void setUp() {
        hra = new Hra();
        plan = hra.getHerniPlan();
    }

    private void postavHraceDo(String prostor) {
        plan.setAktualniProstor(plan.getProstor(prostor));
    }

    private void dejDoBatohu(String... veci) {
        for (String vec : veci) {
            plan.getBatoh().pridej(plan.getVec(vec));
        }
    }

    private List<String> veciNaZemi(String prostor) {
        return plan.getProstor(prostor).getVeciNaZemi().stream().map(Vec::getNazev).toList();
    }

    // ------------------------------------------------------------------ mluv: obecné

    @Test
    void mluvBezParametru() {
        assertEquals("S kým mám mluvit?", hra.zpracujPrikaz("mluv"));
    }

    @Test
    void mluvNeznamaPostava() {
        postavHraceDo("osetrovna");
        assertEquals("Takovou postavu tu nevidíš.", hra.zpracujPrikaz("mluv kapitan"));
        assertEquals("Takovou postavu tu nevidíš.", hra.zpracujPrikaz("mluv rozvadec"));
        assertEquals("Takovou postavu tu nevidíš.", hra.zpracujPrikaz("mluv karta"));
    }

    @Test
    void mluvSPrilisMnohaSlovy() {
        postavHraceDo("osetrovna");
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("mluv eva marek"));
    }

    @Test
    void mluvVeSpatneMistnosti() {
        assertEquals("Eva tu není.", hra.zpracujPrikaz("mluv eva"));
        assertEquals("Marek tu není.", hra.zpracujPrikaz("mluv marek"));
        postavHraceDo("dilna");
        assertEquals("Eva tu není.", hra.zpracujPrikaz("mluv eva"));
        postavHraceDo("osetrovna");
        assertEquals("Marek tu není.", hra.zpracujPrikaz("mluv marek"));
        assertEquals(StavVeci.NENI, plan.getKlicStav());
    }

    @Test
    void mluvNezalziNaVelikostiPismen() {
        postavHraceDo("osetrovna");
        assertEquals(EVA_PRVNI, hra.zpracujPrikaz("Mluv EVA"));
    }

    // ------------------------------------------------------------------ Eva

    @Test
    void evaPrvniRozhovorPolozKlicNaZem() {
        postavHraceDo("osetrovna");
        assertEquals(StavVeci.NENI, plan.getKlicStav());
        assertEquals(EVA_PRVNI, hra.zpracujPrikaz("mluv eva"));
        assertEquals(StavVeci.ZEME, plan.getKlicStav());
        assertEquals(List.of("klic"), veciNaZemi("osetrovna"));
        assertEquals("""
                OŠETŘOVNA
                Převržené lehátko a skříň s obvazy. U stěny stojí Eva.
                Na zemi leží: klic.
                Východy: kajuty""", hra.zpracujPrikaz("prozkoumej"));
    }

    @Test
    void evaKlicUzNaZemiNeboVBatohu() {
        postavHraceDo("osetrovna");
        hra.zpracujPrikaz("mluv eva");
        assertEquals(EVA_KLIC_UZ_MAS, hra.zpracujPrikaz("mluv eva"));
        assertEquals(List.of("klic"), veciNaZemi("osetrovna"));

        hra.zpracujPrikaz("seber klic");
        assertEquals(StavVeci.INVENTAR, plan.getKlicStav());
        assertEquals(EVA_KLIC_UZ_MAS, hra.zpracujPrikaz("mluv eva"));
        assertTrue(veciNaZemi("osetrovna").isEmpty());
        assertEquals(1, plan.getBatoh().getPocet());
    }

    @Test
    void evaKlicPolozenyJindeNevytvoriDruhy() {
        postavHraceDo("osetrovna");
        hra.zpracujPrikaz("mluv eva");
        hra.zpracujPrikaz("seber klic");
        hra.zpracujPrikaz("jdi kajuty");
        hra.zpracujPrikaz("poloz klic");
        hra.zpracujPrikaz("jdi osetrovna");
        assertEquals(EVA_KLIC_UZ_MAS, hra.zpracujPrikaz("mluv eva"));
        assertTrue(veciNaZemi("osetrovna").isEmpty());
        assertEquals(List.of("klic"), veciNaZemi("kajuty"));
    }

    @Test
    void evaPoOtevreniZasuvky() {
        postavHraceDo("osetrovna");
        hra.zpracujPrikaz("mluv eva");
        plan.getProstor("osetrovna").odeberVec("klic");
        plan.setKlicStav(StavVeci.SPOTREBOVAN);
        plan.setZasuvkaOtevrena(true);
        assertEquals(EVA_ZASUVKA, hra.zpracujPrikaz("mluv eva"));
        assertTrue(veciNaZemi("osetrovna").isEmpty());
        assertEquals(StavVeci.SPOTREBOVAN, plan.getKlicStav());
    }

    @Test
    void evaOdmitneKazdouVec() {
        postavHraceDo("osetrovna");
        dejDoBatohu("karta", "zaznam");
        assertEquals(EVA_ODMITNUTI, hra.zpracujPrikaz("dej karta eva"));
        assertEquals(EVA_ODMITNUTI, hra.zpracujPrikaz("dej zaznam eva"));
        assertTrue(plan.getBatoh().obsahuje("karta"));
        assertTrue(plan.getBatoh().obsahuje("zaznam"));
        assertEquals(StavVeci.INVENTAR, plan.getZaznamStav());
        assertTrue(veciNaZemi("osetrovna").isEmpty());
    }

    @Test
    void prozkoumejEvu() {
        postavHraceDo("osetrovna");
        assertEquals("Eva z ošetřovny. Stojí u zdi a čeká, až na ni někdo promluví.",
                hra.zpracujPrikaz("prozkoumej eva"));
        postavHraceDo("kajuty");
        assertEquals("To tady nevidíš.", hra.zpracujPrikaz("prozkoumej eva"));
    }

    @Test
    void evaNejdeSebratAniPolozit() {
        postavHraceDo("osetrovna");
        assertEquals("To neuneseš.", hra.zpracujPrikaz("seber eva"));
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("poloz eva"));
        assertEquals(0, plan.getBatoh().getPocet());
        postavHraceDo("kajuty");
        assertEquals("To tady není.", hra.zpracujPrikaz("seber eva"));
    }

    // ------------------------------------------------------------------ Marek: mluv

    @Test
    void marekUvodBezZaznamu() {
        postavHraceDo("dilna");
        assertEquals(MAREK_UVOD, hra.zpracujPrikaz("mluv marek"));
    }

    @Test
    void marekUvodKdyzZaznamLeziNaZemi() {
        plan.getProstor("laborator").polozVec(plan.getVec("zaznam"));
        postavHraceDo("dilna");
        assertEquals(StavVeci.ZEME, plan.getZaznamStav());
        assertEquals(MAREK_UVOD, hra.zpracujPrikaz("mluv marek"));
    }

    @Test
    void marekKdyzHracNeseZaznam() {
        dejDoBatohu("karta", "naradi", "zaznam");
        postavHraceDo("dilna");
        assertEquals(MAREK_NESES, hra.zpracujPrikaz("mluv marek"));
        assertTrue(plan.getBatoh().obsahuje("zaznam"));
        assertEquals(StavVeci.INVENTAR, plan.getZaznamStav());
    }

    @Test
    void marekPoPredaniSvorkaDrzi() {
        plan.setZaznamStav(StavVeci.MAREK);
        postavHraceDo("dilna");
        assertEquals(MAREK_MA_ZAZNAM, hra.zpracujPrikaz("mluv marek"));
        assertFalse(plan.isSvorkaVolna());
    }

    @Test
    void marekSvorkaVolna() {
        plan.setProud(true);
        plan.setZaznamStav(StavVeci.MAREK);
        plan.setSvorkaVolna(true);
        postavHraceDo("dilna");
        assertEquals(MAREK_SVORKA, hra.zpracujPrikaz("mluv marek"));
    }

    @Test
    void prozkoumejMarka() {
        postavHraceDo("dilna");
        assertEquals("Marek je za vnitřními dveřmi. Ven nechce.", hra.zpracujPrikaz("prozkoumej marek"));
        postavHraceDo("prstenec");
        assertEquals("To tady nevidíš.", hra.zpracujPrikaz("prozkoumej marek"));
    }

    @Test
    void marekNejdeSebrat() {
        postavHraceDo("dilna");
        assertEquals("To neuneseš.", hra.zpracujPrikaz("seber marek"));
        assertEquals(0, plan.getBatoh().getPocet());
    }

    // ------------------------------------------------------------------ Marek: dej

    @Test
    void dejZaznamMarkovi() {
        dejDoBatohu("karta", "naradi", "zaznam");
        postavHraceDo("dilna");
        assertEquals(MAREK_PREVZETI, hra.zpracujPrikaz("dej zaznam marek"));
        assertEquals(StavVeci.MAREK, plan.getZaznamStav());
        assertFalse(plan.getBatoh().obsahuje("zaznam"));
        assertEquals("Neseš: karta, naradi.\nObsazeno: 2/3.", hra.zpracujPrikaz("prozkoumej batoh"));
        assertTrue(veciNaZemi("dilna").isEmpty());
        assertEquals("""
                DÍLNA
                Ponk a vnitřní dveře. Zpoza nich Marek odpovídá a čeká, až odletíš. Dveře zůstávají zavřené.
                Východy: prstenec""", hra.zpracujPrikaz("prozkoumej"));
        assertEquals(MAREK_MA_ZAZNAM, hra.zpracujPrikaz("mluv marek"));
    }

    @Test
    void dejZaznamPodruheUzNeniVBatohu() {
        dejDoBatohu("zaznam");
        postavHraceDo("dilna");
        hra.zpracujPrikaz("dej zaznam marek");
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("dej zaznam marek"));
        assertEquals(StavVeci.MAREK, plan.getZaznamStav());
    }

    @Test
    void marekOdmitneJinouVec() {
        dejDoBatohu("karta", "naradi");
        postavHraceDo("dilna");
        assertEquals(MAREK_ODMITNUTI, hra.zpracujPrikaz("dej karta marek"));
        assertEquals(MAREK_ODMITNUTI, hra.zpracujPrikaz("dej naradi marek"));
        assertEquals("Neseš: karta, naradi.\nObsazeno: 2/3.", plan.getBatoh().vypis());
        assertEquals(StavVeci.NENI, plan.getZaznamStav());
    }

    // ------------------------------------------------------------------ dej: chybějící parametry a pořadí kontrol

    @Test
    void dejBezParametru() {
        assertEquals("Co mám dát?", hra.zpracujPrikaz("dej"));
    }

    @Test
    void dejBezPostavy() {
        dejDoBatohu("karta");
        assertEquals("Komu to mám dát?", hra.zpracujPrikaz("dej karta"));
        assertEquals("Komu to mám dát?", hra.zpracujPrikaz("dej nic"));
    }

    @Test
    void dejSPrilisMnohaSlovy() {
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("dej zaznam marek eva"));
    }

    @Test
    void dejKontrola1NeznamaPostavaMaPrednost() {
        postavHraceDo("dilna");
        assertEquals("Takovou postavu tu nevidíš.", hra.zpracujPrikaz("dej zaznam kapitan"));
        assertEquals("Takovou postavu tu nevidíš.", hra.zpracujPrikaz("dej karta dvere"));
    }

    @Test
    void dejKontrola2PostavaTuNeniMaPrednostPredBatohem() {
        assertEquals("Eva tu není.", hra.zpracujPrikaz("dej nic eva"));
        assertEquals("Marek tu není.", hra.zpracujPrikaz("dej nic marek"));
        dejDoBatohu("zaznam");
        postavHraceDo("osetrovna");
        assertEquals("Marek tu není.", hra.zpracujPrikaz("dej zaznam marek"));
        postavHraceDo("dilna");
        assertEquals("Eva tu není.", hra.zpracujPrikaz("dej zaznam eva"));
        assertTrue(plan.getBatoh().obsahuje("zaznam"));
        assertEquals(StavVeci.INVENTAR, plan.getZaznamStav());
    }

    @Test
    void dejKontrola3VecNeniVBatohu() {
        postavHraceDo("osetrovna");
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("dej karta eva"));
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("dej nic eva"));
        postavHraceDo("dilna");
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("dej zaznam marek"));
    }

    @Test
    void dejZaznamLeziciNaZemiNejdePredat() {
        postavHraceDo("dilna");
        plan.getProstor("dilna").polozVec(plan.getVec("zaznam"));
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("dej zaznam marek"));
        assertEquals(StavVeci.ZEME, plan.getZaznamStav());
    }

    // ------------------------------------------------------------------ průchod přes příkazy

    @Test
    void klicOdEvyPresPrikazy() {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("jdi prstenec");
        hra.zpracujPrikaz("jdi kajuty");
        assertEquals("""
                OŠETŘOVNA
                Převržené lehátko a skříň s obvazy. U stěny stojí Eva.
                Východy: kajuty""", hra.zpracujPrikaz("jdi osetrovna"));
        assertEquals("V ošetřovně je Eva. Promluv s ní.", hra.zpracujPrikaz("napoveda"));
        assertEquals(EVA_PRVNI, hra.zpracujPrikaz("mluv eva"));
        assertEquals("Klíč leží na zemi. Seber ho a použij ho na zásuvku v kajutách.",
                hra.zpracujPrikaz("napoveda"));
        assertEquals("Sebral jsi klíč.\nNeseš: klic.\nObsazeno: 1/3.", hra.zpracujPrikaz("seber klic"));
        assertEquals("Klíč použij na zásuvku v kajutách.", hra.zpracujPrikaz("napoveda"));
    }
}
