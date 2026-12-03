package logika;

/**
 * Společné rozhraní pro všechny herní příkazy.
 */
public interface IPrikaz {
    /**
     * Provede příkaz se zadanými parametry a vrátí textovou odpověď pro hráče.
     */
    String provedPrikaz(String... parametry);

    /**
     * Vrátí název příkazu bez diakritiky.
     */
    String getNazev();
}
