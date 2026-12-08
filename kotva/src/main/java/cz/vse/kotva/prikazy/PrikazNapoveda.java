package cz.vse.kotva.prikazy;

import cz.vse.kotva.logika.Batoh;
import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.StavVeci;

/**
 * Příkaz {@code napoveda}: vypíše první z 15 vět podle GDD, která ještě platí.
 * Stav hry nemění.
 */
public class PrikazNapoveda implements IPrikaz {

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazNapoveda(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * @param parametry žádné
     * @return jedna věta nápovědy
     */
    @Override
    public String provedPrikaz(String... parametry) {
        Batoh batoh = plan.getBatoh();
        StavVeci klic = plan.getKlicStav();
        StavVeci pojistka = plan.getPojistkaStav();
        StavVeci zaznam = plan.getZaznamStav();

        if (klic == StavVeci.NENI) {
            return "V ošetřovně je Eva. Promluv s ní.";
        }
        if (klic == StavVeci.ZEME) {
            return "Klíč leží na zemi. Seber ho a použij ho na zásuvku v kajutách.";
        }
        if (klic == StavVeci.INVENTAR && !plan.isZasuvkaOtevrena()) {
            return "Klíč použij na zásuvku v kajutách.";
        }
        if (plan.isZasuvkaOtevrena() && !plan.isDenikPrecten()) {
            return "Přečti deník v kajutách.";
        }
        if (plan.isDenikPrecten() && !plan.isTruhlaOtevrena()) {
            return "Truhla ve skladu se teď dá otevřít.";
        }
        if (plan.isTruhlaOtevrena() && !plan.isKrytDole() && !batoh.obsahuje("naradi")) {
            return "Nářadí musíš mít u sebe. Z truhly vypadlo na zem skladu.";
        }
        if (pojistka == StavVeci.NENI) {
            return "Ve strojovně prozkoumej rozvaděč.";
        }
        if (pojistka == StavVeci.ZEME) {
            return "Pojistku musíš sebrat a použít ji na panel ve velínu.";
        }
        if (pojistka == StavVeci.INVENTAR) {
            return "Pojistku použij na panel ve velínu.";
        }
        if (plan.isProud() && !plan.isLaboratorOtevrena() && !batoh.obsahuje("karta")) {
            return "Kartu od laboratoře musíš mít u sebe. Na začátku leží v doku.";
        }
        if (plan.isProud() && !plan.isLaboratorOtevrena()) {
            return "Kartu použij v prstenci.";
        }
        if (plan.isLaboratorOtevrena() && !plan.isKrytDole() && batoh.obsahuje("naradi")) {
            return "Nářadím sundej v laboratoři kryt čidla.";
        }
        if (zaznam == StavVeci.ZEME || zaznam == StavVeci.INVENTAR) {
            return "Záznam z čidla dej Markovi v dílně. Když s ním odletíš ty, necháš ho tam.";
        }
        if (zaznam == StavVeci.MAREK && !plan.isSvorkaVolna()) {
            return "V komoře zadej 0310.";
        }
        return "Vrať se na člun a zadej odlet. Schránku v laboratoři neotvírej.";
    }

    @Override
    public String getNazev() {
        return "napoveda";
    }

    @Override
    public int getMaxParametru() {
        return 0;
    }
}
