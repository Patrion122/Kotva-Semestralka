package cz.vse.kotva.prikazy;

import cz.vse.kotva.logika.HerniPlan;

import java.util.Map;

/**
 * Příkaz {@code precist <vec>}: přečte text na pevné věci v aktuální místnosti.
 * <p>
 * Stav hry nemění, kromě deníku: úspěšné přečtení deníku odemkne truhlu ve skladu.
 */
public class PrikazPrecist implements IPrikaz {

    private static final String NEJDE_CIST = "To se tady číst nedá.";

    private static final String DENIK_ZAMCENY = "Deník je v zamčené zásuvce.";

    private static final String TEXT_DENIKU = "03:02 Čidlo v laboratoři hlásí únik. Jen to jedno. "
            + "03:04 Kapitán: laboratoř neotvírat, jedeme záchranným modulem. "
            + "03:06 Marek nejde. Zavřel se v dílně a nikomu neotevře, dokud neuvidí důkaz. "
            + "03:08 Kód truhly ve skladu: 4402.";

    /** Texty věcí, jejichž přečtení stav hry nemění. */
    private static final Map<String, String> TEXTY = Map.of(
            "sos", "„Únik. Dok 2. Neotevírej laboratoř.“ Pod tím je čas 03:10 a pak už nic. Signál spadl.",
            "stitek", "Laboratoř. Vzorek 4. Neotevírat schránku. Zbytek je utržený.",
            "schema", "Dok, prstenec, kajuty, ošetřovna, dílna, velín, strojovna, sklad, skleník, komora, laboratoř. "
                    + "Laboratoř je na schématu označená jako karanténa.",
            "displej", "Čidlo 2: ÚNIK. Pořád stejná hodnota, žádný nárůst. "
                    + "Pod displejem je tužkou: schránka drží, čidlo lže.");

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazPrecist(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * @param parametry název věci ke čtení
     * @return přečtený text, nebo chybová hláška
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám přečíst?";
        }
        String nazev = parametry[0];
        if (plan.getAktualniProstor().getPevnaVec(nazev).isEmpty()) {
            return NEJDE_CIST;
        }
        if (nazev.equals("denik")) {
            return prectiDenik();
        }
        return TEXTY.getOrDefault(nazev, NEJDE_CIST);
    }

    private String prectiDenik() {
        if (!plan.isZasuvkaOtevrena()) {
            return DENIK_ZAMCENY;
        }
        plan.setDenikPrecten(true);
        return TEXT_DENIKU;
    }

    @Override
    public String getNazev() {
        return "precist";
    }

    @Override
    public int getMaxParametru() {
        return 1;
    }
}
