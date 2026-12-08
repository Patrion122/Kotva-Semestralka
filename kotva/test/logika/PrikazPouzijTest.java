package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy příkazu {@code pouzij}. Věci, které vznikají v jiných částech hry
 * (klíč, pojistka, nářadí), se dávají do batohu rovnou z katalogu.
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
    void bezVeciAChybejiciVec() {
        assertEquals("Co mám použít?", hra.zpracujPrikaz("pouzij"));
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("pouzij karta"));
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("pouzij klic zasuvka"));
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("pouzij klic zasuvka ted"));
    }

    @Test
    void klicOtevreZasuvku() {
        dejDoBatohu("klic");
        assertEquals("Na co chceš klíč použít?", hra.zpracujPrikaz("pouzij klic"));
        assertEquals("Klíč se na to nehodí.", hra.zpracujPrikaz("pouzij klic panel"));
        assertEquals("Tady žádná zásuvka není.", hra.zpracujPrikaz("pouzij klic zasuvka"));

        postavHraceDo("kajuty");
        assertEquals("Klíč se v zámku otočí a zůstane v něm. Zásuvka je otevřená.",
                hra.zpracujPrikaz("pouzij klic zasuvka"));
        assertTrue(plan.isZasuvkaOtevrena());
        assertFalse(plan.getBatoh().obsahuje("klic"));
        assertEquals(StavVeci.SPOTREBOVAN, plan.getKlicStav());
    }

    @Test
    void klicNaUzOtevrenouZasuvku() {
        plan.setZasuvkaOtevrena(true);
        dejDoBatohu("klic");
        postavHraceDo("kajuty");
        assertEquals("Zásuvka už je otevřená.", hra.zpracujPrikaz("pouzij klic zasuvka"));
        assertTrue(plan.getBatoh().obsahuje("klic"));
    }

    @Test
    void pojistkaZapneProud() {
        dejDoBatohu("pojistka");
        assertEquals("Na co chceš pojistku použít?", hra.zpracujPrikaz("pouzij pojistka"));
        assertEquals("Pojistka se na to nehodí.", hra.zpracujPrikaz("pouzij pojistka zasuvka"));
        assertEquals("Tady žádný panel není.", hra.zpracujPrikaz("pouzij pojistka panel"));

        postavHraceDo("velin");
        assertEquals("Pojistku zasuneš. Rozvod naskočí. Dveře laboratoře a komory dostanou proud.",
                hra.zpracujPrikaz("pouzij pojistka panel"));
        assertTrue(plan.isProud());
        assertFalse(plan.getBatoh().obsahuje("pojistka"));
        assertEquals(StavVeci.SPOTREBOVAN, plan.getPojistkaStav());
    }

    @Test
    void pojistkaKdyzProudUzJde() {
        plan.setProud(true);
        dejDoBatohu("pojistka");
        postavHraceDo("velin");
        assertEquals("Proud už jde.", hra.zpracujPrikaz("pouzij pojistka panel"));
        assertTrue(plan.getBatoh().obsahuje("pojistka"));
    }

    @Test
    void kartaBezProuduAMimoPrstenec() {
        dejDoBatohu("karta");
        assertEquals("Tady nejsou dveře, ke kterým by se karta hodila.", hra.zpracujPrikaz("pouzij karta"));

        postavHraceDo("prstenec");
        assertEquals("Karta se na to nehodí.", hra.zpracujPrikaz("pouzij karta panel"));
        assertEquals("Zámek laboratoře je bez proudu.", hra.zpracujPrikaz("pouzij karta"));
        assertFalse(plan.isLaboratorOtevrena());
    }

    @Test
    void kartaSProudemOtevreLaboratorAZustane() {
        plan.setProud(true);
        dejDoBatohu("karta");
        postavHraceDo("prstenec");

        assertEquals("Zámek laboratoře cvakne. Dveře zůstávají otevřené.", hra.zpracujPrikaz("pouzij karta dvere"));
        assertTrue(plan.isLaboratorOtevrena());
        assertTrue(plan.getBatoh().obsahuje("karta"));
        assertEquals("Dveře laboratoře už jsou otevřené.", hra.zpracujPrikaz("pouzij karta"));
        assertEquals("laborator", zpracujAVratMisto("jdi laborator"));
    }

    private String zpracujAVratMisto(String prikaz) {
        hra.zpracujPrikaz(prikaz);
        return plan.getAktualniProstor().getNazev();
    }

    @Test
    void naradiNaCidloVytvoriZaznam() {
        dejDoBatohu("naradi");
        assertEquals("Na co chceš nářadí použít?", hra.zpracujPrikaz("pouzij naradi"));
        assertEquals("Nářadí se na to nehodí.", hra.zpracujPrikaz("pouzij naradi panel"));
        assertEquals("Tady žádné čidlo není.", hra.zpracujPrikaz("pouzij naradi cidlo"));

        postavHraceDo("laborator");
        assertEquals("Odšroubuješ kryt. Uvnitř není trhlina ani pěna, jen záznamová karta čidla. Vypadla na zem.",
                hra.zpracujPrikaz("pouzij naradi cidlo"));
        assertTrue(plan.isKrytDole());
        assertTrue(plan.getBatoh().obsahuje("naradi"));
        assertTrue(plan.getProstor("laborator").najdiVecNaZemi("zaznam").isPresent());
        assertEquals(StavVeci.ZEME, plan.getZaznamStav());

        assertEquals("Kryt už je dole a záznam jsi vytáhl.", hra.zpracujPrikaz("pouzij naradi cidlo"));
        assertEquals(1, plan.getProstor("laborator").getVeciNaZemi().size());
    }

    @Test
    void zaznamRukaviceAHadr() {
        dejDoBatohu("zaznam");
        dejDoBatohu("rukavice");
        dejDoBatohu("hadr");
        String zaznam = "Záznam se nepoužívá takhle. Dej ho Markovi. Když s ním odletíš ty, necháš ho tam.";
        assertEquals(zaznam, hra.zpracujPrikaz("pouzij zaznam"));
        assertEquals(zaznam, hra.zpracujPrikaz("pouzij zaznam konzole"));
        assertEquals("To se na to nehodí.", hra.zpracujPrikaz("pouzij rukavice"));
        assertEquals("To se na to nehodí.", hra.zpracujPrikaz("pouzij hadr cidlo"));
        assertEquals(3, plan.getBatoh().getPocet());
    }
}
