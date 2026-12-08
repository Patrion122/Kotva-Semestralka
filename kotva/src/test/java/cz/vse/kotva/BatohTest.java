package cz.vse.kotva;

import cz.vse.kotva.logika.Batoh;
import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Hra;
import cz.vse.kotva.logika.Prostor;
import cz.vse.kotva.logika.Vec;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy batohu a příkazů {@code seber} a {@code poloz}.
 */
class BatohTest {

    private Hra hra;
    private HerniPlan plan;
    private Batoh batoh;

    @BeforeEach
    void setUp() {
        hra = new Hra();
        plan = hra.getHerniPlan();
        batoh = plan.getBatoh();
    }

    private void postavHraceDo(String prostor) {
        plan.setAktualniProstor(plan.getProstor(prostor));
    }

    private List<String> nazvyVBatohu() {
        return batoh.getVeci().stream().map(Vec::getNazev).toList();
    }

    private List<String> nazvyNaZemi(String prostor) {
        return plan.getProstor(prostor).getVeciNaZemi().stream().map(Vec::getNazev).toList();
    }

    @Test
    void prazdnyBatoh() {
        assertEquals("Nemáš u sebe nic.\nObsazeno: 0/3.", batoh.vypis());
    }

    @Test
    void seberKartu() {
        postavHraceDo("dok");
        assertEquals("Sebral jsi kartu.\nNeseš: karta.\nObsazeno: 1/3.", hra.zpracujPrikaz("seber karta"));
        assertEquals(List.of("karta"), nazvyVBatohu());
        assertTrue(nazvyNaZemi("dok").isEmpty());
    }

    @Test
    void seberBezParametru() {
        assertEquals("Co mám sebrat?", hra.zpracujPrikaz("seber"));
    }

    @Test
    void seberCoUzMam() {
        postavHraceDo("dok");
        hra.zpracujPrikaz("seber karta");
        assertEquals("To už máš u sebe.", hra.zpracujPrikaz("seber karta"));
    }

    @Test
    void seberCoTuNeni() {
        assertEquals("To tady není.", hra.zpracujPrikaz("seber karta"));
        assertEquals("To tady není.", hra.zpracujPrikaz("seber stitek"));
    }

    @Test
    void neprenosnaVecNejdeSebrat() {
        assertEquals("To neuneseš.", hra.zpracujPrikaz("seber sos"));
        postavHraceDo("prstenec");
        assertEquals("To neuneseš.", hra.zpracujPrikaz("seber dvere"));
        assertTrue(batoh.getVeci().isEmpty());
    }

    @Test
    void rozsirujiciPrvekNejdeSebrat() {
        postavHraceDo("strojovna");
        assertEquals("To neuneseš.", hra.zpracujPrikaz("seber rozvadec"));
    }

    @Test
    void batohUneseNejvysTriVeci() {
        postavHraceDo("sklenik");
        batoh.pridej(plan.getVec("karta"));
        plan.getProstor("dok").odeberVec("karta");
        hra.zpracujPrikaz("seber rukavice");
        assertEquals("Sebral jsi hadr.\nNeseš: karta, rukavice, hadr.\nObsazeno: 3/3.",
                hra.zpracujPrikaz("seber hadr"));
        assertTrue(batoh.jePlny());

        Prostor sklenik = plan.getProstor("sklenik");
        sklenik.polozVec(plan.getVec("naradi"));
        assertEquals("Víc toho neuneseš. Maximum jsou 3 věci.", hra.zpracujPrikaz("seber naradi"));
        assertEquals(3, batoh.getPocet());
        assertEquals(List.of("naradi"), nazvyNaZemi("sklenik"));
    }

    @Test
    void batohNepridaCtvrtouVec() {
        assertTrue(batoh.pridej(plan.getVec("karta")));
        assertTrue(batoh.pridej(plan.getVec("hadr")));
        assertTrue(batoh.pridej(plan.getVec("rukavice")));
        assertFalse(batoh.pridej(plan.getVec("naradi")));
        assertEquals(List.of("karta", "hadr", "rukavice"), nazvyVBatohu());
    }

    @Test
    void polozVecPrijdeNaKonecZeme() {
        postavHraceDo("sklenik");
        hra.zpracujPrikaz("seber rukavice");
        assertEquals("Položil jsi rukavice.\nNemáš u sebe nic.\nObsazeno: 0/3.",
                hra.zpracujPrikaz("poloz rukavice"));
        assertEquals(List.of("hadr", "rukavice"), nazvyNaZemi("sklenik"));
    }

    @Test
    void polozVJineMistnosti() {
        postavHraceDo("dok");
        hra.zpracujPrikaz("seber karta");
        hra.zpracujPrikaz("jdi prstenec");
        assertEquals("Položil jsi kartu.\nNemáš u sebe nic.\nObsazeno: 0/3.", hra.zpracujPrikaz("poloz karta"));
        assertEquals(List.of("karta"), nazvyNaZemi("prstenec"));
        assertTrue(hra.zpracujPrikaz("prozkoumej").contains("Na zemi leží: karta."));
    }

    @Test
    void polozBezParametruANeseneVeci() {
        assertEquals("Co mám položit?", hra.zpracujPrikaz("poloz"));
        assertEquals("To u sebe nemáš.", hra.zpracujPrikaz("poloz karta"));
    }

    @Test
    void poradiVBatohuJePoradiSebrani() {
        postavHraceDo("sklenik");
        hra.zpracujPrikaz("seber hadr");
        hra.zpracujPrikaz("seber rukavice");
        assertEquals(List.of("hadr", "rukavice"), nazvyVBatohu());
        assertEquals("Neseš: hadr, rukavice.\nObsazeno: 2/3.", batoh.vypis());
    }
}
