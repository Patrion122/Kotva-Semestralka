package prvky;

import logika.HerniPlan;
import logika.Prostor;
import logika.StavVeci;
import logika.Vec;

/**
 * Technik Marek v dílně (postava).
 * <p>
 * Celou hru stojí za vnitřními dveřmi dílny. Chce vidět záznam z čidla. Když ho dostane,
 * nastaví se stav záznamu na {@link StavVeci#MAREK} a konzole v komoře smí pustit svorku.
 * Jinou věc nepřijme.
 */
public class Marek extends Postava {

    private static final String UVOD = "Zpoza dveří: „Jestli jsi záchrana, laboratoř neotvírej. "
            + "Čidlo řve od tří. Já odsud nevylezu, dokud neuvidím záznam z čidla. Pode dveře. Nikam nejdu.“";
    private static final String NESES_ZAZNAM = "„Slyším, že něco neseš. Dej mi ten záznam pode dveře.“";
    private static final String MA_ZAZNAM = "„Záznam sedí. Čidlo lže. Svorku ti pustím, ale kód musíš zadat ty. "
            + "V komoře, 0310. Dveře dílny nechám zavřené.“";
    private static final String SVORKA_VOLNA = "„Svorka je volná. Běž na člun a odleť, já tam budu.“";
    private static final String PREVZETI = "„Stejná hodnota pořád dokola. Schránka držela. Čidlo je mrtvé. "
            + "Svorku ti pustím, ale kód zadáš ty. V komoře, 0310. "
            + "Do člunu vlezu servisní šachtou, dveře dílny nechám zavřené.“";
    private static final String ODMITNUTI = "„To si nevezmu. Chci záznam z čidla.“";
    private static final String POPIS = "Marek je za vnitřními dveřmi. Ven nechce.";

    /**
     * @param prostor prostor, ve kterém Marek je (dílna)
     */
    public Marek(Prostor prostor) {
        super("marek", "Marek", prostor);
    }

    /**
     * @param plan herní plán s aktuálním stavem hry
     * @return replika podle toho, jestli je svorka volná, kdo má záznam a jestli ho hráč nese
     */
    @Override
    public String mluv(HerniPlan plan) {
        if (plan.isSvorkaVolna()) {
            return SVORKA_VOLNA;
        }
        StavVeci zaznam = plan.getZaznamStav();
        if (zaznam == StavVeci.MAREK) {
            return MA_ZAZNAM;
        }
        if (zaznam == StavVeci.INVENTAR) {
            return NESES_ZAZNAM;
        }
        return UVOD;
    }

    /**
     * Přijme jen záznam: odebere ho z batohu a nastaví stav záznamu na {@link StavVeci#MAREK}.
     * Jiná věc zůstane hráči.
     *
     * @param vec  věc z batohu, kterou hráč dává
     * @param plan herní plán s aktuálním stavem hry
     * @return replika postavy
     */
    @Override
    public String prijmiVec(Vec vec, HerniPlan plan) {
        if (!vec.getNazev().equals("zaznam")) {
            return ODMITNUTI;
        }
        plan.getBatoh().odeber("zaznam");
        plan.setZaznamStav(StavVeci.MAREK);
        return PREVZETI;
    }

    /**
     * @param plan herní plán s aktuálním stavem hry
     * @return popis Marka
     */
    @Override
    public String prozkoumej(HerniPlan plan) {
        return POPIS;
    }
}
