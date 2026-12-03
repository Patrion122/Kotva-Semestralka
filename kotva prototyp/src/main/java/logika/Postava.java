package logika;

/**
 * Postava na stanici Kotva umístěná v konkrétním prostoru.
 */
public class Postava {
    private final String jmeno;
    private final Prostor prostor;
    private final String popis;
    private final String hlaska;

    public Postava(String jmeno, Prostor prostor, String popis, String hlaska) {
        this.jmeno = jmeno;
        this.prostor = prostor;
        this.popis = popis;
        this.hlaska = hlaska;
    }

    public String getJmeno() {
        return jmeno;
    }

    public Prostor getProstor() {
        return prostor;
    }

    public String getPopis() {
        return popis;
    }

    public String getHlaska() {
        return hlaska;
    }
}
