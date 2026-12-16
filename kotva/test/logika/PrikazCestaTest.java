package logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Testy příkazu {@code cesta}.
 */
class PrikazCestaTest {

    private Hra hra;
    private HerniPlan plan;

    @BeforeEach
    void setUp() {
        hra = new Hra();
        plan = hra.getHerniPlan();
    }

    @Test
    void zakladniMistnosti() {
        assertEquals("Odsud můžeš jít do: dok.", hra.zpracujPrikaz("cesta"));
        hra.zpracujPrikaz("jdi dok");
        assertEquals("Odsud můžeš jít do: clun, prstenec.", hra.zpracujPrikaz("cesta"));
    }

    @Test
    void vypiseIZamcenouLaborator() {
        plan.setAktualniProstor(plan.getProstor("prstenec"));
        assertEquals("Odsud můžeš jít do: dok, kajuty, dilna, velin, sklad, laborator.", hra.zpracujPrikaz("cesta"));
    }

    @Test
    void vypiseIZamcenouKomoru() {
        plan.setAktualniProstor(plan.getProstor("velin"));
        assertEquals("Odsud můžeš jít do: prstenec, strojovna, komora.", hra.zpracujPrikaz("cesta"));
    }

    @Test
    void parametryVelikostPismenAStavHry() {
        assertEquals("Odsud můžeš jít do: dok.", hra.zpracujPrikaz("CESTA"));
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("cesta dok"));
        assertEquals("clun", plan.getAktualniProstor().getNazev());
        assertFalse(hra.jeKonec());
    }
}
