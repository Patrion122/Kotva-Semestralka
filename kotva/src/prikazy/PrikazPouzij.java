package prikazy;

import logika.HerniPlan;
import logika.StavVeci;

/**
 * Příkaz {@code pouzij <vec> [cil]}: použije věc z batohu.
 * <p>
 * Kontroly jdou v pořadí podle GDD a platí první hláška:
 * věc není v batohu, cíl k věci nepatří, chybí cíl nebo tu není,
 * akce už proběhla, a teprve potom se akce provede.
 */
public class PrikazPouzij implements IPrikaz {

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazPouzij(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * @param parametry název věci a nepovinně cíl
     * @return výsledek použití, nebo chybová hláška
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám použít?";
        }
        String vec = parametry[0];
        String cil = parametry.length > 1 ? parametry[1] : null;

        if (!plan.getBatoh().obsahuje(vec)) {
            return "To u sebe nemáš.";
        }

        switch (vec) {
            case "klic":
                return pouzijKlic(cil);
            case "pojistka":
                return pouzijPojistku(cil);
            case "karta":
                return pouzijKartu(cil);
            case "naradi":
                return pouzijNaradi(cil);
            case "zaznam":
                return "Záznam se nepoužívá takhle. Dej ho Markovi. Když s ním odletíš ty, necháš ho tam.";
            default:
                // rukavice a hadr
                return "To se na to nehodí.";
        }
    }

    private String pouzijKlic(String cil) {
        if (cil != null && !cil.equals("zasuvka")) {
            return "Klíč se na to nehodí.";
        }
        if (cil == null) {
            return "Na co chceš klíč použít?";
        }
        if (!jsemV("kajuty")) {
            return "Tady žádná zásuvka není.";
        }
        if (plan.isZasuvkaOtevrena()) {
            return "Zásuvka už je otevřená.";
        }
        plan.getBatoh().odeber("klic");
        plan.setKlicStav(StavVeci.SPOTREBOVAN);
        plan.setZasuvkaOtevrena(true);
        return "Klíč se v zámku otočí a zůstane v něm. Zásuvka je otevřená.";
    }

    private String pouzijPojistku(String cil) {
        if (cil != null && !cil.equals("panel")) {
            return "Pojistka se na to nehodí.";
        }
        if (cil == null) {
            return "Na co chceš pojistku použít?";
        }
        if (!jsemV("velin")) {
            return "Tady žádný panel není.";
        }
        if (plan.isProud()) {
            return "Proud už jde.";
        }
        plan.getBatoh().odeber("pojistka");
        plan.setPojistkaStav(StavVeci.SPOTREBOVAN);
        plan.setProud(true);
        return "Pojistku zasuneš. Rozvod naskočí. Dveře laboratoře a komory dostanou proud.";
    }

    private String pouzijKartu(String cil) {
        // "pouzij karta" a "pouzij karta dvere" jsou totez
        if (cil != null && !cil.equals("dvere")) {
            return "Karta se na to nehodí.";
        }
        if (!jsemV("prstenec")) {
            return "Tady nejsou dveře, ke kterým by se karta hodila.";
        }
        if (!plan.isProud()) {
            return "Zámek laboratoře je bez proudu.";
        }
        if (plan.isLaboratorOtevrena()) {
            return "Dveře laboratoře už jsou otevřené.";
        }
        plan.setLaboratorOtevrena(true);
        return "Zámek laboratoře cvakne. Dveře zůstávají otevřené.";
    }

    private String pouzijNaradi(String cil) {
        if (cil != null && !cil.equals("cidlo")) {
            return "Nářadí se na to nehodí.";
        }
        if (cil == null) {
            return "Na co chceš nářadí použít?";
        }
        if (!jsemV("laborator")) {
            return "Tady žádné čidlo není.";
        }
        if (plan.isKrytDole()) {
            return "Kryt už je dole a záznam jsi vytáhl.";
        }
        plan.setKrytDole(true);
        plan.getAktualniProstor().polozVec(plan.getVec("zaznam"));
        return "Odšroubuješ kryt. Uvnitř není trhlina ani pěna, jen záznamová karta čidla. Vypadla na zem.";
    }

    private boolean jsemV(String nazevProstoru) {
        return plan.getAktualniProstor().getNazev().equals(nazevProstoru);
    }

    @Override
    public String getNazev() {
        return "pouzij";
    }

    @Override
    public int getMaxParametru() {
        return 2;
    }
}
