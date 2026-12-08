package logika;

import prvky.Eva;
import prvky.Marek;
import prvky.RozsirujiciPrvek;
import prvky.Rozvadec;
import prvky.Schranka;
import prvky.Truhla;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Herní plán stanice Kotva.
 * <p>
 * Vytvoří všech 12 prostorů s východy, pevné věci, rozšiřující prvky a výchozí rozmístění
 * přenosných věcí. Obsahuje katalog všech přenosných věcí a drží celý proměnlivý stav hry
 * (pozici hráče, batoh a stav zámků a událostí). Ostatní třídy stav jen čtou a mění
 * přes gettery a settery této třídy.
 */
public class HerniPlan {

    private final Map<String, Prostor> prostory = new LinkedHashMap<>();
    private final Map<String, Vec> katalogVeci = new LinkedHashMap<>();
    private final Batoh batoh = new Batoh();
    private Prostor aktualniProstor;

    private StavVeci klicStav = StavVeci.NENI;
    private StavVeci pojistkaStav = StavVeci.NENI;
    private StavVeci zaznamStav = StavVeci.NENI;
    private boolean zasuvkaOtevrena;
    private boolean denikPrecten;
    private boolean proud;
    private boolean truhlaOtevrena;
    private boolean laboratorOtevrena;
    private boolean krytDole;
    private boolean svorkaVolna;
    private boolean vyhra;
    private boolean prohra;

    /**
     * Vytvoří novou hru: svět ve výchozím stavu, hráč stojí na člunu.
     */
    public HerniPlan() {
        vytvorKatalogVeci();
        vytvorProstory();
        vytvorVychody();
        vytvorPevneVeci();
        rozmistiStartovniVeci();
        zaregistrujPrvky();
        aktualniProstor = getProstor("clun");
    }

    // ------------------------------------------------------------------ inicializace

    private void vytvorKatalogVeci() {
        pridejDoKatalogu(new Vec("karta", "kartu", "Bílá servisní karta. Na rubu je tužkou laboratoř."));
        pridejDoKatalogu(new Vec("klic", "klíč", "Malý klíč od zásuvky v kajutách."));
        pridejDoKatalogu(new Vec("rukavice", "rukavice", "Pracovní rukavice. Na zámek ani na čidlo nestačí."));
        pridejDoKatalogu(new Vec("hadr", "hadr", "Ušpiněný hadr. K ničemu."));
        pridejDoKatalogu(new Vec("naradi", "nářadí", "Šroubovák a malý klíč na kryt čidla."));
        pridejDoKatalogu(new Vec("pojistka", "pojistku", "Nožová pojistka do rozvodu ve velínu."));
        pridejDoKatalogu(new Vec("zaznam", "záznam", "Čip z čidla 2. Pořád stejná hodnota úniku a tužkou: schránka drží."));
    }

    private void pridejDoKatalogu(Vec vec) {
        katalogVeci.put(vec.getNazev(), vec);
    }

    private void vytvorProstory() {
        pridejProstor(new Prostor("clun", "ČLUN",
                () -> "Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS."));
        pridejProstor(new Prostor("dok", "DOK 2",
                () -> "Přistávací modul je prázdný. Člun posádky chybí. U stěny je roztržený štítek."));
        pridejProstor(new Prostor("prstenec", "PRSTENEC",
                () -> "Kruhová chodba. Na zdi je nouzové schéma. "
                        + (laboratorOtevrena ? "Dveře laboratoře jsou otevřené." : "Dveře laboratoře jsou zavřené.")));
        pridejProstor(new Prostor("kajuty", "KAJUTY",
                () -> "Dvě kóje, otevřené skříňky a nedopitý hrnek. "
                        + (zasuvkaOtevrena
                        ? "V jedné kóji je otevřená zásuvka. V ní leží deník."
                        : "V jedné kóji je zamčená zásuvka.")));
        pridejProstor(new Prostor("osetrovna", "OŠETŘOVNA",
                () -> "Převržené lehátko a skříň s obvazy. U stěny stojí Eva."));
        pridejProstor(new Prostor("dilna", "DÍLNA",
                () -> getZaznamStav() == StavVeci.MAREK
                        ? "Ponk a vnitřní dveře. Zpoza nich Marek odpovídá a čeká, až odletíš. Dveře zůstávají zavřené."
                        : "Ponk a vnitřní dveře. Zpoza nich je slyšet Marek."));
        pridejProstor(new Prostor("velin", "VELÍN",
                () -> proud
                        ? "Pult svítí nouzově. Rozvodný panel drží pojistku. Dveře komory jsou otevřené."
                        : "Tmavý pult. Obrazovky jsou mrtvé. Uprostřed je rozvodný panel. Dveře komory jsou bez proudu."));
        pridejProstor(new Prostor("strojovna", "STROJOVNA",
                () -> "Generátor běží naprázdno. Na zdi je rozvaděč s odklopenými dvířky."));
        pridejProstor(new Prostor("sklad", "SKLAD",
                () -> truhlaOtevrena
                        ? "Regály a otevřená zelená truhla. Číselník je klidný."
                        : "Regály a zelená truhla u zdi. Na víku je číselník."));
        pridejProstor(new Prostor("sklenik", "SKLENÍK",
                () -> "Vypnuté lampy a suché truhlíky."));
        pridejProstor(new Prostor("komora", "KOMORA",
                () -> "Úzká přechodová komora. Na stěně je svorková konzole. "
                        + (svorkaVolna ? "Světlo na ní je zelené." : "Světlo na ní je červené.")));
        pridejProstor(new Prostor("laborator", "LABORATOŘ",
                () -> "Nouzové světlo, čidlo s červenou kontrolkou a displej. "
                        + "U zdi je zavřená schránka s nápisem NEOTEVÍRAT."));
    }

