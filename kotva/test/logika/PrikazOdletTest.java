package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy příkazu {@code odlet}: výhra, sobecký odlet (prohra) a pokračování hry.
 * Stav z částí kolegů (záznam, předání Markovi, svorka) se nastavuje přes herní plán.
 */
class PrikazOdletTest {

    private static final String VYHRA = "Svorka je volná. Než se odlepíš, v přechodové komoře cvakne poklop "
            + "a Marek si sedne na sedačku. Nic neříká. Vyhrál jsi.";
    private static final String PROHRA = "Přiložíš záznam ke svorce a ta povolí. Odlepíš se od Kotvy. "
            + "Marek zůstane v dílně. Prohra.";
    private static final String SVORKA_DRZI = "Karanténní svorka člun drží. Poplach z laboratoře pořád běží.";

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

    private void assertHraPokracuje() {
        assertFalse(hra.jeKonec());
        assertFalse(plan.isVyhra());
        assertFalse(plan.isProhra());
    }

    @Test
    void mimoClunNejdeOdletet() {
        postavHraceDo("dok");
        assertEquals("Odletět můžeš jen ze svého člunu.", hra.zpracujPrikaz("odlet"));
        assertHraPokracuje();
    }

    @Test
    void mimoClunNejdeOdletetAniSeZaznamemAniSeSvorkou() {
        postavHraceDo("komora");
        plan.getBatoh().pridej(plan.getVec("zaznam"));
        assertEquals("Odletět můžeš jen ze svého člunu.", hra.zpracujPrikaz("odlet"));
        plan.getBatoh().odeber("zaznam");
        plan.setZaznamStav(StavVeci.MAREK);
        plan.setSvorkaVolna(true);
        assertEquals("Odletět můžeš jen ze svého člunu.", hra.zpracujPrikaz("odlet"));
        assertHraPokracuje();
    }

    @Test
    void naZacatkuHrySvorkaDrzi() {
        assertEquals(SVORKA_DRZI, hra.zpracujPrikaz("odlet"));
        assertHraPokracuje();
    }

    @Test
    void zaznamNaZemiNeniProhra() {
        plan.getProstor("laborator").polozVec(plan.getVec("zaznam"));
        assertEquals(StavVeci.ZEME, plan.getZaznamStav());
        assertEquals(SVORKA_DRZI, hra.zpracujPrikaz("odlet"));
        assertHraPokracuje();
    }

    @Test
    void zaznamNaZemiClunuNeniProhra() {
        plan.getProstor("clun").polozVec(plan.getVec("zaznam"));
        assertEquals(SVORKA_DRZI, hra.zpracujPrikaz("odlet"));
        assertHraPokracuje();
    }

    @Test
    void zaznamVBatohuJeProhra() {
        plan.getBatoh().pridej(plan.getVec("karta"));
        plan.getBatoh().pridej(plan.getVec("zaznam"));
        assertEquals(StavVeci.INVENTAR, plan.getZaznamStav());
        assertEquals(PROHRA, hra.zpracujPrikaz("odlet"));
        assertTrue(plan.isProhra());
        assertFalse(plan.isVyhra());
        assertTrue(hra.jeKonec());
    }

    @Test
    void zaznamVBatohuJeProhraIKdyzSvorkaDrzi() {
        plan.getBatoh().pridej(plan.getVec("zaznam"));
        assertFalse(plan.isSvorkaVolna());
        assertEquals(PROHRA, hra.zpracujPrikaz("odlet"));
        assertTrue(plan.isProhra());
        assertTrue(hra.jeKonec());
    }

    @Test
    void poMarkoviBezKoduSvorkaPoradDrzi() {
        plan.setZaznamStav(StavVeci.MAREK);
        assertEquals("Marek už záznam má, ale svorka pořád drží. Kód se zadává v komoře.",
                hra.zpracujPrikaz("odlet"));
        assertHraPokracuje();
    }

    @Test
    void poUvolneniSvorkyJeVyhra() {
        plan.getBatoh().pridej(plan.getVec("karta"));
        plan.getBatoh().pridej(plan.getVec("naradi"));
        plan.setZaznamStav(StavVeci.MAREK);
        plan.setSvorkaVolna(true);
        assertEquals(VYHRA, hra.zpracujPrikaz("odlet"));
        assertTrue(plan.isVyhra());
        assertFalse(plan.isProhra());
        assertTrue(hra.jeKonec());
    }

    @Test
    void parametrNeniPovolen() {
        plan.setZaznamStav(StavVeci.MAREK);
        plan.setSvorkaVolna(true);
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("odlet dok"));
        assertHraPokracuje();
    }

    @Test
    void velkaPismenaNevadi() {
        plan.setZaznamStav(StavVeci.MAREK);
        plan.setSvorkaVolna(true);
        assertEquals(VYHRA, hra.zpracujPrikaz("ODLET"));
        assertTrue(hra.jeKonec());
    }
}
