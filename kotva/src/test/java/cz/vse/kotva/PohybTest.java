package cz.vse.kotva;

import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Hra;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testy příkazu {@code jdi}: pohyb mezi prostory a zamčené přechody.
 */
class PohybTest {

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

    private String aktualni() {
        return plan.getAktualniProstor().getNazev();
    }

    @Test
    void jdiDoDokuVypiseCeleMisto() {
        assertEquals("""
                DOK 2
                Přistávací modul je prázdný. Člun posádky chybí. U stěny je roztržený štítek.
                Na zemi leží: karta.
                Východy: clun, prstenec""", hra.zpracujPrikaz("jdi dok"));
        assertEquals("dok", aktualni());
    }

    @Test
    void jdiTamAZpet() {
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("jdi prstenec");
        assertEquals("prstenec", aktualni());
        hra.zpracujPrikaz("jdi dok");
        hra.zpracujPrikaz("jdi clun");
        assertEquals("clun", aktualni());
    }

    @Test
    void jdiBezParametru() {
        assertEquals("Zadej, kam mám jít.", hra.zpracujPrikaz("jdi"));
        assertEquals("clun", aktualni());
    }

    @Test
    void jdiKamNevedeCesta() {
        assertEquals("Tam se odsud nedá jít.", hra.zpracujPrikaz("jdi prstenec"));
        assertEquals("Tam se odsud nedá jít.", hra.zpracujPrikaz("jdi hvezdy"));
        assertEquals("clun", aktualni());
    }

    @Test
    void nazevSDiakritikouNeniPlatneMisto() {
        postavHraceDo("prstenec");
        assertEquals("Tam se odsud nedá jít.", hra.zpracujPrikaz("jdi laboratoř"));
    }

    @Test
    void laboratorBezProudu() {
        postavHraceDo("prstenec");
        assertEquals("Dveře laboratoře jsou bez proudu.", hra.zpracujPrikaz("jdi laborator"));
        assertEquals("prstenec", aktualni());
    }

    @Test
    void laboratorSProudemChceKartu() {
        postavHraceDo("prstenec");
        plan.setProud(true);
        assertEquals("Dveře laboratoře jsou na kartu.", hra.zpracujPrikaz("jdi laborator"));
        assertEquals("prstenec", aktualni());
    }

    @Test
    void otevrenaLaboratorJdeTamIZpet() {
        postavHraceDo("prstenec");
        plan.setProud(true);
        plan.setLaboratorOtevrena(true);
        assertEquals("""
                LABORATOŘ
                Nouzové světlo, čidlo s červenou kontrolkou a displej. U zdi je zavřená schránka s nápisem NEOTEVÍRAT.
                Východy: prstenec""", hra.zpracujPrikaz("jdi laborator"));
        hra.zpracujPrikaz("jdi prstenec");
        assertEquals("prstenec", aktualni());
    }

    @Test
    void komoraBezProudu() {
        postavHraceDo("velin");
        assertEquals("Dveře komory jsou bez proudu.", hra.zpracujPrikaz("jdi komora"));
        assertEquals("velin", aktualni());
    }

    @Test
    void komoraSProudem() {
        postavHraceDo("velin");
        plan.setProud(true);
        assertEquals("""
                KOMORA
                Úzká přechodová komora. Na stěně je svorková konzole. Světlo na ní je červené.
                Východy: velin""", hra.zpracujPrikaz("jdi komora"));
        assertEquals("komora", aktualni());
    }

    @Test
    void vychodyPrstenceVypisujiZavrenouLaborator() {
        postavHraceDo("dok");
        assertEquals("""
                PRSTENEC
                Kruhová chodba. Na zdi je nouzové schéma. Dveře laboratoře jsou zavřené.
                Východy: dok, kajuty, dilna, velin, sklad, laborator""", hra.zpracujPrikaz("jdi prstenec"));
    }
}
