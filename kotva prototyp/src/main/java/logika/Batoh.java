package logika;

import java.util.ArrayList;
import java.util.List;

/**
 * Batoh hráče. Unese nejvýš 3 věci.
 */
public class Batoh {
    public static final int KAPACITA = 3;

    private final List<Vec> veci = new ArrayList<>();

    /**
     * Vloží věc do batohu. Když je plný, vrátí false.
     */
    public boolean vloz(Vec vec) {
        if (jePlny()) {
            return false;
        }
        veci.add(vec);
        return true;
    }

    /**
     * Vyndá věc podle názvu. Když ji batoh nemá, vrátí null.
     */
    public Vec odeber(String nazev) {
        for (Vec vec : veci) {
            if (vec.getNazev().equals(nazev)) {
                veci.remove(vec);
                return vec;
            }
        }
        return null;
    }

    /**
     * Najde věc v batohu podle názvu. Když ji batoh nemá, vrátí null.
     */
    public Vec najdi(String nazev) {
        for (Vec vec : veci) {
            if (vec.getNazev().equals(nazev)) {
                return vec;
            }
        }
        return null;
    }

    public boolean obsahuje(String nazev) {
        return najdi(nazev) != null;
    }

    public boolean jePlny() {
        return veci.size() >= KAPACITA;
    }

    /**
     * Vrátí dva řádky: co hráč nese a kolik místa je obsazeno.
     */
    public String vypis() {
        String prvniRadek;
        if (veci.isEmpty()) {
            prvniRadek = "Nemáš u sebe nic.";
        } else {
            List<String> nazvy = new ArrayList<>();
            for (Vec vec : veci) {
                nazvy.add(vec.getNazev());
            }
            prvniRadek = "Neseš: " + String.join(", ", nazvy) + ".";
        }
        return prvniRadek + "\n" + "Obsazeno: " + veci.size() + "/" + KAPACITA + ".";
    }
}
