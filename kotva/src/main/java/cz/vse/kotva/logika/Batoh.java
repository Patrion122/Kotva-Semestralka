package cz.vse.kotva.logika;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Batoh hráče. Unese nejvýš {@value #KAPACITA} věci a drží je v pořadí sebrání.
 */
public class Batoh {

    /** Maximální počet věcí v batohu. */
    public static final int KAPACITA = 3;

    private final List<Vec> veci = new ArrayList<>();

    /**
     * Přidá věc na konec batohu.
     *
     * @param vec přidávaná věc
     * @return {@code true}, pokud se věc vešla; {@code false}, pokud je batoh plný
     */
    public boolean pridej(Vec vec) {
        if (jePlny()) {
            return false;
        }
        veci.add(vec);
        return true;
    }

    /**
     * Odebere věc z batohu.
     *
     * @param nazev název věci
     * @return odebraná věc, nebo prázdný Optional, pokud ji hráč nenese
     */
    public Optional<Vec> odeber(String nazev) {
        Optional<Vec> vec = najdi(nazev);
        vec.ifPresent(veci::remove);
        return vec;
    }

    /**
     * Najde věc v batohu podle názvu.
     *
     * @param nazev název věci
     * @return nalezená věc, nebo prázdný Optional
     */
    public Optional<Vec> najdi(String nazev) {
        return veci.stream()
                .filter(vec -> vec.getNazev().equals(nazev))
                .findFirst();
    }

    /**
     * @param nazev název věci
     * @return {@code true}, pokud hráč věc nese
     */
    public boolean obsahuje(String nazev) {
        return najdi(nazev).isPresent();
    }

    /**
     * @return {@code true}, pokud je batoh plný
     */
    public boolean jePlny() {
        return veci.size() >= KAPACITA;
    }

    /**
     * @return počet věcí v batohu
     */
    public int getPocet() {
        return veci.size();
    }

    /**
     * @return neměnný seznam věcí v pořadí sebrání
     */
    public List<Vec> getVeci() {
        return Collections.unmodifiableList(veci);
    }

    /**
     * Vyprázdní batoh (např. před načtením uložené hry).
     */
    public void vyprazdni() {
        veci.clear();
    }

    /**
     * Vrátí dva řádky batohu podle GDD, např.:
     * <pre>
     * Neseš: karta, naradi.
     * Obsazeno: 2/3.
     * </pre>
     *
     * @return text obou řádků oddělených znakem nového řádku
     */
    public String vypis() {
        String prvniRadek = veci.isEmpty()
                ? "Nemáš u sebe nic."
                : veci.stream()
                        .map(Vec::getNazev)
                        .collect(Collectors.joining(", ", "Neseš: ", "."));
        return prvniRadek + "\nObsazeno: " + veci.size() + "/" + KAPACITA + ".";
    }
}
