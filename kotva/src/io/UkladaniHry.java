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
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Ukládá hru do souboru a načítá ji zpět.
 * Při načítání se soubor nejdřív celý zkontroluje podle pravidel z GDD
 * a teprve potom se přepíše hra, takže poškozený soubor hru nezmění.
 */
public class UkladaniHry {

    private static final Map<String, List<String>> POVOLENE = Map.of(
            "klic", List.of("neni", "zeme", "inventar", "spotrebovan"),
            "pojistka", List.of("neni", "zeme", "inventar", "spotrebovan"),
            "zaznam", List.of("neni", "zeme", "inventar", "marek"),
            "zasuvka", List.of("zavrena", "otevrena"),
            "denik", List.of("neprecten", "precten"),
            "proud", List.of("ne", "ano"),
            "truhla", List.of("zavrena", "otevrena"),
            "laborator", List.of("zavrena", "otevrena"),
            "kryt", List.of("nahore", "dole"),
            "svorka", List.of("drzi", "volna"));

    private final Path soubor;

    // co se přečetlo ze souboru
    private final Map<String, String> hodnoty = new HashMap<>();          // proud -> ano
    private final Map<String, List<String>> zem = new LinkedHashMap<>();  // sklenik -> [rukavice, hadr]
    private final List<String> inventar = new ArrayList<>();

    /**
     * @param soubor cesta k souboru s uloženou hrou
     */
    public UkladaniHry(Path soubor) {
        this.soubor = soubor;
    }

    /**
     * Zapíše stav hry do souboru a starý soubor přepíše.
     *
     * @param plan herní plán s aktuálním stavem
     * @throws IOException když soubor nejde zapsat
     */
    public void uloz(HerniPlan plan) throws IOException {
        List<String> radky = new ArrayList<>();
        radky.add("misto " + plan.getAktualniProstor().getNazev());
        List<Vec> batoh = plan.getBatoh().getVeci();
        radky.add("inventar " + (batoh.isEmpty() ? "prazdny" : spoj(batoh)));
        for (Prostor prostor : plan.getProstory()) {
            if (!prostor.getVeciNaZemi().isEmpty()) {
                radky.add("zem " + prostor.getNazev() + ":" + spoj(prostor.getVeciNaZemi()));
            }
        }
        radky.add("klic " + plan.getKlicStav().name().toLowerCase(Locale.ROOT));
        radky.add("pojistka " + plan.getPojistkaStav().name().toLowerCase(Locale.ROOT));
        radky.add("zasuvka " + (plan.isZasuvkaOtevrena() ? "otevrena" : "zavrena"));
        radky.add("denik " + (plan.isDenikPrecten() ? "precten" : "neprecten"));
        radky.add("proud " + (plan.isProud() ? "ano" : "ne"));
        radky.add("truhla " + (plan.isTruhlaOtevrena() ? "otevrena" : "zavrena"));
        radky.add("laborator " + (plan.isLaboratorOtevrena() ? "otevrena" : "zavrena"));
        radky.add("kryt " + (plan.isKrytDole() ? "dole" : "nahore"));
        radky.add("zaznam " + plan.getZaznamStav().name().toLowerCase(Locale.ROOT));
        radky.add("svorka " + (plan.isSvorkaVolna() ? "volna" : "drzi"));
        Files.write(soubor, radky, StandardCharsets.UTF_8);
    }

    /**
     * Přečte soubor, zkontroluje ho a teprve potom přepíše stav hry.
     *
     * @param plan herní plán, do kterého se uložená hra nahraje
     * @throws java.nio.file.NoSuchFileException když soubor neexistuje
     * @throws IOException                       když soubor nejde přečíst
     * @throws PoskozenaHraException             když soubor porušuje pravidla z GDD
     */
    public void nacti(HerniPlan plan) throws IOException, PoskozenaHraException {
        hodnoty.clear();
        zem.clear();
        inventar.clear();
        for (String radek : Files.readAllLines(soubor, StandardCharsets.UTF_8)) {
            radek = radek.replace("﻿", ""); // Předtím se odstraní BOM (neviditelný znak \uFEFF, který přidává Poznámkový blok) a prázdné řádky se přeskočí.
            if (!radek.isBlank()) {
                prectiRadek(radek, plan);
            }
        }
        zkontrolujHodnoty(plan);
        zkontrolujVeci();
        zkontrolujPostup();
        prepisHru(plan); // sem se dojde, jen když všechny kontroly prošly
    }

    private void prectiRadek(String radek, HerniPlan plan) throws PoskozenaHraException {
        String[] casti = radek.split(" ", 2); //["proud", "ne"]
        over(casti.length == 2, "řádek bez hodnoty: " + radek);
        String klic = casti[0];
        String hodnota = casti[1];

        if (klic.equals("zem")) {
            String[] mistoAVeci = hodnota.split(":", 2); //["zem", "sklenik:rukavice,hadr"]
            String prostor = mistoAVeci[0];
            over(mistoAVeci.length == 2, "řádek zem bez místnosti: " + radek);
            over(plan.getProstor(prostor) != null, "neznámý prostor " + prostor);
            over(!zem.containsKey(prostor), "prostor " + prostor + " má víc řádků zem");
            zem.put(prostor, rozdelVeci(mistoAVeci[1], plan));
        } else if (klic.equals("misto") || klic.equals("inventar") || POVOLENE.containsKey(klic)) {
            over(!hodnoty.containsKey(klic), "zdvojený řádek " + klic);
            hodnoty.put(klic, hodnota);
        } else {
            throw new PoskozenaHraException("neznámý řádek: " + radek);
        }
    }

