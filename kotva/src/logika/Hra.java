package logika;

import prikazy.IPrikaz;
import prikazy.PrikazJdi;
import prikazy.PrikazKonec;
import prikazy.PrikazNapoveda;
import prikazy.PrikazOdlet;
import prikazy.PrikazOtevri;
import prikazy.PrikazPoloz;
import prikazy.PrikazPomoc;
import prikazy.PrikazPrecist;
import prikazy.PrikazProzkoumej;
import prikazy.PrikazSeber;

import java.util.Arrays;
import java.util.Locale;
import java.util.Optional;

/**
 * Hlavní třída logiky hry. Vytvoří herní plán, zaregistruje příkazy
 * a zpracovává řádky, které hráč napíše.
 */
public class Hra {

    /** Hláška pro neznámý příkaz nebo příliš mnoho slov. */
    public static final String NEROZUMIM = "Tomu nerozumím. Napiš pomoc.";

    private final HerniPlan herniPlan;
    private final SeznamPrikazu platnePrikazy;
    private boolean konecHry;

    /**
     * Vytvoří novou hru ve výchozím stavu.
     */
    public Hra() {
        herniPlan = new HerniPlan();
        platnePrikazy = new SeznamPrikazu();
        zaregistrujPrikazy();
    }

    /**
     * Zaregistruje všechny příkazy hry. Každý příkaz má jeden řádek.
     */
    private void zaregistrujPrikazy() {
        platnePrikazy.vlozPrikaz(new PrikazJdi(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazSeber(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazPoloz(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazProzkoumej(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazPrecist(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazOtevri(herniPlan, this));
        platnePrikazy.vlozPrikaz(new PrikazOdlet(herniPlan, this));
        platnePrikazy.vlozPrikaz(new PrikazNapoveda(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazPomoc());
        platnePrikazy.vlozPrikaz(new PrikazKonec(this));
    }

    /**
     * @return úvodní text hry následovaný výpisem startovního místa
     */
    public String vratUvitani() {
        return "Stanice Kotva. 03:10, automatické SOS: „Únik. Dok 2. Neotevírej laboratoř.“\n"
                + "Než jsi doletěl, signál spadl. Jsi přisátý k doku 2. Napiš pomoc.\n"
                + "\n"
                + herniPlan.getAktualniProstor().dlouhyPopis();
    }

    /**
     * Zpracuje jeden řádek, který hráč napsal. Na velikosti písmen nezáleží.
     *
     * @param radek zadaný řádek, může být i prázdný nebo {@code null}
     * @return text, který hra vypíše
     */
    public String zpracujPrikaz(String radek) {
        if (radek == null || radek.isBlank()) {
            return "Napiš nějaký příkaz.";
        }
        String[] slova = radek.trim().toLowerCase(Locale.ROOT).split("\\s+");
        Optional<IPrikaz> prikaz = platnePrikazy.vratPrikaz(slova[0]);
        String[] parametry = Arrays.copyOfRange(slova, 1, slova.length);
        if (prikaz.isEmpty() || parametry.length > prikaz.get().getMaxParametru()) {
            return NEROZUMIM;
        }
        return prikaz.get().provedPrikaz(parametry);
    }

    /**
     * @return {@code true}, pokud hra skončila (konec, výhra nebo prohra)
     */
    public boolean jeKonec() {
        return konecHry;
    }

    /**
     * @param konecHry {@code true} ukončí hru
     */
    public void setKonec(boolean konecHry) {
        this.konecHry = konecHry;
    }

    /**
     * @return herní plán s aktuálním stavem hry
     */
    public HerniPlan getHerniPlan() {
        return herniPlan;
    }
}
