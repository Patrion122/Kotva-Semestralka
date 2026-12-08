package cz.vse.kotva;

import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Hra;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy příkazu {@code precist}.
 */
class PrecistTest {

    private static final String TEXT_DENIKU = "03:02 Čidlo v laboratoři hlásí únik. Jen to jedno. "
            + "03:04 Kapitán: laboratoř neotvírat, jedeme záchranným modulem. "
            + "03:06 Marek nejde. Zavřel se v dílně a nikomu neotevře, dokud neuvidí důkaz. "
            + "03:08 Kód truhly ve skladu: 4402.";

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

    @Test
    void precistSosNaClunu() {
        assertEquals("„Únik. Dok 2. Neotevírej laboratoř.“ Pod tím je čas 03:10 a pak už nic. Signál spadl.",
                hra.zpracujPrikaz("precist sos"));
    }

    @Test
    void precistStitekSchemaDisplej() {
        postavHraceDo("dok");
        assertEquals("Laboratoř. Vzorek 4. Neotevírat schránku. Zbytek je utržený.",
                hra.zpracujPrikaz("precist stitek"));
        postavHraceDo("prstenec");
        assertEquals("Dok, prstenec, kajuty, ošetřovna, dílna, velín, strojovna, sklad, skleník, komora, laboratoř. "
                + "Laboratoř je na schématu označená jako karanténa.", hra.zpracujPrikaz("precist schema"));
        postavHraceDo("laborator");
        assertEquals("Čidlo 2: ÚNIK. Pořád stejná hodnota, žádný nárůst. "
                + "Pod displejem je tužkou: schránka drží, čidlo lže.", hra.zpracujPrikaz("precist displej"));
        assertFalse(plan.isDenikPrecten());
    }

    @Test
    void precistJindeNeboSpatnyNazev() {
        assertEquals("To se tady číst nedá.", hra.zpracujPrikaz("precist stitek"));
        assertEquals("To se tady číst nedá.", hra.zpracujPrikaz("precist neco"));
        postavHraceDo("dok");
        assertEquals("To se tady číst nedá.", hra.zpracujPrikaz("precist karta"));
        postavHraceDo("velin");
        assertEquals("To se tady číst nedá.", hra.zpracujPrikaz("precist panel"));
    }

    @Test
    void precistBezParametru() {
        assertEquals("Co mám přečíst?", hra.zpracujPrikaz("precist"));
    }

    @Test
    void denikVZamceneZasuvce() {
        postavHraceDo("kajuty");
        assertEquals("Deník je v zamčené zásuvce.", hra.zpracujPrikaz("precist denik"));
        assertFalse(plan.isDenikPrecten());
    }

    @Test
    void denikVOtevreneZasuvceOdemkneTruhlu() {
        postavHraceDo("kajuty");
        plan.setZasuvkaOtevrena(true);
        assertEquals(TEXT_DENIKU, hra.zpracujPrikaz("precist denik"));
        assertTrue(plan.isDenikPrecten());
        assertEquals(TEXT_DENIKU, hra.zpracujPrikaz("precist denik"));
        assertTrue(plan.isDenikPrecten());
    }
}
