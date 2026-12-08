package cz.vse.kotva;

import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Hra;
import cz.vse.kotva.logika.StavVeci;
import cz.vse.kotva.logika.Vec;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testy příkazu {@code prozkoumej} a rozšiřujícího prvku rozvaděč.
 */
class ProzkoumejTest {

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
    void bezParametruVypiseMisto() {
        assertEquals("""
                ČLUN
                Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.
                Východy: dok""", hra.zpracujPrikaz("prozkoumej"));
    }

    @Test
    void batohKdekoli() {
        assertEquals("Nemáš u sebe nic.\nObsazeno: 0/3.", hra.zpracujPrikaz("prozkoumej batoh"));
    }

    @Test
    void prenosnaVecNaZemiIVBatohu() {
        postavHraceDo("dok");
        String popisKarty = "Bílá servisní karta. Na rubu je tužkou laboratoř.";
        assertEquals(popisKarty, hra.zpracujPrikaz("prozkoumej karta"));
        hra.zpracujPrikaz("seber karta");
        hra.zpracujPrikaz("jdi prstenec");
        assertEquals(popisKarty, hra.zpracujPrikaz("prozkoumej karta"));
    }

    @Test
    void vecVJineMistnostiNevidi() {
        assertEquals("To tady nevidíš.", hra.zpracujPrikaz("prozkoumej karta"));
        assertEquals("To tady nevidíš.", hra.zpracujPrikaz("prozkoumej rozvadec"));
        assertEquals("To tady nevidíš.", hra.zpracujPrikaz("prozkoumej nic"));
    }

    @Test
    void rozvadecUvolniPojistkuJenPoprve() {
        postavHraceDo("strojovna");
        assertEquals(StavVeci.NENI, plan.getPojistkaStav());

        assertEquals("V rozvaděči chybí pojistka. Leží pod ním na zemi.", hra.zpracujPrikaz("prozkoumej rozvadec"));
        assertEquals(StavVeci.ZEME, plan.getPojistkaStav());
        assertEquals(List.of("pojistka"),
                plan.getProstor("strojovna").getVeciNaZemi().stream().map(Vec::getNazev).toList());

        assertEquals("Rozvaděč je prázdný. Pojistka už v něm není.", hra.zpracujPrikaz("prozkoumej rozvadec"));
        assertEquals(1, plan.getProstor("strojovna").getVeciNaZemi().size());

        hra.zpracujPrikaz("seber pojistka");
        assertEquals(StavVeci.INVENTAR, plan.getPojistkaStav());
        assertEquals("Rozvaděč je prázdný. Pojistka už v něm není.", hra.zpracujPrikaz("prozkoumej rozvadec"));
        assertEquals("Nožová pojistka do rozvodu ve velínu.", hra.zpracujPrikaz("prozkoumej pojistka"));
    }

    @Test
    void dvereVPrstenciPodleStavu() {
        postavHraceDo("prstenec");
        assertEquals("Dveře laboratoře. Zámek je bez proudu.", hra.zpracujPrikaz("prozkoumej dvere"));
        plan.setProud(true);
        assertEquals("Dveře laboratoře. Otevřou se kartou.", hra.zpracujPrikaz("prozkoumej dvere"));
        plan.setLaboratorOtevrena(true);
        assertEquals("Dveře laboratoře jsou otevřené.", hra.zpracujPrikaz("prozkoumej dvere"));
    }

    @Test
    void dvereVeVelinuAVDilne() {
        postavHraceDo("velin");
        assertEquals("Dveře komory. Jsou bez proudu.", hra.zpracujPrikaz("prozkoumej dvere"));
        assertEquals("Rozvodný panel. Chybí v něm pojistka.", hra.zpracujPrikaz("prozkoumej panel"));
        plan.setProud(true);
        assertEquals("Dveře komory jsou otevřené.", hra.zpracujPrikaz("prozkoumej dvere"));
        assertEquals("Rozvodný panel drží pojistku. Proud jde.", hra.zpracujPrikaz("prozkoumej panel"));

        postavHraceDo("dilna");
        assertEquals("Vnitřní dveře. Drží je Marek. Nejdou otevřít.", hra.zpracujPrikaz("prozkoumej dvere"));
    }

    @Test
    void zasuvkaADenik() {
        postavHraceDo("kajuty");
        assertEquals("Zásuvka v kóji. Otevře se klíčem.", hra.zpracujPrikaz("prozkoumej zasuvka"));
        assertEquals("Deník je v zamčené zásuvce.", hra.zpracujPrikaz("prozkoumej denik"));
        plan.setZasuvkaOtevrena(true);
        assertEquals("Zásuvka je otevřená. Uvnitř leží deník.", hra.zpracujPrikaz("prozkoumej zasuvka"));
        assertEquals("To se čte příkazem precist.", hra.zpracujPrikaz("prozkoumej denik"));
    }

    @Test
    void cidloAKonzole() {
        postavHraceDo("laborator");
        assertEquals("Kryt čidla je přišroubovaný nakřivo. Kontrolka bliká červeně.",
                hra.zpracujPrikaz("prozkoumej cidlo"));
        assertEquals("To se čte příkazem precist.", hra.zpracujPrikaz("prozkoumej displej"));
        plan.setKrytDole(true);
        assertEquals("Kryt je dole. Uvnitř byla jen záznamová karta, žádná trhlina.",
                hra.zpracujPrikaz("prozkoumej cidlo"));

        postavHraceDo("komora");
        assertEquals("Svorková konzole. Červená kontrolka. Čeká na kód.", hra.zpracujPrikaz("prozkoumej konzole"));
        plan.setSvorkaVolna(true);
        assertEquals("Svorková konzole. Zelená kontrolka. Svorka je volná.", hra.zpracujPrikaz("prozkoumej konzole"));
    }

    @Test
    void textyKeCteni() {
        assertEquals("To se čte příkazem precist.", hra.zpracujPrikaz("prozkoumej sos"));
        postavHraceDo("dok");
        assertEquals("To se čte příkazem precist.", hra.zpracujPrikaz("prozkoumej stitek"));
        postavHraceDo("prstenec");
        assertEquals("To se čte příkazem precist.", hra.zpracujPrikaz("prozkoumej schema"));
    }

    @Test
    void popisyMistnostiSeMeniPodleStavu() {
        postavHraceDo("kajuty");
        plan.setZasuvkaOtevrena(true);
        assertEquals("""
                KAJUTY
                Dvě kóje, otevřené skříňky a nedopitý hrnek. V jedné kóji je otevřená zásuvka. V ní leží deník.
                Východy: prstenec, osetrovna""", hra.zpracujPrikaz("prozkoumej"));

        postavHraceDo("dilna");
        plan.setZaznamStav(StavVeci.MAREK);
        assertEquals("""
                DÍLNA
                Ponk a vnitřní dveře. Zpoza nich Marek odpovídá a čeká, až odletíš. Dveře zůstávají zavřené.
                Východy: prstenec""", hra.zpracujPrikaz("prozkoumej"));
    }
}
