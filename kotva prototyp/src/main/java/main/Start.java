package main;

import logika.Hra;
import uiText.TextoveRozhrani;

/**
 * Vstupní třída pro spuštění textové adventury Kotva.
 */
public class Start {
    public static void main(String[] args) {
        Hra hra = new Hra();
        TextoveRozhrani ui = new TextoveRozhrani(hra);
        ui.hraj();
    }
}
