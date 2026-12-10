package uiText;

import logika.Hra;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Textové rozhraní hry: čte příkazy ze standardního vstupu a vypisuje odpovědi.
 * Nespadne na chybný vstup ani na konec vstupu (EOF).
 */
public class TextoveRozhrani {

    /** Úvodní ASCII banner vypsaný při spuštění hry. */
    public static final String BANNER = """
            =======================================================
                     _  __   ___   _____  __     __   _
                    | |/ /  / _ \\ |_   _| \\ \\   / /  / \\
                    | ' /  | | | |  | |    \\ \\ / /  / _ \\
                    | . \\  | |_| |  | |     \\ V /  / ___ \\
                    |_|\\_\\  \\___/   |_|      \\_/  /_/   \\_\\

                            VESMÍRNÁ STANICE KOTVA
            =======================================================
            """;

    private final Hra hra;

    /**
     * @param hra hra, kterou rozhraní ovládá
     */
    public TextoveRozhrani(Hra hra) {
        this.hra = hra;
    }

    /**
     * Vypíše banner a úvod a pak čte příkazy, dokud hra neskončí nebo neskončí vstup.
     */
    public void hraj() {
        System.out.println(BANNER);
        System.out.println(hra.vratUvitani());
        try (BufferedReader vstup = new BufferedReader(new InputStreamReader(System.in))) {
            while (!hra.jeKonec()) {
                System.out.print("> ");
                System.out.flush();
                String radek = vstup.readLine();
                if (radek == null) {
                    System.out.println();
                    break;
                }
                // Některé konzole (např. PowerShell při přesměrování) posílají na začátek neviditelný znak BOM.
                System.out.println(hra.zpracujPrikaz(radek.replace("﻿", "")));
            }
        } catch (IOException e) {
            System.out.println("Vstup nejde přečíst. Hra končí.");
        }
    }
}
