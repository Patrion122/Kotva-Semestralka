package cz.vse.kotva;

import cz.vse.kotva.logika.Batoh;
import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Hra;
import cz.vse.kotva.logika.StavVeci;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy třídy {@code Hra}: úvod, parsování vstupu, {@code pomoc}, {@code napoveda} a {@code konec}.
 */
class HraTest {

    private Hra hra;
    private HerniPlan plan;

    @BeforeEach
    void setUp() {
        hra = new Hra();
        plan = hra.getHerniPlan();
    }

    @Test
    void uvitani() {
        assertEquals("""
                Stanice Kotva. 03:10, automatické SOS: „Únik. Dok 2. Neotevírej laboratoř.“
                Než jsi doletěl, signál spadl. Jsi přisátý k doku 2. Napiš pomoc.

                ČLUN
                Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.
                Východy: dok""", hra.vratUvitani());
        assertEquals("clun", plan.getAktualniProstor().getNazev());
        assertFalse(hra.jeKonec());
    }

    @Test
    void prazdnyRadek() {
        assertEquals("Napiš nějaký příkaz.", hra.zpracujPrikaz(""));
        assertEquals("Napiš nějaký příkaz.", hra.zpracujPrikaz("   "));
        assertEquals("Napiš nějaký příkaz.", hra.zpracujPrikaz(null));
    }

    @Test
    void neznamyPrikaz() {
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("skoc"));
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("prosim otevri dvere"));
        assertEquals("clun", plan.getAktualniProstor().getNazev());
    }

    @Test
    void prilisMnohoSlov() {
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("jdi dok prstenec"));
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("pomoc navic"));
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("konec ted"));
        assertEquals(Hra.NEROZUMIM, hra.zpracujPrikaz("prozkoumej sos navic"));
        assertFalse(hra.jeKonec());
        assertEquals("clun", plan.getAktualniProstor().getNazev());
    }

    @Test
    void naVelikostiPismenNezalezi() {
        hra.zpracujPrikaz("  JDI   Dok  ");
        assertEquals("dok", plan.getAktualniProstor().getNazev());
        assertEquals("Sebral jsi kartu.\nNeseš: karta.\nObsazeno: 1/3.", hra.zpracujPrikaz("Seber KARTA"));
    }

    @Test
    void pomoc() {
        assertEquals("Příkazy: jdi, seber, poloz, prozkoumej, precist, pouzij, otevri, mluv, dej, zadej, odlet, "
                + "napoveda, pomoc, uloz, nacti, konec.\n"
                + "Příkazy se píšou bez diakritiky. Na velikosti písmen nezáleží.", hra.zpracujPrikaz("pomoc"));
    }

    @Test
    void konec() {
        assertEquals("Hra ukončena. Nic se neukládá.", hra.zpracujPrikaz("konec"));
        assertTrue(hra.jeKonec());
        assertFalse(plan.isVyhra());
        assertFalse(plan.isProhra());
    }

    /**
     * Projde všech 15 vět nápovědy v pořadí podle GDD. Stav se nastavuje přímo,
     * protože příkazy pouzij, otevri, mluv, dej a zadej jsou v dalších částech.
     */
    @Test
    void napovedaVsech15Stavu() {
        Batoh batoh = plan.getBatoh();

        assertEquals("V ošetřovně je Eva. Promluv s ní.", napoveda());

        plan.getProstor("osetrovna").polozVec(plan.getVec("klic"));
        assertEquals("Klíč leží na zemi. Seber ho a použij ho na zásuvku v kajutách.", napoveda());

        plan.getProstor("osetrovna").odeberVec("klic");
        batoh.pridej(plan.getVec("klic"));
        assertEquals("Klíč použij na zásuvku v kajutách.", napoveda());

        batoh.odeber("klic");
        plan.setKlicStav(StavVeci.SPOTREBOVAN);
        plan.setZasuvkaOtevrena(true);
        assertEquals("Přečti deník v kajutách.", napoveda());

        plan.setDenikPrecten(true);
        assertEquals("Truhla ve skladu se teď dá otevřít.", napoveda());

        plan.setTruhlaOtevrena(true);
        plan.getProstor("sklad").polozVec(plan.getVec("naradi"));
        assertEquals("Nářadí musíš mít u sebe. Z truhly vypadlo na zem skladu.", napoveda());

        plan.getProstor("sklad").odeberVec("naradi");
        batoh.pridej(plan.getVec("naradi"));
        assertEquals("Ve strojovně prozkoumej rozvaděč.", napoveda());

        plan.setAktualniProstor(plan.getProstor("strojovna"));
        hra.zpracujPrikaz("prozkoumej rozvadec");
        assertEquals("Pojistku musíš sebrat a použít ji na panel ve velínu.", napoveda());

        hra.zpracujPrikaz("seber pojistka");
        assertEquals("Pojistku použij na panel ve velínu.", napoveda());

        batoh.odeber("pojistka");
        plan.setPojistkaStav(StavVeci.SPOTREBOVAN);
        plan.setProud(true);
        assertEquals("Kartu od laboratoře musíš mít u sebe. Na začátku leží v doku.", napoveda());

        plan.getProstor("dok").odeberVec("karta");
        batoh.pridej(plan.getVec("karta"));
        assertEquals("Kartu použij v prstenci.", napoveda());

        plan.setLaboratorOtevrena(true);
        assertEquals("Nářadím sundej v laboratoři kryt čidla.", napoveda());

        plan.setKrytDole(true);
        plan.getProstor("laborator").polozVec(plan.getVec("zaznam"));
        assertEquals("Záznam z čidla dej Markovi v dílně. Když s ním odletíš ty, necháš ho tam.", napoveda());

        plan.getProstor("laborator").odeberVec("zaznam");
        plan.setZaznamStav(StavVeci.MAREK);
        assertEquals("V komoře zadej 0310.", napoveda());

        plan.setSvorkaVolna(true);
        assertEquals("Vrať se na člun a zadej odlet. Schránku v laboratoři neotvírej.", napoveda());
    }

    @Test
    void napovedaNemeniStav() {
        hra.zpracujPrikaz("napoveda");
        assertEquals("clun", plan.getAktualniProstor().getNazev());
        assertEquals(0, plan.getBatoh().getPocet());
        assertEquals(StavVeci.NENI, plan.getKlicStav());
    }

    private String napoveda() {
        return hra.zpracujPrikaz("napoveda");
    }
}
