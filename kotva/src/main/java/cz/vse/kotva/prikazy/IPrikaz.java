package cz.vse.kotva.prikazy;

/**
 * Společné rozhraní všech příkazů hry.
 * <p>
 * Třída {@code Hra} kontroluje jen přebytečné parametry podle {@link #getMaxParametru()}.
 * Chybějící parametr si každý příkaz ošetří sám vlastní hláškou z GDD
 * (např. {@code Co mám sebrat?}).
 */
public interface IPrikaz {

    /**
     * Provede příkaz.
     *
     * @param parametry slova zadaná za názvem příkazu (už malými písmeny), může být i žádné
     * @return text, který hra vypíše
     */
    String provedPrikaz(String... parametry);

    /**
     * @return název příkazu bez diakritiky, jak ho hráč píše
     */
    String getNazev();

    /**
     * @return nejvyšší povolený počet parametrů; víc slov znamená neznámý příkaz
     */
    int getMaxParametru();
}
