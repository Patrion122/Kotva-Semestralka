package io;

import logika.Batoh;
import logika.HerniPlan;
import logika.Prostor;
import logika.StavVeci;
import logika.Vec;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Ukládá rozehranou hru do textového souboru a načítá ji zpět.
 * <p>
 * Formát a všechna pravidla jsou v GDD v sekci {@code uloz a nacti}. Ukládá se jen
 * proměnlivý stav: místo, batoh, věci na zemi a stav zámků a událostí.
 * Při načítání se nejdřív celý soubor zkontroluje do pomocného objektu
 * {@link UlozenyStav} a teprve když je všechno v pořádku, přepíše se stav hry.
 * Poškozený soubor tak rozehranou hru nezmění ani částečně.
 */
public class UkladaniHry {

    /** Řádky, které musí být v souboru každý právě jednou. */
    private static final List<String> POVINNE_KLICE = List.of(
            "misto", "inventar", "klic", "pojistka", "zasuvka", "denik", "proud",
            "truhla", "laborator", "kryt", "zaznam", "svorka");

    private final Path soubor;

    /**
     * @param soubor cesta k souboru s uloženou hrou (ve hře {@code save.txt})
     */
    public UkladaniHry(Path soubor) {
        this.soubor = soubor;
    }

    /**
     * @return cesta k souboru s uloženou hrou
     */
    public Path getSoubor() {
        return soubor;
    }

    // ------------------------------------------------------------------ uložení

    /**
     * Zapíše stav hry do souboru v UTF-8. Starý soubor přepíše.
     *
     * @param plan herní plán s aktuálním stavem
     * @throws IOException když soubor nejde zapsat
     */
    public void uloz(HerniPlan plan) throws IOException {
        Files.write(soubor, vytvorRadky(plan), StandardCharsets.UTF_8);
    }

    /**
     * Převede stav hry na řádky souboru.
     *
     * @param plan herní plán s aktuálním stavem
     * @return řádky ve formátu z GDD
     */
    public List<String> vytvorRadky(HerniPlan plan) {
        List<String> radky = new ArrayList<>();
        radky.add("misto " + plan.getAktualniProstor().getNazev());
        List<Vec> batoh = plan.getBatoh().getVeci();
        radky.add("inventar " + (batoh.isEmpty() ? "prazdny" : spojNazvy(batoh)));
        // řádek zem jen pro prostory, kde něco leží
        plan.getProstory().stream()
                .filter(prostor -> !prostor.getVeciNaZemi().isEmpty())
                .map(prostor -> "zem " + prostor.getNazev() + ":" + spojNazvy(prostor.getVeciNaZemi()))
                .forEach(radky::add);
        radky.add("klic " + nazevStavu(plan.getKlicStav()));
        radky.add("pojistka " + nazevStavu(plan.getPojistkaStav()));
        radky.add("zasuvka " + (plan.isZasuvkaOtevrena() ? "otevrena" : "zavrena"));
        radky.add("denik " + (plan.isDenikPrecten() ? "precten" : "neprecten"));
        radky.add("proud " + (plan.isProud() ? "ano" : "ne"));
        radky.add("truhla " + (plan.isTruhlaOtevrena() ? "otevrena" : "zavrena"));
        radky.add("laborator " + (plan.isLaboratorOtevrena() ? "otevrena" : "zavrena"));
        radky.add("kryt " + (plan.isKrytDole() ? "dole" : "nahore"));
        radky.add("zaznam " + nazevStavu(plan.getZaznamStav()));
        radky.add("svorka " + (plan.isSvorkaVolna() ? "volna" : "drzi"));
        return radky;
    }

    private static String spojNazvy(List<Vec> veci) {
        return veci.stream()
                .map(Vec::getNazev)
                .collect(Collectors.joining(","));
    }

    private static String nazevStavu(StavVeci stav) {
        return stav.name().toLowerCase(Locale.ROOT);
    }

    // ------------------------------------------------------------------ načtení

    /**
     * Načte soubor, zkontroluje ho a teprve potom přepíše stav hry.
     *
     * @param plan herní plán, do kterého se uložený stav nahraje
     * @throws java.nio.file.NoSuchFileException když soubor neexistuje
     * @throws IOException když soubor nejde přečíst
     * @throws PoskozenaHraException když soubor porušuje formát nebo pravidla z GDD
     */
    public void nacti(HerniPlan plan) throws IOException, PoskozenaHraException {
        List<String> radky = Files.readAllLines(soubor, StandardCharsets.UTF_8);
        UlozenyStav stav = zkontroluj(radky, plan);
        stav.prepisDo(plan);
    }

