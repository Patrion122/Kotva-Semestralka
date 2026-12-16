package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy příkazu {@code pouzij}: každý test hlídá jedno pravidlo hry.
 * Věci a místo hráče se nastaví rovnou, aby se nemusela hrát celá cesta.
 */
class PrikazPouzijTest {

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

    private void dejDoBatohu(String vec) {
        plan.getBatoh().pridej(plan.getVec(vec));
    }

    @Test
    void bezVeciVBatohuSeNicNestane() {
        postavHraceDo("kajuty");
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("pouzij klic zasuvka"));
        assertFalse(plan.isZasuvkaOtevrena());
    }

    @Test
    void klicOtevreZasuvkuJenVKajutach() {
        dejDoBatohu("klic");
        hra.zpracujPrikaz("pouzij klic zasuvka");
        assertFalse(plan.isZasuvkaOtevrena());

        postavHraceDo("kajuty");
        hra.zpracujPrikaz("pouzij klic zasuvka");
        assertTrue(plan.isZasuvkaOtevrena());
        assertFalse(plan.getBatoh().obsahuje("klic"));   // klíč zůstal v zámku
    }

    @Test
    void pojistkaVeVelinuZapneProud() {
        dejDoBatohu("pojistka");
        postavHraceDo("velin");
        hra.zpracujPrikaz("pouzij pojistka panel");
        assertTrue(plan.isProud());
        assertFalse(plan.getBatoh().obsahuje("pojistka"));   // pojistka zůstala v panelu
    }

    @Test
    void kartaBezProuduLaboratorNeotevre() {
        dejDoBatohu("karta");
        postavHraceDo("prstenec");
        assertEquals("Zámek laboratoře je bez proudu.", hra.zpracujPrikaz("pouzij karta"));
        assertFalse(plan.isLaboratorOtevrena());
    }

    @Test
    void kartaSProudemOtevreLaboratorAZustaneHraci() {
        plan.setProud(true);
        dejDoBatohu("karta");
        postavHraceDo("prstenec");
        hra.zpracujPrikaz("pouzij karta");
        assertTrue(plan.isLaboratorOtevrena());
        assertTrue(plan.getBatoh().obsahuje("karta"));

        hra.zpracujPrikaz("jdi laborator");
        assertEquals("laborator", plan.getAktualniProstor().getNazev());
    }

    @Test
    void naradiNaCidloVytahneZaznamJenJednou() {
        dejDoBatohu("naradi");
        postavHraceDo("laborator");
        hra.zpracujPrikaz("pouzij naradi cidlo");
        assertTrue(plan.isKrytDole());
        assertTrue(plan.getProstor("laborator").najdiVecNaZemi("zaznam").isPresent());

        hra.zpracujPrikaz("pouzij naradi cidlo");
        assertEquals(1, plan.getProstor("laborator").getVeciNaZemi().size());   // druhý záznam nevznikl
    }
}
