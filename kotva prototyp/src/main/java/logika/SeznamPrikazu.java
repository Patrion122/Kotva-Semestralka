package logika;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Uchovává registrované příkazy hry v pevném pořadí.
 */
public class SeznamPrikazu {
    private final Map<String, IPrikaz> prikazy = new LinkedHashMap<>();

    public void vlozPrikaz(IPrikaz prikaz) {
        prikazy.put(prikaz.getNazev(), prikaz);
    }

    public IPrikaz vratPrikaz(String nazev) {
        return prikazy.get(nazev);
    }

    public String vratNazvy() {
        return String.join(", ", prikazy.keySet());
    }
}
