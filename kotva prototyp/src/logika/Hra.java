package logika;

public class Hra {
    private Prostor aktualni;

    public Hra() {
        aktualni = zalozMapu();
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
}