    private void pridejProstor(Prostor prostor) {
        prostory.put(prostor.getNazev(), prostor);
    }

    private void vytvorVychody() {
        spoj("clun", "dok");
        spoj("dok", "clun", "prstenec");
        spoj("prstenec", "dok", "kajuty", "dilna", "velin", "sklad", "laborator");
        spoj("kajuty", "prstenec", "osetrovna");
        spoj("osetrovna", "kajuty");
        spoj("dilna", "prstenec");
        spoj("velin", "prstenec", "strojovna", "komora");
        spoj("strojovna", "velin");
        spoj("sklad", "prstenec", "sklenik");
        spoj("sklenik", "sklad");
        spoj("komora", "velin");
        spoj("laborator", "prstenec");
    }

    private void spoj(String odkud, String... kam) {
        Prostor prostor = getProstor(odkud);
        for (String soused : kam) {
            prostor.pridejVychod(getProstor(soused));
        }
    }

    private void vytvorPevneVeci() {
        String keCteni = "To se čte příkazem precist.";
        getProstor("clun").pridejPevnouVec(new Vec("sos", () -> keCteni));
        getProstor("dok").pridejPevnouVec(new Vec("stitek", () -> keCteni));
        getProstor("prstenec").pridejPevnouVec(new Vec("schema", () -> keCteni));
        getProstor("prstenec").pridejPevnouVec(new Vec("dvere", () -> {
            if (laboratorOtevrena) {
                return "Dveře laboratoře jsou otevřené.";
            }
            return proud ? "Dveře laboratoře. Otevřou se kartou." : "Dveře laboratoře. Zámek je bez proudu.";
        }));
        getProstor("kajuty").pridejPevnouVec(new Vec("zasuvka", () -> zasuvkaOtevrena
                ? "Zásuvka je otevřená. Uvnitř leží deník."
                : "Zásuvka v kóji. Otevře se klíčem."));
        getProstor("kajuty").pridejPevnouVec(new Vec("denik", () -> zasuvkaOtevrena
                ? keCteni
                : "Deník je v zamčené zásuvce."));
        getProstor("dilna").pridejPevnouVec(new Vec("dvere",
                () -> "Vnitřní dveře. Drží je Marek. Nejdou otevřít."));
        getProstor("velin").pridejPevnouVec(new Vec("panel", () -> proud
                ? "Rozvodný panel drží pojistku. Proud jde."
                : "Rozvodný panel. Chybí v něm pojistka."));
        getProstor("velin").pridejPevnouVec(new Vec("dvere", () -> proud
                ? "Dveře komory jsou otevřené."
                : "Dveře komory. Jsou bez proudu."));
        getProstor("komora").pridejPevnouVec(new Vec("konzole", () -> svorkaVolna
                ? "Svorková konzole. Zelená kontrolka. Svorka je volná."
                : "Svorková konzole. Červená kontrolka. Čeká na kód."));
        getProstor("laborator").pridejPevnouVec(new Vec("cidlo", () -> krytDole
                ? "Kryt je dole. Uvnitř byla jen záznamová karta, žádná trhlina."
                : "Kryt čidla je přišroubovaný nakřivo. Kontrolka bliká červeně."));
        getProstor("laborator").pridejPevnouVec(new Vec("displej", () -> keCteni));
    }

