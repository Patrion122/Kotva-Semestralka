package prvky;

import logika.HerniPlan;
import logika.Prostor;
import logika.StavVeci;
import logika.Vec;

/**
 * Zdravotnice Eva v ošetřovně (postava).
 * <p>
 * Má u sebe klíč od zásuvky v kajutách. První rozhovor klíč položí na zem ošetřovny,
 * další rozhovory jen připomenou, co dál. Žádnou věc nepřijme a nikam nechodí.
 */
public class Eva extends Postava {

    private static final String PRVNI_ROZHOVOR = "„Jsem Eva, ošetřovna. Klíč od zásuvky v kajutách mám u sebe. "
            + "Kapitán řekl, ať deník nikomu nedávám, ale vy jste záchrana. Nechám ho na zemi.“";
    private static final String KLIC_UZ_MAS = "„Klíč už máš. Deník je v kajutách, v zásuvce.“";
    private static final String ZASUVKA_OTEVRENA = "„Zásuvka je otevřená. "
            + "Já odsud nejdu, dokud neuvidím, že poplach byl falešný.“";
    private static final String ODMITNUTI = "„To si nech. Já nic nepotřebuju.“";
    private static final String POPIS = "Eva z ošetřovny. Stojí u zdi a čeká, až na ni někdo promluví.";

    /**
     * @param prostor prostor, ve kterém Eva stojí (ošetřovna)
     */
    public Eva(Prostor prostor) {
        super("eva", "Eva", prostor);
    }

    /**
     * Při prvním rozhovoru položí klíč z katalogu na zem ošetřovny. Stav klíče
     * {@code ZEME} se pak v {@link HerniPlan} pozná sám.
     *
     * @param plan herní plán s aktuálním stavem hry
     * @return replika podle stavu klíče a zásuvky
     */
    @Override
    public String mluv(HerniPlan plan) {
        if (plan.isZasuvkaOtevrena()) {
            return ZASUVKA_OTEVRENA;
        }
        if (plan.getKlicStav() == StavVeci.NENI) {
            getProstor().polozVec(plan.getVec("klic"));
            return PRVNI_ROZHOVOR;
        }
        return KLIC_UZ_MAS;
    }

    /**
     * Eva nic nepřijme, věc zůstane hráči v batohu.
     *
     * @param vec  věc, kterou hráč nabízí
     * @param plan herní plán s aktuálním stavem hry
     * @return odmítnutí
     */
    @Override
    public String prijmiVec(Vec vec, HerniPlan plan) {
        return ODMITNUTI;
    }

    /**
     * @param plan herní plán s aktuálním stavem hry
     * @return popis Evy
     */
    @Override
    public String prozkoumej(HerniPlan plan) {
        return POPIS;
    }
}
