package prikazy;

import logika.HerniPlan;
import logika.Hra;
import logika.StavVeci;

/**
 * Příkaz {@code odlet}: pokus odletět ze člunu.
 * <p>
 * Podle toho, kde je záznam z čidla a jestli je svorka volná, skončí hra výhrou,
 * prohrou (sobecký odlet se záznamem), nebo hra pokračuje.
 */
public class PrikazOdlet implements IPrikaz {

    /** Text výhry (krok 44 vítězného scénáře). */
    public static final String TEXT_VYHRY = "Svorka je volná. Než se odlepíš, v přechodové komoře cvakne poklop "
            + "a Marek si sedne na sedačku. Nic neříká. Vyhrál jsi.";

    /** Text prohry po sobeckém odletu se záznamem. */
    public static final String TEXT_PROHRY = "Přiložíš záznam ke svorce a ta povolí. Odlepíš se od Kotvy. "
            + "Marek zůstane v dílně. Prohra.";

    private final HerniPlan plan;
    private final Hra hra;

    /**
     * @param plan herní plán
     * @param hra  hra, kterou příkaz ukončí při výhře nebo prohře
     */
    public PrikazOdlet(HerniPlan plan, Hra hra) {
        this.plan = plan;
        this.hra = hra;
    }

    /**
     * @param parametry žádné
     * @return text podle GDD
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (!plan.getAktualniProstor().getNazev().equals("clun")) {
            return "Odletět můžeš jen ze svého člunu.";
        }
        if (plan.getBatoh().obsahuje("zaznam")) {
            plan.setProhra(true);
            hra.setKonec(true);
            return TEXT_PROHRY;
        }
        if (plan.isSvorkaVolna()) {
            plan.setVyhra(true);
            hra.setKonec(true);
            return TEXT_VYHRY;
        }
        if (plan.getZaznamStav() != StavVeci.MAREK) {
            return "Karanténní svorka člun drží. Poplach z laboratoře pořád běží.";
        }
        return "Marek už záznam má, ale svorka pořád drží. Kód se zadává v komoře.";
    }

    @Override
    public String getNazev() {
        return "odlet";
    }

    @Override
    public int getMaxParametru() {
        return 0;
    }
}