    /**
     * Zkontroluje řádky uložené hry a převede je na pomocný objekt.
     * Herní plán se tu jen čte (kvůli názvům prostorů a věcí), nic se nemění.
     *
     * @param radky řádky souboru
     * @param plan  herní plán pro kontrolu názvů
     * @return zkontrolovaný uložený stav
     * @throws PoskozenaHraException když řádky porušují formát nebo pravidla z GDD
     */
    public UlozenyStav zkontroluj(List<String> radky, HerniPlan plan) throws PoskozenaHraException {
        Map<String, String> hodnoty = new HashMap<>();
        Map<String, List<String>> zem = new LinkedHashMap<>();
        rozdelRadky(radky, plan, hodnoty, zem);

        UlozenyStav s = new UlozenyStav();

        // hodnoty jednotlivých klíčů
        s.misto = hodnoty.get("misto");
        over(plan.getProstor(s.misto) != null, "neznámé místo " + s.misto);
        s.inventar = hodnoty.get("inventar").equals("prazdny")
                ? List.of()
                : rozdelVeci(hodnoty.get("inventar"), plan);
        s.zem = zem;
        s.klic = stavVeci(hodnoty, "klic", "neni", "zeme", "inventar", "spotrebovan");
        s.pojistka = stavVeci(hodnoty, "pojistka", "neni", "zeme", "inventar", "spotrebovan");
        s.zaznam = stavVeci(hodnoty, "zaznam", "neni", "zeme", "inventar", "marek");
        s.zasuvka = anoNe(hodnoty, "zasuvka", "otevrena", "zavrena");
        s.denik = anoNe(hodnoty, "denik", "precten", "neprecten");
        s.proud = anoNe(hodnoty, "proud", "ano", "ne");
        s.truhla = anoNe(hodnoty, "truhla", "otevrena", "zavrena");
        s.laborator = anoNe(hodnoty, "laborator", "otevrena", "zavrena");
        s.krytDole = anoNe(hodnoty, "kryt", "dole", "nahore");
        s.svorka = anoNe(hodnoty, "svorka", "volna", "drzi");

        zkontrolujVeci(s);
        zkontrolujPostup(s);
        return s;
    }

    // rozdělí řádky na povinné klíče a řádky zem; hlídá neznámé a zdvojené řádky
    private void rozdelRadky(List<String> radky, HerniPlan plan, Map<String, String> hodnoty,
                             Map<String, List<String>> zem) throws PoskozenaHraException {
        for (int i = 0; i < radky.size(); i++) {
            String radek = radky.get(i);
            if (i == 0 && radek.startsWith("﻿")) {
                // Poznámkový blok může na začátek souboru přidat BOM
                radek = radek.substring(1);
            }
            if (radek.isBlank()) {
                continue;
            }
            int mezera = radek.indexOf(' ');
            over(mezera > 0, "řádek bez hodnoty: " + radek);
            String klic = radek.substring(0, mezera);
            String hodnota = radek.substring(mezera + 1);

            if (klic.equals("zem")) {
                int dvojtecka = hodnota.indexOf(':');
                over(dvojtecka > 0, "řádek zem bez prostoru: " + radek);
                String prostor = hodnota.substring(0, dvojtecka);
                over(plan.getProstor(prostor) != null, "neznámý prostor " + prostor);
                over(!zem.containsKey(prostor), "prostor " + prostor + " má víc řádků zem");
                zem.put(prostor, rozdelVeci(hodnota.substring(dvojtecka + 1), plan));
            } else if (POVINNE_KLICE.contains(klic)) {
                over(!hodnoty.containsKey(klic), "zdvojený řádek " + klic);
                hodnoty.put(klic, hodnota);
            } else {
                throw new PoskozenaHraException("neznámý řádek: " + radek);
            }
        }
        over(hodnoty.keySet().containsAll(POVINNE_KLICE), "chybí povinný řádek");
    }

    // seznam věcí oddělených čárkou; každá musí být přenosná věc z katalogu
    private List<String> rozdelVeci(String seznam, HerniPlan plan) throws PoskozenaHraException {
        List<String> veci = Arrays.asList(seznam.split(",", -1));
        for (String vec : veci) {
            over(plan.getVec(vec) != null, "neznámá věc '" + vec + "'");
        }
        return veci;
    }

    // kde jsou věci: batoh, zem, žádná věc dvakrát, karta/rukavice/hadr/nářadí/klíč/pojistka/záznam
    private void zkontrolujVeci(UlozenyStav s) throws PoskozenaHraException {
        over(s.inventar.size() <= Batoh.KAPACITA, "v batohu je víc než " + Batoh.KAPACITA + " věci");

        List<String> naZemi = s.zem.values().stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        List<String> vsechny = Stream.concat(s.inventar.stream(), naZemi.stream())
                .collect(Collectors.toList());
        over(vsechny.stream().distinct().count() == vsechny.size(), "některá věc je uložená vícekrát");

        for (String vec : List.of("karta", "rukavice", "hadr")) {
            over(vsechny.contains(vec), vec + " chybí");
        }
        over(vsechny.contains("naradi") == s.truhla, "nářadí neodpovídá truhle");

        overUmisteni("klic", s.klic, s.inventar, naZemi);
        overUmisteni("pojistka", s.pojistka, s.inventar, naZemi);
        overUmisteni("zaznam", s.zaznam, s.inventar, naZemi);
    }

