package cz.vse.kotva.main;

import cz.vse.kotva.logika.Hra;
import cz.vse.kotva.uiText.TextoveRozhrani;

/**
 * Spouštěcí třída hry Kotva.
 */
public final class Start {

    private Start() {
    }

    /**
     * Spustí novou hru v textovém rozhraní.
     *
     * @param args argumenty příkazové řádky (nepoužívají se)
     */
    public static void main(String[] args) {
        new TextoveRozhrani(new Hra()).hraj();
    }
}
