package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy kontejnerů (truhla, schránka) a příkazu {@code otevri}.
 */
class KontejneryAOtevriTest {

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

    private List<String> veciNaZemi(String prostor) {
        return plan.getProstor(prostor).getVeciNaZemi().stream().map(Vec::getNazev).toList();
    }

    // ------------------------------------------------------------------ truhla

    @Test
    void truhlaPredPrectenimDenikuZustaneZavrena() {
        postavHraceDo("sklad");
        assertEquals("Na číselníku je kód. Neznáš ho.", hra.zpracujPrikaz("otevri truhla"));
        assertFalse(plan.isTruhlaOtevrena());
        assertTrue(veciNaZemi("sklad").isEmpty());
        assertFalse(hra.jeKonec());
    }

    @Test
    void truhlaPoPrectenimDenikuUvolniNaradi() {
        postavHraceDo("sklad");
        plan.setDenikPrecten(true);
        assertEquals("Číselník cvakne. V truhle je nářadí. Vypadlo na zem.", hra.zpracujPrikaz("otevri truhla"));
        assertTrue(plan.isTruhlaOtevrena());
        assertEquals(List.of("naradi"), veciNaZemi("sklad"));
        assertEquals(plan.getVec("naradi"), plan.getProstor("sklad").getVeciNaZemi().get(0));
        assertEquals("""
                SKLAD
                Regály a otevřená zelená truhla. Číselník je klidný.
                Na zemi leží: naradi.
                Východy: prstenec, sklenik""", hra.zpracujPrikaz("prozkoumej"));
    }

    @Test
    void opakovaneOtevreniTruhlyNeprida() {
        postavHraceDo("sklad");
        plan.setDenikPrecten(true);
        hra.zpracujPrikaz("otevri truhla");
        assertEquals("Truhla už je otevřená.", hra.zpracujPrikaz("otevri truhla"));
        assertEquals(List.of("naradi"), veciNaZemi("sklad"));

        hra.zpracujPrikaz("seber naradi");
        assertEquals("Truhla už je otevřená.", hra.zpracujPrikaz("otevri truhla"));
        assertTrue(veciNaZemi("sklad").isEmpty());
        assertTrue(plan.getBatoh().obsahuje("naradi"));
    }

    @Test
    void truhlaMimoSklad() {
        assertEquals("Tady žádná truhla není.", hra.zpracujPrikaz("otevri truhla"));
        postavHraceDo("laborator");
        plan.setDenikPrecten(true);
        assertEquals("Tady žádná truhla není.", hra.zpracujPrikaz("otevri truhla"));
        assertFalse(plan.isTruhlaOtevrena());
    }

    @Test
    void prozkoumejTruhlaVeVsechTrechStavech() {
        postavHraceDo("sklad");
        assertEquals("Zelená truhla. Na číselníku je kód, který neznáš.", hra.zpracujPrikaz("prozkoumej truhla"));
        plan.setDenikPrecten(true);
        assertEquals("Zelená truhla. Kód z deníku je 4402. Otevře se příkazem otevri truhla.",
                hra.zpracujPrikaz("prozkoumej truhla"));
        hra.zpracujPrikaz("otevri truhla");
        assertEquals("Truhla je otevřená a prázdná.", hra.zpracujPrikaz("prozkoumej truhla"));
    }

    @Test
    void prozkoumejTruhlaMimoSkladNevidi() {
        assertEquals("To tady nevidíš.", hra.zpracujPrikaz("prozkoumej truhla"));
    }

    @Test
    void truhluNiSchrankuNejdeSebrat() {
        postavHraceDo("sklad");
        assertEquals("To neuneseš.", hra.zpracujPrikaz("seber truhla"));
        postavHraceDo("laborator");
        assertEquals("To neuneseš.", hra.zpracujPrikaz("seber schranka"));
    }

    // ------------------------------------------------------------------ schranka

