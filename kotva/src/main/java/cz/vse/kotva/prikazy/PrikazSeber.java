package cz.vse.kotva.prikazy;

import cz.vse.kotva.logika.Batoh;
import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Prostor;
import cz.vse.kotva.logika.Vec;

import java.util.Optional;

/**
 * Příkaz {@code seber <vec>}: přesune přenosnou věc ze země do batohu.
 * Kontroly jdou v pořadí podle GDD, platí první.
 */
public class PrikazSeber implements IPrikaz {

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazSeber(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * @param parametry název věci
     * @return hláška o sebrání a dva řádky batohu, nebo chybová hláška
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám sebrat?";
        }
        String nazev = parametry[0];
        Batoh batoh = plan.getBatoh();
        Prostor prostor = plan.getAktualniProstor();

        if (batoh.obsahuje(nazev)) {
            return "To už máš u sebe.";
        }
        Optional<Vec> naZemi = prostor.najdiVecNaZemi(nazev);
        if (naZemi.isPresent()) {
            if (batoh.jePlny()) {
                return "Víc toho neuneseš. Maximum jsou " + Batoh.KAPACITA + " věci.";
            }
            Vec vec = naZemi.get();
            prostor.odeberVec(nazev);
            batoh.pridej(vec);
            return "Sebral jsi " + vec.getTvar() + ".\n" + batoh.vypis();
        }
        if (prostor.obsahujeNeprenosne(nazev)) {
            return "To neuneseš.";
        }
        return "To tady není.";
    }

    @Override
    public String getNazev() {
        return "seber";
    }

    @Override
    public int getMaxParametru() {
        return 1;
    }
}
