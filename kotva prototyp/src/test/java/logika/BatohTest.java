package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit testy batohu a příkazů seber, poloz a prozkoumej.
 */
class BatohTest {
    private Hra hra;

    @BeforeEach
    void setUp() {
        hra = new Hra();
        hra.zpracujPrikaz("jdi dok");
    }

    @Test
    void testSebraniAPolozeniKarty() {
        String odpoved = hra.zpracujPrikaz("seber karta");
        assertEquals("Sebral jsi: karta.\nNeseš: karta.\nObsazeno: 1/3.", odpoved);
        assertTrue(hra.getBatoh().obsahuje("karta"));
        assertNull(hra.getAktualni().najdiVec("karta"));

        hra.zpracujPrikaz("jdi prstenec");
        odpoved = hra.zpracujPrikaz("poloz karta");
        assertEquals("Položil jsi: karta.\nNemáš u sebe nic.\nObsazeno: 0/3.", odpoved);
        assertFalse(hra.getBatoh().obsahuje("karta"));
        assertNotNull(hra.getAktualni().najdiVec("karta"));
    }

    @Test
    void testOdmitnutiNeprenosneVeci() {
        hra.zpracujPrikaz("jdi prstenec");
        hra.zpracujPrikaz("jdi kajuty");

        assertEquals("To neuneseš.", hra.zpracujPrikaz("seber denik"));
        assertFalse(hra.getBatoh().obsahuje("denik"));
    }

    @Test
    void testChybneSeberAPoloz() {
        assertEquals("Co mám sebrat?", hra.zpracujPrikaz("seber"));
        assertEquals("To tady není.", hra.zpracujPrikaz("seber klic"));
        assertEquals("Co mám položit?", hra.zpracujPrikaz("poloz"));
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("poloz karta"));

        hra.zpracujPrikaz("seber karta");
        assertEquals("To už máš u sebe.", hra.zpracujPrikaz("seber karta"));
    }

    @Test
    void testLimitTriVeci() {
        Batoh batoh = hra.getBatoh();
        assertTrue(batoh.vloz(new Vec("a", true, "")));
        assertTrue(batoh.vloz(new Vec("b", true, "")));
        assertTrue(batoh.vloz(new Vec("c", true, "")));
        assertTrue(batoh.jePlny());

        assertEquals("Víc toho neuneseš. Maximum jsou 3 věci.", hra.zpracujPrikaz("seber karta"));
        assertNotNull(hra.getAktualni().najdiVec("karta"));
    }

    @Test
    void testProzkoumej() {
        assertEquals(hra.getAktualni().vypis(), hra.zpracujPrikaz("prozkoumej"));
        assertEquals("Nemáš u sebe nic.\nObsazeno: 0/3.", hra.zpracujPrikaz("prozkoumej batoh"));
        assertEquals("Bílá servisní karta. Na rubu je tužkou laboratoř.", hra.zpracujPrikaz("prozkoumej karta"));
        assertEquals("To tady nevidíš.", hra.zpracujPrikaz("prozkoumej schranka"));
    }
}
