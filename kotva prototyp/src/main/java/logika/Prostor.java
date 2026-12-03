package logika;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Představuje jednu místnost (prostor) na stanici Kotva.
 */
public class Prostor {
    private final String nazev;
    private final String nadpis;
    private final String popis;
    private final Map<String, Prostor> vychody = new LinkedHashMap<>();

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

    /**
     * Vrátí přehledný textový výpis místnosti a jejích východů.
     */
    public String vypis() {
        return nadpis + "\n"
                + popis + "\n"
                + "Východy: " + String.join(", ", vychody.keySet());
    }
}
