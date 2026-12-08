package cz.vse.kotva.logika;

import cz.vse.kotva.prikazy.IPrikaz;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Seznam platných příkazů hry, uložených podle názvu v pořadí registrace.
 */
public class SeznamPrikazu {

    private final Map<String, IPrikaz> prikazy = new LinkedHashMap<>();

    /**
     * Zaregistruje příkaz pod jeho názvem.
     *
     * @param prikaz příkaz
     */
    public void vlozPrikaz(IPrikaz prikaz) {
        prikazy.put(prikaz.getNazev(), prikaz);
    }

    /**
     * @param nazev název příkazu
     * @return příkaz, nebo prázdný Optional, pokud takový příkaz není
     */
    public Optional<IPrikaz> vratPrikaz(String nazev) {
        return Optional.ofNullable(prikazy.get(nazev));
    }

    /**
     * @param nazev název příkazu
     * @return {@code true}, pokud je příkaz zaregistrovaný
     */
    public boolean jePlatnyPrikaz(String nazev) {
        return prikazy.containsKey(nazev);
    }

    /**
     * @return neměnná množina názvů příkazů v pořadí registrace
     */
    public Set<String> getNazvyPrikazu() {
        return Collections.unmodifiableSet(prikazy.keySet());
    }
}
