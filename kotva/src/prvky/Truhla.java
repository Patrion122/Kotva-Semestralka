package prvky;

import logika.HerniPlan;
import logika.Prostor;

/**
 * Zelená truhla ve skladu (kontejner).
 * <p>
 * Na začátku je zavřená a nářadí v ní není vidět. Otevřít jde až poté, co hráč
 * přečetl deník (kód 4402 hráč nepíše). Po otevření vypadne na zem skladu nářadí.
 */
public class Truhla extends Kontejner {

    /**
     * @param prostor prostor, ve kterém truhla stojí (sklad)
     */
    public Truhla(Prostor prostor) {
        super("truhla", prostor, "Tady žádná truhla není.");
    }

    /**
     * Popis truhly podle toho, jestli je přečtený deník a jestli je truhla otevřená.
     *
     * @param plan herní plán s aktuálním stavem hry
     * @return text podle GDD
     */
    @Override
    public String prozkoumej(HerniPlan plan) {
        if (plan.isTruhlaOtevrena()) {
            return "Truhla je otevřená a prázdná.";
        }
        if (plan.isDenikPrecten()) {
            return "Zelená truhla. Kód z deníku je 4402. Otevře se příkazem otevri truhla.";
        }
        return "Zelená truhla. Na číselníku je kód, který neznáš.";
    }

    /**
     * Po přečtení deníku truhlu otevře a položí nářadí z katalogu na zem skladu.
     *
     * @param plan herní plán s aktuálním stavem hry
     * @return text podle GDD
     */
    @Override
    public String otevri(HerniPlan plan) {
        if (plan.isTruhlaOtevrena()) {
            return "Truhla už je otevřená.";
        }
        if (!plan.isDenikPrecten()) {
            return "Na číselníku je kód. Neznáš ho.";
        }
        plan.setTruhlaOtevrena(true);
        getProstor().polozVec(plan.getVec("naradi"));
        return "Číselník cvakne. V truhle je nářadí. Vypadlo na zem.";
    }
}
