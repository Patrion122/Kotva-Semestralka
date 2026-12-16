package logika;

import io.UkladaniHry;
import prikazy.IPrikaz;
import prikazy.PrikazCesta;
import prikazy.PrikazDej;
import prikazy.PrikazJdi;
import prikazy.PrikazKonec;
import prikazy.PrikazMluv;
import prikazy.PrikazNacti;
import prikazy.PrikazNapoveda;
import prikazy.PrikazOdlet;
import prikazy.PrikazOtevri;
import prikazy.PrikazPoloz;
import prikazy.PrikazPomoc;
import prikazy.PrikazPouzij;
import prikazy.PrikazPrecist;
import prikazy.PrikazProzkoumej;
import prikazy.PrikazSeber;
import prikazy.PrikazUloz;
import prikazy.PrikazZadej;

import java.nio.file.Path;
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
    private final UkladaniHry ukladani;
    private boolean konecHry;

    /**
     * Vytvoří novou hru ve výchozím stavu. Ukládá se do {@code save.txt}
     * ve složce, odkud se hra spouští.
     */
    public Hra() {
        this(Path.of("save.txt"));
    }

    /**
     * Vytvoří novou hru, která ukládá do zadaného souboru (využívají testy).
     *
     * @param souborUlozeni cesta k souboru pro {@code uloz} a {@code nacti}
     */
    public Hra(Path souborUlozeni) {
        herniPlan = new HerniPlan();
        platnePrikazy = new SeznamPrikazu();
        ukladani = new UkladaniHry(souborUlozeni);
        zaregistrujPrikazy();
    }

    /**
     * Zaregistruje všechny příkazy hry. Každý příkaz má jeden řádek.
     */
    private void zaregistrujPrikazy() {
        platnePrikazy.vlozPrikaz(new PrikazJdi(herniPlan)); //konstruktor vytvoří objekt a uloží si do něj odkaz na herniPlan
        platnePrikazy.vlozPrikaz(new PrikazCesta(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazSeber(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazPoloz(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazProzkoumej(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazPrecist(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazOtevri(herniPlan, this));
        platnePrikazy.vlozPrikaz(new PrikazOdlet(herniPlan, this));
        platnePrikazy.vlozPrikaz(new PrikazMluv(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazDej(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazNapoveda(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazPomoc());
        platnePrikazy.vlozPrikaz(new PrikazKonec(this));
        platnePrikazy.vlozPrikaz(new PrikazPouzij(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazZadej(herniPlan));
        platnePrikazy.vlozPrikaz(new PrikazUloz(herniPlan, ukladani));
        platnePrikazy.vlozPrikaz(new PrikazNacti(herniPlan, ukladani));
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
        String[] slova = radek.trim().toLowerCase(Locale.ROOT).split("\\s+"); //   → ["pouzij", "klic", "zasuvka"]
        Optional<IPrikaz> prikaz = platnePrikazy.vratPrikaz(slova[0]); //pouzij
        String[] parametry = Arrays.copyOfRange(slova, 1, slova.length); //   → ["klic", "zasuvka"]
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
