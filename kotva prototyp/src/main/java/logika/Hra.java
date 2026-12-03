package logika;

/**
 * Hlavní třída řídící stav hry, mapu stanice a zpracování příkazů.
 */
public class Hra {
    private Prostor aktualni;
    private final SeznamPrikazu prikazy = new SeznamPrikazu();
    private final Batoh batoh = new Batoh();
    private Postava marek;
    private boolean konec;
    private boolean laboratorOtevrena;
    private boolean prohra;
    private boolean vyhra;

    public Hra() {
        aktualni = zalozMapu();
        prikazy.vlozPrikaz(new PrikazJdi(this));
        prikazy.vlozPrikaz(new PrikazPomoc());
        prikazy.vlozPrikaz(new PrikazKonec(this));
        prikazy.vlozPrikaz(new PrikazSeber(this));
        prikazy.vlozPrikaz(new PrikazPoloz(this));
        prikazy.vlozPrikaz(new PrikazProzkoumej(this));
        prikazy.vlozPrikaz(new PrikazOtevri(this));
        prikazy.vlozPrikaz(new PrikazOdlet(this));
        prikazy.vlozPrikaz(new PrikazMluv(this));
    }

    private Prostor zalozMapu() {
        Prostor clun = new Prostor("clun", "ČLUN",
                "Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.");
        Prostor dok = new Prostor("dok", "DOK 2",
                "Přistávací modul je prázdný. Člun posádky chybí. U stěny je roztržený štítek.");
        Prostor prstenec = new Prostor("prstenec", "PRSTENEC",
                "Kruhová chodba. Na zdi je nouzové schéma. Dveře laboratoře jsou zavřené.");
        Prostor kajuty = new Prostor("kajuty", "KAJUTY",
                "Dvě kóje, otevřené skříňky a nedopitý hrnek. V jedné kóji je zamčená zásuvka.");
        Prostor dilna = new Prostor("dilna", "DÍLNA",
                "Ponk a vnitřní dveře. Zpoza nich je slyšet Marek.");
        Prostor laborator = new Prostor("laborator", "LABORATOŘ",
                "Nouzové světlo, čidlo s červenou kontrolkou a displej. U zdi je zavřená schránka s nápisem NEOTEVÍRAT.");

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

        dok.vlozVec(new Vec("karta", true,
                "Bílá servisní karta. Na rubu je tužkou laboratoř."));
        kajuty.vlozVec(new Vec("denik", false,
                "Deník je v zamčené zásuvce."));
        laborator.vlozVec(new Vec("schranka", false,
                "Kovová schránka, těsnění celé. Nápis: NEOTEVÍRAT. Vzorek je stabilní, dokud je schránka zavřená."));

        marek = new Postava("marek", dilna,
                "Marek je za vnitřními dveřmi. Ven nechce.",
                "Zpoza dveří: „Jestli jsi záchrana, laboratoř neotvírej. Čidlo řve od tří. "
                        + "Já odsud nevylezu, dokud neuvidím záznam z čidla. Pode dveře. Nikam nejdu.“");

        return clun;
    }

    public String vratUvitani() {
        return "Stanice Kotva. 03:10, automatické SOS: „Únik. Dok 2. Neotevírej laboratoř.“\n"
                + "Než jsi doletěl, signál spadl. Jsi přisátý k doku 2. Napiš pomoc.\n\n"
                + aktualni.vypis();
    }

    public String zpracujPrikaz(String radek) {
        if (radek == null || radek.trim().isEmpty()) {
            return "Napiš nějaký příkaz.";
        }
        String[] slova = radek.trim().toLowerCase().split("\\s+");
        IPrikaz prikaz = prikazy.vratPrikaz(slova[0]);
        if (prikaz == null) {
            return "Tomu nerozumím. Napiš pomoc.";
        }
        String[] parametry = new String[slova.length - 1];
        System.arraycopy(slova, 1, parametry, 0, parametry.length);
        return prikaz.provedPrikaz(parametry);
    }

    public Prostor getAktualni() {
        return aktualni;
    }

    public void setAktualni(Prostor prostor) {
        this.aktualni = prostor;
    }

    public SeznamPrikazu getSeznamPrikazu() {
        return prikazy;
    }

    public Batoh getBatoh() {
        return batoh;
    }

    public Postava getMarek() {
        return marek;
    }

    public boolean jeKonec() {
        return konec;
    }

    public void setKonec(boolean konec) {
        this.konec = konec;
    }

    public boolean jeLaboratorOtevrena() {
        return laboratorOtevrena;
    }

    public void setLaboratorOtevrena(boolean laboratorOtevrena) {
        this.laboratorOtevrena = laboratorOtevrena;
    }

    public boolean jeProhra() {
        return prohra;
    }

    public void setProhra(boolean prohra) {
        this.prohra = prohra;
    }

    public boolean jeVyhra() {
        return vyhra;
    }

    public void setVyhra(boolean vyhra) {
        this.vyhra = vyhra;
    }
}
