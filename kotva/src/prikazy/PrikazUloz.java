package prikazy;

import io.UkladaniHry;
import logika.HerniPlan;

import java.io.IOException;

/**
 * Příkaz {@code uloz}: zapíše rozehranou hru do {@code save.txt} a starý soubor přepíše.
 */
public class PrikazUloz implements IPrikaz {

    private final HerniPlan plan;
    private final UkladaniHry ukladani;

    /**
     * @param plan     herní plán, jehož stav se uloží
     * @param ukladani objekt, který zná cestu k souboru a umí do něj zapsat
     */
    public PrikazUloz(HerniPlan plan, UkladaniHry ukladani) {
        this.plan = plan;
        this.ukladani = ukladani;
    }

    /**
     * @param parametry žádné
     * @return potvrzení uložení, nebo hláška o chybě zápisu
     */
    @Override
    public String provedPrikaz(String... parametry) {
        try {
            ukladani.uloz(plan);
            return "Hra uložena do save.txt.";
        } catch (IOException e) {
            return "Hru se nepodařilo uložit.";
        }
    }

    @Override
    public String getNazev() {
        return "uloz";
    }

    @Override
    public int getMaxParametru() {
        return 0;
    }
}