    private void rozmistiStartovniVeci() {
        getProstor("dok").polozVec(getVec("karta"));
        getProstor("sklenik").polozVec(getVec("rukavice"));
        getProstor("sklenik").polozVec(getVec("hadr"));
    }

    /**
     * Zaregistruje rozšiřující prvky do jejich prostorů. Každý prvek má jeden řádek.
     */
    private void zaregistrujPrvky() {
        pridejPrvek(new Rozvadec(getProstor("strojovna")));
        pridejPrvek(new Truhla(getProstor("sklad")));
        pridejPrvek(new Schranka(getProstor("laborator")));
        pridejPrvek(new Eva(getProstor("osetrovna")));
        pridejPrvek(new Marek(getProstor("dilna")));
    }

    private void pridejPrvek(RozsirujiciPrvek prvek) {
        prvek.getProstor().pridejPrvek(prvek);
    }

    // ------------------------------------------------------------------ prostory a věci

    /**
     * @param nazev název prostoru bez diakritiky
     * @return prostor, nebo {@code null}, pokud takový prostor neexistuje
     */
    public Prostor getProstor(String nazev) {
        return prostory.get(nazev);
    }

    /**
     * @return neměnná kolekce všech 12 prostorů v pořadí z GDD
     */
    public Collection<Prostor> getProstory() {
        return Collections.unmodifiableCollection(prostory.values());
    }

    /**
     * Vrátí přenosnou věc z katalogu. Každá přenosná věc existuje ve hře jen jednou,
     * takže věci, které během hry vznikají ({@code klic}, {@code pojistka}, {@code naradi},
     * {@code zaznam}), se berou vždy odsud.
     *
     * @param nazev název věci bez diakritiky
     * @return věc z katalogu, nebo {@code null}, pokud taková přenosná věc není
     */
    public Vec getVec(String nazev) {
        return katalogVeci.get(nazev);
    }

    /**
     * @return neměnná kolekce všech 7 přenosných věcí
     */
    public Collection<Vec> getKatalogVeci() {
        return Collections.unmodifiableCollection(katalogVeci.values());
    }

    /**
     * Zjistí, jestli přenosná věc leží na zemi v některém prostoru.
     *
     * @param nazevVeci název věci
     * @return {@code true}, pokud věc leží na zemi kdekoli na stanici
     */
    public boolean jeNaZemi(String nazevVeci) {
        return prostory.values().stream()
                .anyMatch(prostor -> prostor.najdiVecNaZemi(nazevVeci).isPresent());
    }

    /**
     * Vrátí, proč se do cílového prostoru zatím nedá vejít.
     *
     * @param cil cílový prostor
     * @return hláška zamčeného přechodu, nebo prázdný Optional, pokud je přechod volný
     */
    public Optional<String> getDuvodZamceni(Prostor cil) {
        if (cil.getNazev().equals("laborator") && !laboratorOtevrena) {
            return Optional.of(proud
                    ? "Dveře laboratoře jsou na kartu."
                    : "Dveře laboratoře jsou bez proudu.");
        }
        if (cil.getNazev().equals("komora") && !proud) {
            return Optional.of("Dveře komory jsou bez proudu.");
        }
        return Optional.empty();
    }

    /**
     * @return prostor, ve kterém hráč stojí
     */
    public Prostor getAktualniProstor() {
        return aktualniProstor;
    }

    /**
     * @param aktualniProstor prostor, do kterého se hráč přesune
     */
    public void setAktualniProstor(Prostor aktualniProstor) {
        this.aktualniProstor = aktualniProstor;
    }

    /**
     * @return batoh hráče
     */
    public Batoh getBatoh() {
        return batoh;
    }

    // ------------------------------------------------------------------ stav věcí

    /**
     * Vrátí stav věci, která během hry vzniká. Když věc právě leží v batohu, vrátí
     * {@link StavVeci#INVENTAR}; když leží na zemi, {@link StavVeci#ZEME}. Jinak vrátí
     * uloženou hodnotu ({@code NENI}, {@code SPOTREBOVAN} nebo {@code MAREK}).
     * Sebrání a položení tak není potřeba hlídat ručně.
     */
    private StavVeci odvodStav(String nazevVeci, StavVeci ulozenyStav) {
        if (batoh.obsahuje(nazevVeci)) {
            return StavVeci.INVENTAR;
        }
        if (jeNaZemi(nazevVeci)) {
            return StavVeci.ZEME;
        }
        return ulozenyStav;
    }

    /**
     * @return stav klíče ({@code NENI}, {@code ZEME}, {@code INVENTAR}, {@code SPOTREBOVAN});
     *         {@code ZEME} a {@code INVENTAR} se odvozují z toho, kde klíč právě je
     */
    public StavVeci getKlicStav() {
        return odvodStav("klic", klicStav);
    }

