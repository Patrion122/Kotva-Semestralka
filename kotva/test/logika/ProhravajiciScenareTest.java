package logika;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integrační testy obou prohrávajících scénářů z GDD (kapitola 3 a 4).
 * <p>
 * Oba scénáře procházejí hru od začátku výhradně přes {@link Hra#zpracujPrikaz(String)}
 * a ověřují přesný text prohry, stav plánu a ukončení hry.
 */
class ProhravajiciScenareTest {

    @Test
    void prohraOtevrenimSchranky() {
        Hra hra = new Hra();
        // Kroky 1 až 29 vítězného scénáře dovedou hráče do otevřené laboratoře
        ViteznyScenarTest.provedKroky(hra, ViteznyScenarTest.KROKY.subList(0, 29), false);

        // Krok 30: otevření schránky okamžitě prohraje hru
        String vystup = hra.zpracujPrikaz("otevri schranka");
        assertEquals("Těsnění sykne. To, co mělo zůstat ve schránce, je v místnosti. Prohra.", vystup);

        HerniPlan plan = hra.getHerniPlan();
        assertEquals("laborator", plan.getAktualniProstor().getNazev());
        assertEquals(List.of("karta", "naradi"),
                plan.getBatoh().getVeci().stream().map(Vec::getNazev).toList());
        assertTrue(hra.jeKonec(), "Po otevření schránky musí hra skončit");
        assertTrue(plan.isProhra(), "Po otevření schránky musí být nastavena prohra");
        assertFalse(plan.isVyhra(), "Při prohře nesmí být nastavena výhra");
    }

    @Test
    void prohraSobeckymOdletemBezMarka() {
        Hra hra = new Hra();
        // Kroky 1 až 31 vítězného scénáře: hráč má v laboratoři v batohu záznam
        ViteznyScenarTest.provedKroky(hra, ViteznyScenarTest.KROKY.subList(0, 31), false);

        // Kroky 32 až 35: návrat na člun bez předání záznamu Markovi a sobecký odlet
        List<ViteznyScenarTest.Krok> zaverProhry = List.of(
                new ViteznyScenarTest.Krok("jdi prstenec", "prstenec",
                        List.of("karta", "naradi", "zaznam"), ViteznyScenarTest.PRSTENEC_OTEVRENY),
                new ViteznyScenarTest.Krok("jdi dok", "dok",
                        List.of("karta", "naradi", "zaznam"), ViteznyScenarTest.DOK_PRAZDNY),
                new ViteznyScenarTest.Krok("jdi clun", "clun",
                        List.of("karta", "naradi", "zaznam"), ViteznyScenarTest.CLUN),
                new ViteznyScenarTest.Krok("odlet", "clun",
                        List.of("karta", "naradi", "zaznam"),
                        "Přiložíš záznam ke svorce a ta povolí. Odlepíš se od Kotvy. Marek zůstane v dílně. Prohra.")
        );
        ViteznyScenarTest.provedKroky(hra, zaverProhry, true);

        HerniPlan plan = hra.getHerniPlan();
        assertTrue(hra.jeKonec(), "Po sobeckém odletu musí hra skončit");
        assertTrue(plan.isProhra(), "Po sobeckém odletu musí být nastavena prohra");
        assertFalse(plan.isVyhra(), "Při prohře nesmí být nastavena výhra");
    }
}
