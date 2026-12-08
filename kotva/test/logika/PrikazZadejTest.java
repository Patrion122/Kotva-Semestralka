package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy příkazu {@code zadej}. Předání záznamu Markovi se nastaví přes setter.
 */
class PrikazZadejTest {

    private Hra hra;
    private HerniPlan plan;

    @BeforeEach
    void setUp() {
        hra = new Hra();
        plan = hra.getHerniPlan();
    }

    private void postavHraceDoKomory() {
        plan.setProud(true);
        plan.setAktualniProstor(plan.getProstor("komora"));
    }

    @Test
    void bezKoduAMimoKomoru() {
        assertEquals("Jaký kód mám zadat?", hra.zpracujPrikaz("zadej"));
        assertEquals("Kód se zadává na konzoli v komoře.", hra.zpracujPrikaz("zadej 0310"));
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("zadej 03 10"));
        assertFalse(plan.isSvorkaVolna());
    }

    @Test
    void spatnyKod() {
        postavHraceDoKomory();
        plan.setZaznamStav(StavVeci.MAREK);
        assertEquals("Konzole kód odmítne.", hra.zpracujPrikaz("zadej 4402"));
        assertFalse(plan.isSvorkaVolna());
    }

    @Test
    void spravnyKodNezMarekDostaneZaznam() {
        postavHraceDoKomory();
        assertEquals("Konzole kód zná, ale svorka zůstane zamčená. Nejdřív musí záznam vidět Marek.",
                hra.zpracujPrikaz("zadej 0310"));
        assertFalse(plan.isSvorkaVolna());
    }

    @Test
    void spravnyKodPoMarkoviAOpakovaneZadani() {
        postavHraceDoKomory();
        plan.setZaznamStav(StavVeci.MAREK);

        assertEquals("Konzole pípne. Karanténní svorka povolí. Člun už nic nedrží.", hra.zpracujPrikaz("zadej 0310"));
        assertTrue(plan.isSvorkaVolna());
        assertEquals("Svorka už je volná.", hra.zpracujPrikaz("zadej 0310"));
        assertTrue(plan.isSvorkaVolna());
    }
}
