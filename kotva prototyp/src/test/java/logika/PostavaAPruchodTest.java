package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit testy postavy Marka a krátký průchod celým prototypem.
 */
class PostavaAPruchodTest {
    private static final String HLASKA_MARKA = "Zpoza dveří: „Jestli jsi záchrana, laboratoř neotvírej. "
            + "Čidlo řve od tří. Já odsud nevylezu, dokud neuvidím záznam z čidla. Pode dveře. Nikam nejdu.“";

    private Hra hra;

    @BeforeEach
    void setUp() {
        hra = new Hra();
    }

    @Test
    void testMluvSMarkemVDilne() {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("jdi prstenec");
        hra.zpracujPrikaz("jdi dilna");

        assertEquals(HLASKA_MARKA, hra.zpracujPrikaz("mluv marek"));
    }

    @Test
    void testMluvChybneHlasky() {
        assertEquals("Marek tu není.", hra.zpracujPrikaz("mluv marek"));
        assertEquals("S kým mám mluvit?", hra.zpracujPrikaz("mluv"));
        assertEquals("Takovou postavu tu nevidíš.", hra.zpracujPrikaz("mluv eva"));
    }

    @Test
    void testPruchodAzKProhre() {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("seber karta");
        assertTrue(hra.getBatoh().obsahuje("karta"));

        hra.zpracujPrikaz("jdi prstenec");
        hra.zpracujPrikaz("jdi dilna");
        assertEquals(HLASKA_MARKA, hra.zpracujPrikaz("mluv marek"));

        hra.zpracujPrikaz("jdi prstenec");
        hra.zpracujPrikaz("otevri dvere");
        hra.zpracujPrikaz("jdi laborator");
        assertEquals("laborator", hra.getAktualni().getNazev());
        assertFalse(hra.jeKonec());

        String odpoved = hra.zpracujPrikaz("otevri schranka");
        assertEquals("Těsnění sykne. To, co mělo zůstat ve schránce, je v místnosti. Prohra.", odpoved);
        assertTrue(hra.jeProhra());
        assertTrue(hra.jeKonec());
    }
}
