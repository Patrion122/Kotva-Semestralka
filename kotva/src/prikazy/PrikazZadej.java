package prikazy;

import logika.HerniPlan;
import logika.StavVeci;

/**
 * Příkaz {@code zadej <kod>}: zadá kód na svorkové konzoli v komoře.
 * <p>
 * Správný kód {@value #KOD_SVORKY} uvolní karanténní svorku, ale jen tehdy,
 * když Marek už dostal záznam z čidla.
 */
public class PrikazZadej implements IPrikaz {

    /** Kód svorky z GDD. */
    public static final String KOD_SVORKY = "0310";

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazZadej(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * @param parametry zadaný kód
     * @return reakce konzole, nebo chybová hláška
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Jaký kód mám zadat?";
        }
        if (!plan.getAktualniProstor().getNazev().equals("komora")) {
            return "Kód se zadává na konzoli v komoře.";
        }
        if (!parametry[0].equals(KOD_SVORKY)) {
            return "Konzole kód odmítne.";
        }
        if (plan.isSvorkaVolna()) {
            return "Svorka už je volná.";
        }
        if (plan.getZaznamStav() != StavVeci.MAREK) {
            return "Konzole kód zná, ale svorka zůstane zamčená. Nejdřív musí záznam vidět Marek.";
        }
        plan.setSvorkaVolna(true);
        return "Konzole pípne. Karanténní svorka povolí. Člun už nic nedrží.";
    }

    @Override
    public String getNazev() {
        return "zadej";
    }

    @Override
    public int getMaxParametru() {
        return 1;
    }
}
