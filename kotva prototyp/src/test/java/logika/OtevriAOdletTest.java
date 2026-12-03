package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit testy příkazů otevri a odlet včetně podmínek výhry a prohry.
 */
class OtevriAOdletTest {
    private Hra hra;

    @BeforeEach
    void setUp() {
        hra = new Hra();
    }

    @Test
    void testOtevreniDveriLaboratore() {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("jdi prstenec");

        assertEquals("To otevřít nejde.", hra.zpracujPrikaz("otevri okno"));
        assertFalse(hra.jeLaboratorOtevrena());

        assertEquals("Dveře laboratoře jsou otevřené.", hra.zpracujPrikaz("otevri dvere"));
        assertTrue(hra.jeLaboratorOtevrena());

        hra.zpracujPrikaz("jdi laborator");
        assertEquals("laborator", hra.getAktualni().getNazev());
    }

    @Test
    void testProhraOtevrenimSchranky() {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("jdi prstenec");
        hra.zpracujPrikaz("otevri dvere");
        hra.zpracujPrikaz("jdi laborator");

        String odpoved = hra.zpracujPrikaz("otevri schranka");
        assertEquals("Těsnění sykne. To, co mělo zůstat ve schránce, je v místnosti. Prohra.", odpoved);
        assertTrue(hra.jeProhra());
        assertTrue(hra.jeKonec());
        assertFalse(hra.jeVyhra());
    }

    @Test
    void testOdletMimoPodminkuAMimoClun() {
        String naClunu = hra.zpracujPrikaz("odlet");
        assertEquals("Karanténní svorka člun drží. Poplach z laboratoře pořád běží.", naClunu);
        assertFalse(hra.jeKonec());
        assertFalse(hra.jeVyhra());

        hra.zpracujPrikaz("jdi dok");
        assertEquals("Odletět můžeš jen ze svého člunu.", hra.zpracujPrikaz("odlet"));
        assertFalse(hra.jeKonec());
    }

    @Test
    void testVyhraOdletemZClunu() {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("jdi prstenec");
        hra.zpracujPrikaz("otevri dvere");
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("jdi clun");

        String odpoved = hra.zpracujPrikaz("odlet");
        assertTrue(odpoved.contains("Vyhrál jsi."));
        assertTrue(hra.jeVyhra());
        assertTrue(hra.jeKonec());
        assertFalse(hra.jeProhra());
    }
}
