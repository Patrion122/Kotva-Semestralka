package prikazy;

import io.PoskozenaHraException;
import io.UkladaniHry;
import logika.HerniPlan;

import java.io.IOException;
import java.nio.file.NoSuchFileException;

/**
 * Příkaz {@code nacti}: načte hru ze {@code save.txt}.
 * <p>
 * Když soubor chybí nebo je poškozený, rozehraná hra se nezmění.
 */
public class PrikazNacti implements IPrikaz {

    private final HerniPlan plan;
    private final UkladaniHry ukladani;

    /**
     * @param plan     herní plán, do kterého se uložená hra nahraje
     * @param ukladani objekt, který zná cestu k souboru a umí ho načíst
     */
    public PrikazNacti(HerniPlan plan, UkladaniHry ukladani) {
        this.plan = plan;
        this.ukladani = ukladani;
    }

    /**
     * @param parametry žádné
     * @return {@code Hra načtena.} s výpisem místa, nebo chybová hláška z GDD
     */
    @Override
    public String provedPrikaz(String... parametry) {
        try {
            ukladani.nacti(plan);
            return "Hra načtena.\n" + plan.getAktualniProstor().dlouhyPopis();
        } catch (NoSuchFileException e) {
            return "Žádná uložená hra.";
        } catch (IOException | PoskozenaHraException e) {
            // soubor nejde přečíst, nebo porušuje pravidla z GDD
            return "Uložená hra je poškozená.";
        }
    }

    @Override
    public String getNazev() {
        return "nacti";
    }

    @Override
    public int getMaxParametru() {
        return 0;
    }
}
