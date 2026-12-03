package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Základní unit testy pohybu, zamčené laboratoře a systémových příkazů.
 */
class HraTest {
    private Hra hra;

    @BeforeEach
    void setUp() {
        hra = new Hra();
    }

    @Test
    void testStartNaClunu() {
        assertEquals("clun", hra.getAktualni().getNazev());
        assertFalse(hra.jeKonec());
    }

    @Test
    void testPohybDoDokuAPrstence() {
        hra.zpracujPrikaz("jdi dok");
        assertEquals("dok", hra.getAktualni().getNazev());

        hra.zpracujPrikaz("jdi prstenec");
        assertEquals("prstenec", hra.getAktualni().getNazev());

        assertEquals("Tam se odsud nedá jít.", hra.zpracujPrikaz("jdi neexistuje"));
    }

    @Test
    void testZamcenaLaborator() {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("jdi prstenec");

        String odpoved = hra.zpracujPrikaz("jdi laborator");
        assertEquals("Dveře laboratoře jsou zavřené.", odpoved);
        assertEquals("prstenec", hra.getAktualni().getNazev());
    }

    @Test
    void testNeznamyAPrazdnyPrikaz() {
        assertEquals("Napiš nějaký příkaz.", hra.zpracujPrikaz("   "));
        assertEquals("Tomu nerozumím. Napiš pomoc.", hra.zpracujPrikaz("blbost"));
    }

    @Test
    void testKonec() {
        String odpoved = hra.zpracujPrikaz("konec");
        assertEquals("Hra ukončena. Nic se neukládá.", odpoved);
        assertTrue(hra.jeKonec());
    }
}
