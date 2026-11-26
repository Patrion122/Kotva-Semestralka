package logika;

public class Hra {
    private Prostor aktualni;
    private final SeznamPrikazu prikazy = new SeznamPrikazu();
    private boolean konec;

    public Hra() {
        aktualni = zalozMapu();
        prikazy.vlozPrikaz(new PrikazJdi(this));
        prikazy.vlozPrikaz(new PrikazProzkoumej(this));
        prikazy.vlozPrikaz(new PrikazNapoveda(prikazy));
        prikazy.vlozPrikaz(new PrikazKonec(this));
    }

    private Prostor zalozMapu() {
        Prostor clun = new Prostor("clun", "ČLUN",
                "Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.");
        Prostor dok = new Prostor("dok", "DOK 2",
                "Přistávací modul je prázdný. Člun posádky chybí. Na zemi leží servisní karta.");
        Prostor prstenec = new Prostor("prstenec", "PRSTENEC",
                "Kruhová chodba. Na zdi je nouzové schéma. Dveře laboratoře jsou zavřené.");
        Prostor kajuty = new Prostor("kajuty", "KAJUTY",
                "Otevřené skříňky a nedopitý hrnek. Na stole leží deník.");
        Prostor dilna = new Prostor("dilna", "DÍLNA",
                "Ponk a vnitřní dveře. Zpoza nich je slyšet Marek.");
        Prostor laborator = new Prostor("laborator", "LABORATOŘ",
                "Nouzové světlo a zavřená schránka. Sem se zatím nedá vejít.");

        clun.setVychod(dok);
        dok.setVychod(clun);
        dok.setVychod(prstenec);
        prstenec.setVychod(dok);
        prstenec.setVychod(kajuty);
        prstenec.setVychod(dilna);
        prstenec.setVychod(laborator);
        kajuty.setVychod(prstenec);
        dilna.setVychod(prstenec);
        laborator.setVychod(prstenec);
        return clun;
    }

    public String vratUvitani() {
        return aktualni.vypis();
    }

    public String zpracujPrikaz(String radek) {
        String[] slova = radek.trim().toLowerCase().split("\\s+");
        if (slova.length == 0 || slova[0].isEmpty()) {
            return "Napiš nějaký příkaz.";
        }
        IPrikaz prikaz = prikazy.vratPrikaz(slova[0]);
        if (prikaz == null) {
            return "Tomu nerozumím. Napiš napoveda.";
        }
        String[] parametry = new String[slova.length - 1];
        for (int i = 1; i < slova.length; i++) {
            parametry[i - 1] = slova[i];
        }
        return prikaz.provedPrikaz(parametry);
    }

    public Prostor getAktualni() {
        return aktualni;
    }

    public void setAktualni(Prostor prostor) {
        aktualni = prostor;
    }

    public boolean jeKonec() {
        return konec;
    }

    public void setKonec(boolean konec) {
        this.konec = konec;
    }
}