    // INVENTAR = věc je v batohu, ZEME = leží na zemi, jinak není nikde
    private void overUmisteni(String vec, StavVeci stav, List<String> inventar, List<String> naZemi)
            throws PoskozenaHraException {
        over(inventar.contains(vec) == (stav == StavVeci.INVENTAR), vec + " neodpovídá batohu");
        over(naZemi.contains(vec) == (stav == StavVeci.ZEME), vec + " neodpovídá zemi");
    }

    // závislosti postupu hrou a dosažitelnost místa
    private void zkontrolujPostup(UlozenyStav s) throws PoskozenaHraException {
        over(s.zasuvka == (s.klic == StavVeci.SPOTREBOVAN), "zásuvka neodpovídá klíči");
        over(s.proud == (s.pojistka == StavVeci.SPOTREBOVAN), "proud neodpovídá pojistce");
        over(s.krytDole == (s.zaznam != StavVeci.NENI), "kryt neodpovídá záznamu");
        over(!s.denik || s.zasuvka, "deník přečtený bez otevřené zásuvky");
        over(!s.truhla || s.denik, "truhla otevřená bez přečteného deníku");
        over(!s.laborator || s.proud, "laboratoř otevřená bez proudu");
        over(!s.krytDole || (s.laborator && s.truhla), "kryt dole bez laboratoře a truhly");
        over(!s.svorka || (s.zaznam == StavVeci.MAREK && s.proud), "svorka volná bez Marka a proudu");
        over(!(s.misto.equals("laborator") && !s.laborator), "hráč stojí v zavřené laboratoři");
        over(!(s.misto.equals("komora") && !s.proud), "hráč stojí v komoře bez proudu");
    }

    private static StavVeci stavVeci(Map<String, String> hodnoty, String klic, String... povolene)
            throws PoskozenaHraException {
        String hodnota = hodnoty.get(klic);
        over(Arrays.asList(povolene).contains(hodnota), "neplatná hodnota " + klic + " " + hodnota);
        return StavVeci.valueOf(hodnota.toUpperCase(Locale.ROOT));
    }

    private static boolean anoNe(Map<String, String> hodnoty, String klic, String ano, String ne)
            throws PoskozenaHraException {
        String hodnota = hodnoty.get(klic);
        over(hodnota.equals(ano) || hodnota.equals(ne), "neplatná hodnota " + klic + " " + hodnota);
        return hodnota.equals(ano);
    }

    private static void over(boolean podminka, String duvod) throws PoskozenaHraException {
        if (!podminka) {
            throw new PoskozenaHraException(duvod);
        }
    }

    /**
     * Pomocný objekt se zkontrolovaným obsahem uložené hry.
     * Vzniká jen z platného souboru, takže {@link #prepisDo(HerniPlan)} už nemůže selhat.
     */
    public static class UlozenyStav {
        private String misto;
        private List<String> inventar;
        private Map<String, List<String>> zem;
        private StavVeci klic;
        private StavVeci pojistka;
        private StavVeci zaznam;
        private boolean zasuvka;
        private boolean denik;
        private boolean proud;
        private boolean truhla;
        private boolean laborator;
        private boolean krytDole;
        private boolean svorka;

        private UlozenyStav() {
        }

        /**
         * Přepíše stav herního plánu podle uložené hry.
         *
         * @param plan herní plán, který se přepíše
         */
        public void prepisDo(HerniPlan plan) {
            plan.getBatoh().vyprazdni();
            plan.getProstory().forEach(Prostor::vyprazdniZem);
            zem.forEach((prostor, veci) ->
                    veci.forEach(vec -> plan.getProstor(prostor).polozVec(plan.getVec(vec))));
            inventar.forEach(vec -> plan.getBatoh().pridej(plan.getVec(vec)));

            plan.setKlicStav(klic);
            plan.setPojistkaStav(pojistka);
            plan.setZaznamStav(zaznam);
            plan.setZasuvkaOtevrena(zasuvka);
            plan.setDenikPrecten(denik);
            plan.setProud(proud);
            plan.setTruhlaOtevrena(truhla);
            plan.setLaboratorOtevrena(laborator);
            plan.setKrytDole(krytDole);
            plan.setSvorkaVolna(svorka);
            plan.setVyhra(false);
            plan.setProhra(false);
            plan.setAktualniProstor(plan.getProstor(misto));
        }
    }
}
