package prvky;

import logika.HerniPlan;
import logika.Prostor;
import logika.Vec;

/**
 * Společný předek postav (NPC) stanice Kotva.
 * <p>
 * Postava stojí celou hru v jednom prostoru, nejde sebrat ani položit.
 * Hráč s ní může mluvit příkazem {@code mluv} a dávat jí věci příkazem {@code dej}.
 * Potomci: {@link Eva} a {@link Marek}.
 */
public abstract class Postava extends RozsirujiciPrvek {

    private final String jmeno;

    /**
     * @param nazev   název bez diakritiky, jak ho hráč píše (např. {@code eva})
     * @param jmeno   jméno postavy pro výpis hlášek (např. {@code Eva})
     * @param prostor prostor, ve kterém postava stojí
     */
    protected Postava(String nazev, String jmeno, Prostor prostor) {
        super(nazev, prostor);
        this.jmeno = jmeno;
    }

    /**
     * @return jméno postavy s velkým písmenem, např. {@code Eva}
     */
    public String getJmeno() {
        return jmeno;
    }

    /**
     * @return hláška, když hráč s postavou mluví nebo jí něco dává mimo její prostor,
     *         např. {@code Eva tu není.}
     */
    public String getHlaskaNeniTu() {
        return jmeno + " tu není.";
    }

    /**
     * Reakce na příkaz {@code mluv <postava>}. Vrátí repliku podle aktuálního stavu hry
     * a smí stav hry změnit (např. Eva položí klíč na zem).
     *
     * @param plan herní plán s aktuálním stavem hry
     * @return replika postavy
     */
    public abstract String mluv(HerniPlan plan);

    /**
     * Reakce na příkaz {@code dej <vec> <postava>}. Volá se, až když je postava v místnosti
     * a hráč věc nese. Postava věc buď přijme (odebere ji z batohu), nebo odmítne
     * a věc zůstane hráči.
     *
     * @param vec  věc z batohu, kterou hráč dává
     * @param plan herní plán s aktuálním stavem hry
     * @return replika postavy
     */
    public abstract String prijmiVec(Vec vec, HerniPlan plan);
}