    /**
     * @param klicStav nový stav klíče; po použití na zásuvku {@code SPOTREBOVAN}
     */
    public void setKlicStav(StavVeci klicStav) {
        this.klicStav = klicStav;
    }

    /**
     * @return stav pojistky ({@code NENI}, {@code ZEME}, {@code INVENTAR}, {@code SPOTREBOVAN});
     *         {@code ZEME} a {@code INVENTAR} se odvozují z toho, kde pojistka právě je
     */
    public StavVeci getPojistkaStav() {
        return odvodStav("pojistka", pojistkaStav);
    }

    /**
     * @param pojistkaStav nový stav pojistky; po použití na panel {@code SPOTREBOVAN}
     */
    public void setPojistkaStav(StavVeci pojistkaStav) {
        this.pojistkaStav = pojistkaStav;
    }

    /**
     * @return stav záznamu ({@code NENI}, {@code ZEME}, {@code INVENTAR}, {@code MAREK});
     *         {@code ZEME} a {@code INVENTAR} se odvozují z toho, kde záznam právě je
     */
    public StavVeci getZaznamStav() {
        return odvodStav("zaznam", zaznamStav);
    }

    /**
     * @param zaznamStav nový stav záznamu; po předání Markovi {@code MAREK}
     */
    public void setZaznamStav(StavVeci zaznamStav) {
        this.zaznamStav = zaznamStav;
    }

    // ------------------------------------------------------------------ zámky a události

    /**
     * @return {@code true}, pokud je zásuvka v kajutách otevřená
     */
    public boolean isZasuvkaOtevrena() {
        return zasuvkaOtevrena;
    }

    /**
     * @param zasuvkaOtevrena nový stav zásuvky
     */
    public void setZasuvkaOtevrena(boolean zasuvkaOtevrena) {
        this.zasuvkaOtevrena = zasuvkaOtevrena;
    }

    /**
     * @return {@code true}, pokud hráč úspěšně přečetl deník
     */
    public boolean isDenikPrecten() {
        return denikPrecten;
    }

    /**
     * @param denikPrecten nový stav deníku
     */
    public void setDenikPrecten(boolean denikPrecten) {
        this.denikPrecten = denikPrecten;
    }

    /**
     * @return {@code true}, pokud jde proud (pojistka je v panelu)
     */
    public boolean isProud() {
        return proud;
    }

    /**
     * @param proud nový stav proudu
     */
    public void setProud(boolean proud) {
        this.proud = proud;
    }

    /**
     * @return {@code true}, pokud je truhla ve skladu otevřená
     */
    public boolean isTruhlaOtevrena() {
        return truhlaOtevrena;
    }

    /**
     * @param truhlaOtevrena nový stav truhly
     */
    public void setTruhlaOtevrena(boolean truhlaOtevrena) {
        this.truhlaOtevrena = truhlaOtevrena;
    }

    /**
     * @return {@code true}, pokud jsou dveře laboratoře odemčené kartou
     */
    public boolean isLaboratorOtevrena() {
        return laboratorOtevrena;
    }

    /**
     * @param laboratorOtevrena nový stav dveří laboratoře
     */
    public void setLaboratorOtevrena(boolean laboratorOtevrena) {
        this.laboratorOtevrena = laboratorOtevrena;
    }

    /**
     * @return {@code true}, pokud je kryt čidla sundaný
     */
    public boolean isKrytDole() {
        return krytDole;
    }

    /**
     * @param krytDole nový stav krytu čidla
     */
    public void setKrytDole(boolean krytDole) {
        this.krytDole = krytDole;
    }

    /**
     * @return {@code true}, pokud karanténní svorka člun už nedrží
     */
    public boolean isSvorkaVolna() {
        return svorkaVolna;
    }

    /**
     * @param svorkaVolna nový stav svorky
     */
    public void setSvorkaVolna(boolean svorkaVolna) {
        this.svorkaVolna = svorkaVolna;
    }

    /**
     * @return {@code true}, pokud hráč vyhrál
     */
    public boolean isVyhra() {
        return vyhra;
    }

    /**
     * @param vyhra nový stav výhry
     */
    public void setVyhra(boolean vyhra) {
        this.vyhra = vyhra;
    }

    /**
     * @return {@code true}, pokud hráč prohrál
     */
    public boolean isProhra() {
        return prohra;
    }

    /**
     * @param prohra nový stav prohry
     */
    public void setProhra(boolean prohra) {
        this.prohra = prohra;
    }
}
