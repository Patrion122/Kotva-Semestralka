package logika;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Představuje jednu místnost (prostor) na stanici Kotva.
 */
public class Prostor {
    private final String nazev;
    private final String nadpis;
    private final String popis;
    private final Map<String, Prostor> vychody = new LinkedHashMap<>();
    private final List<Vec> veci = new ArrayList<>();

    public Prostor(String nazev, String nadpis, String popis) {
        this.nazev = nazev;
        this.nadpis = nadpis;
        this.popis = popis;
    }

    public String getNazev() {
        return nazev;
    }

    public String getNadpis() {
        return nadpis;
    }

    public String getPopis() {
        return popis;
    }

    public void setVychod(Prostor vedlejsi) {
        vychody.put(vedlejsi.getNazev(), vedlejsi);
    }

    public Prostor vratSouseda(String nazevSouseda) {
        return vychody.get(nazevSouseda);
    }

    public void vlozVec(Vec vec) {
        veci.add(vec);
    }

    /**
     * Odebere věc z místnosti podle názvu. Když tu není, vrátí null.
     */
    public Vec odeberVec(String nazev) {
        Vec vec = najdiVec(nazev);
        if (vec != null) {
            veci.remove(vec);
        }
        return vec;
    }

    /**
     * Najde věc v místnosti podle názvu. Když tu není, vrátí null.
     */
    public Vec najdiVec(String nazev) {
        for (Vec vec : veci) {
            if (vec.getNazev().equals(nazev)) {
                return vec;
            }
        }
        return null;
    }

    /**
     * Vrátí přehledný textový výpis místnosti, věcí na zemi a východů.
     */
    public String vypis() {
        String text = nadpis + "\n" + popis + "\n";

        List<String> naZemi = new ArrayList<>();
        for (Vec vec : veci) {
            if (vec.jePrenositelna()) {
                naZemi.add(vec.getNazev());
            }
        }
        if (!naZemi.isEmpty()) {
            text += "Na zemi leží: " + String.join(", ", naZemi) + ".\n";
        }

        return text + "Východy: " + String.join(", ", vychody.keySet());
    }
}
