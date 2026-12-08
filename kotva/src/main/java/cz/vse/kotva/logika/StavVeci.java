package cz.vse.kotva.logika;

/**
 * Stav věci, která během hry vzniká a případně zase zmizí
 * ({@code klic}, {@code pojistka}, {@code zaznam}).
 * <p>
 * {@link #SPOTREBOVAN} se používá u klíče a pojistky, {@link #MAREK} jen u záznamu.
 */
public enum StavVeci {
    /** Věc ještě nevznikla. */
    NENI,
    /** Věc leží na zemi v některé místnosti. */
    ZEME,
    /** Věc je v batohu hráče. */
    INVENTAR,
    /** Věc byla použita a zůstala v zámku / panelu (klíč, pojistka). */
    SPOTREBOVAN,
    /** Záznam byl předán Markovi. */
    MAREK
}