    @Test
    void prozkoumejSchranka() {
        postavHraceDo("laborator");
        assertEquals("Kovová schránka, těsnění celé. Nápis: NEOTEVÍRAT. Vzorek je stabilní, dokud je schránka zavřená.",
                hra.zpracujPrikaz("prozkoumej schranka"));
        assertFalse(plan.isProhra());
        assertFalse(hra.jeKonec());
    }

    @Test
    void otevreniSchrankyJeProhraAKonecHry() {
        postavHraceDo("laborator");
        assertEquals("Těsnění sykne. To, co mělo zůstat ve schránce, je v místnosti. Prohra.",
                hra.zpracujPrikaz("otevri schranka"));
        assertTrue(plan.isProhra());
        assertFalse(plan.isVyhra());
        assertTrue(hra.jeKonec());
    }

    @Test
    void schrankaMimoLaboratorNeprohraje() {
        postavHraceDo("prstenec");
        assertEquals("Tady žádná schránka není.", hra.zpracujPrikaz("otevri schranka"));
        assertFalse(plan.isProhra());
        assertFalse(hra.jeKonec());
    }

    // ------------------------------------------------------------------ ostatní

    @Test
    void bezParametru() {
        assertEquals("Co mám otevřít?", hra.zpracujPrikaz("otevri"));
    }

    @Test
    void prilisMnohoParametru() {
        postavHraceDo("sklad");
        plan.setDenikPrecten(true);
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("otevri truhla hned"));
        assertFalse(plan.isTruhlaOtevrena());
    }

    @Test
    void velkaPismenaNevadi() {
        postavHraceDo("sklad");
        plan.setDenikPrecten(true);
        assertEquals("Číselník cvakne. V truhle je nářadí. Vypadlo na zem.", hra.zpracujPrikaz("OTEVRI Truhla"));
    }

    @Test
    void zasuvkaSeOtviraKlicem() {
        postavHraceDo("kajuty");
        assertEquals("Zásuvka se otvírá klíčem.", hra.zpracujPrikaz("otevri zasuvka"));
        assertFalse(plan.isZasuvkaOtevrena());
    }

    @Test
    void dvereVPrstenciPodleStavu() {
        postavHraceDo("prstenec");
        assertEquals("Dveře laboratoře jsou bez proudu.", hra.zpracujPrikaz("otevri dvere"));
        plan.setProud(true);
        assertEquals("Dveře laboratoře se otvírají kartou.", hra.zpracujPrikaz("otevri dvere"));
        assertFalse(plan.isLaboratorOtevrena());
        plan.setLaboratorOtevrena(true);
        assertEquals("Dveře laboratoře už jsou otevřené.", hra.zpracujPrikaz("otevri dvere"));
    }

    @Test
    void dvereVDilne() {
        postavHraceDo("dilna");
        assertEquals("Marek je drží zevnitř. Tudy neprojdeš.", hra.zpracujPrikaz("otevri dvere"));
    }

    @Test
    void dvereVeVelinuPodleProudu() {
        postavHraceDo("velin");
        assertEquals("Dveře komory jsou bez proudu.", hra.zpracujPrikaz("otevri dvere"));
        plan.setProud(true);
        assertEquals("Dveře komory už jsou otevřené.", hra.zpracujPrikaz("otevri dvere"));
    }

    @Test
    void dvereJinde() {
        assertEquals("Tady žádné takové dveře nejsou.", hra.zpracujPrikaz("otevri dvere"));
        postavHraceDo("sklad");
        assertEquals("Tady žádné takové dveře nejsou.", hra.zpracujPrikaz("otevri dvere"));
    }

    @Test
    void ostatniNejdeOtevrit() {
        postavHraceDo("kajuty");
        assertEquals("To otevřít nejde.", hra.zpracujPrikaz("otevri denik"));
        assertEquals("To otevřít nejde.", hra.zpracujPrikaz("otevri batoh"));
        assertEquals("To otevřít nejde.", hra.zpracujPrikaz("otevri rozvadec"));
        assertEquals("To otevřít nejde.", hra.zpracujPrikaz("otevri nesmysl"));
        assertFalse(hra.jeKonec());
    }
}
