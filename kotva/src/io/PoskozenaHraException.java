package io;

/**
 * Výjimka pro uloženou hru, která porušuje formát nebo pravidla z GDD.
 */
public class PoskozenaHraException extends Exception {

    /**
     * @param duvod co přesně je v souboru špatně (pro ladění a testy)
     */
    public PoskozenaHraException(String duvod) {
        super(duvod);
    }
}
