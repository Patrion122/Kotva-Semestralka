package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy příkazu {@code zadej}: svorka povolí jen v komoře, se správným kódem
 * a až když Marek dostal záznam. Předání záznamu se nastaví rovnou.
 */
class PrikazZadejTest {

    private Hra hra;
    private HerniPlan plan;

    @BeforeEach
    void setUp() {
        hra = new Hra();
        plan = hra.getHerniPlan();
        plan.setProud(true);
    }

    private void postavHraceDoKomory() {
        plan.setAktualniProstor(plan.getProstor("komora"));
    }

    @Test
    void spravnyKodPoPredaniZaznamuUvolniSvorku() {
        plan.setZaznamStav(StavVeci.MAREK);
        postavHraceDoKomory();
        hra.zpracujPrikaz("zadej 0310");
        assertTrue(plan.isSvorkaVolna());
    }

    @Test
    void bezPredaniZaznamuSvorkaZustaneZamcena() {
        postavHraceDoKomory();
        hra.zpracujPrikaz("zadej 0310");
        assertFalse(plan.isSvorkaVolna());
    }

    @Test
    void spatnyKodSvorkuNeuvolni() {
        plan.setZaznamStav(StavVeci.MAREK);
        postavHraceDoKomory();
        hra.zpracujPrikaz("zadej 4402");
        assertFalse(plan.isSvorkaVolna());
    }

    @Test
    void mimoKomoruKodNefunguje() {
        plan.setZaznamStav(StavVeci.MAREK);
        postavHraceDo("velin");
        hra.zpracujPrikaz("zadej 0310");
        assertFalse(plan.isSvorkaVolna());
    }

    private void postavHraceDo(String prostor) {
        plan.setAktualniProstor(plan.getProstor(prostor));
    }
}