    private void zkontrolujHodnoty(HerniPlan plan) throws PoskozenaHraException {
        over(hodnoty.containsKey("misto") && hodnoty.containsKey("inventar")
                && hodnoty.keySet().containsAll(POVOLENE.keySet()), "chybí povinný řádek");
        over(plan.getProstor(hodnoty.get("misto")) != null, "neznámé místo " + hodnoty.get("misto"));
        if (!je("inventar", "prazdny")) {
            inventar.addAll(rozdelVeci(hodnoty.get("inventar"), plan));
        }
        for (String klic : POVOLENE.keySet()) {
            over(POVOLENE.get(klic).contains(hodnoty.get(klic)), "neplatná hodnota " + klic + " " + hodnoty.get(klic));
        }
    }

    private void zkontrolujVeci() throws PoskozenaHraException {
        List<String> vsechny = new ArrayList<>(inventar);
        zem.values().forEach(vsechny::addAll);

        over(inventar.size() <= Batoh.KAPACITA, "v batohu je víc než " + Batoh.KAPACITA + " věci");
        over(new HashSet<>(vsechny).size() == vsechny.size(), "některá věc je uložená vícekrát");
        for (String vec : List.of("karta", "rukavice", "hadr")) {
            over(vsechny.contains(vec), vec + " chybí");
        }
        over(vsechny.contains("naradi") == je("truhla", "otevrena"), "nářadí neodpovídá truhle");

        for (String vec : List.of("klic", "pojistka", "zaznam")) {
            boolean vBatohu = inventar.contains(vec);
            boolean naZemi = vsechny.contains(vec) && !vBatohu;
            over(vBatohu == je(vec, "inventar"), vec + " neodpovídá batohu");
            over(naZemi == je(vec, "zeme"), vec + " neodpovídá zemi");
        }
    }

    private void zkontrolujPostup() throws PoskozenaHraException {
        over(je("zasuvka", "otevrena") == je("klic", "spotrebovan"), "zásuvka neodpovídá klíči");
        over(je("proud", "ano") == je("pojistka", "spotrebovan"), "proud neodpovídá pojistce");
        over(je("kryt", "dole") != je("zaznam", "neni"), "kryt neodpovídá záznamu");

        vyzaduje(je("denik", "precten"), je("zasuvka", "otevrena"), "deník přečtený bez otevřené zásuvky");
        vyzaduje(je("truhla", "otevrena"), je("denik", "precten"), "truhla otevřená bez přečteného deníku");
        vyzaduje(je("laborator", "otevrena"), je("proud", "ano"), "laboratoř otevřená bez proudu");
        vyzaduje(je("kryt", "dole"), je("laborator", "otevrena") && je("truhla", "otevrena"),
                "kryt dole bez laboratoře a truhly");
        vyzaduje(je("svorka", "volna"), je("zaznam", "marek") && je("proud", "ano"),
                "svorka volná bez Marka a proudu");
        vyzaduje(je("misto", "laborator"), je("laborator", "otevrena"), "hráč stojí v zavřené laboratoři");
        vyzaduje(je("misto", "komora"), je("proud", "ano"), "hráč stojí v komoře bez proudu");
    }

    private void prepisHru(HerniPlan plan) {
        plan.getBatoh().vyprazdni();
        plan.getProstory().forEach(Prostor::vyprazdniZem);
        zem.forEach((prostor, veci) ->
                veci.forEach(vec -> plan.getProstor(prostor).polozVec(plan.getVec(vec))));
        inventar.forEach(vec -> plan.getBatoh().pridej(plan.getVec(vec)));

        plan.setKlicStav(stav("klic"));
        plan.setPojistkaStav(stav("pojistka"));
        plan.setZaznamStav(stav("zaznam"));
        plan.setZasuvkaOtevrena(je("zasuvka", "otevrena"));
        plan.setDenikPrecten(je("denik", "precten"));
        plan.setProud(je("proud", "ano"));
        plan.setTruhlaOtevrena(je("truhla", "otevrena"));
        plan.setLaboratorOtevrena(je("laborator", "otevrena"));
        plan.setKrytDole(je("kryt", "dole"));
        plan.setSvorkaVolna(je("svorka", "volna"));
        plan.setVyhra(false);
        plan.setProhra(false);
        plan.setAktualniProstor(plan.getProstor(hodnoty.get("misto")));
    }

    private static String spoj(List<Vec> veci) {
        return veci.stream().map(Vec::getNazev).collect(Collectors.joining(","));
    }

    private static List<String> rozdelVeci(String seznam, HerniPlan plan) throws PoskozenaHraException {
        List<String> veci = List.of(seznam.split(",", -1));
        for (String vec : veci) {
            over(plan.getVec(vec) != null, "neznámá věc '" + vec + "'");
        }
        return veci;
    }

    private boolean je(String klic, String hodnota) {
        return hodnota.equals(hodnoty.get(klic));
    }

    private StavVeci stav(String klic) {
        return StavVeci.valueOf(hodnoty.get(klic).toUpperCase(Locale.ROOT));
    }

    // když platí "co", musí platit i "podminka"
    private static void vyzaduje(boolean co, boolean podminka, String duvod) throws PoskozenaHraException {
        over(!co || podminka, duvod);
    }

    private static void over(boolean podminka, String duvod) throws PoskozenaHraException {
        if (!podminka) {
            throw new PoskozenaHraException(duvod);
        }
    }
}
