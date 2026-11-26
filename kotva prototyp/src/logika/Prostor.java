package logika;

import java.util.ArrayList;
import java.util.List;

public class Prostor {
    private final String nazev;
    private final String nadpis;
    private final String popis;
    private final List<Prostor> vychody = new ArrayList<>();

    public Prostor(String nazev, String nadpis, String popis) {
        this.nazev = nazev;
        this.nadpis = nadpis;
        this.popis = popis;
    }

    public String getNazev() {
        return nazev;
    }

    public void setVychod(Prostor vedlejsi) {
        vychody.add(vedlejsi);
    }

    public Prostor vratSouseda(String nazevSouseda) {
        for (Prostor soused : vychody) {
            if (soused.nazev.equals(nazevSouseda)) {
                return soused;
            }
        }
        return null;
    }

    public String vypis() {
        StringBuilder sb = new StringBuilder();
        sb.append(nadpis).append("\n");
        sb.append(popis).append("\n");
        sb.append("Východy: ");
        for (int i = 0; i < vychody.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(vychody.get(i).nazev);
        }
        return sb.toString();
    }
}
