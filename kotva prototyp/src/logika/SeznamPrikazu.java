package logika;

import java.util.HashMap;
import java.util.Map;

public class SeznamPrikazu {
    private final Map<String, IPrikaz> prikazy = new HashMap<>();

    public void vlozPrikaz(IPrikaz prikaz) {
        prikazy.put(prikaz.getNazev(), prikaz);
    }

    public IPrikaz vratPrikaz(String nazev) {
        return prikazy.get(nazev);
    }

    public String vratNazvy() {
        StringBuilder sb = new StringBuilder();
        for (String nazev : prikazy.keySet()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(nazev);
        }
        return sb.toString();
    }
}
