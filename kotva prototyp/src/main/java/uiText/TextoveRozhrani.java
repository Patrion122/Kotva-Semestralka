package uiText;

import java.util.Scanner;
import logika.Hra;

/**
 * Jednoduché textové rozhraní v konzoli.
 */
public class TextoveRozhrani {
    private final Hra hra;

    public TextoveRozhrani(Hra hra) {
        this.hra = hra;
    }

    /**
     * Spustí hlavní herní smyčku a čte příkazy ze vstupu.
     */
    public void hraj() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println(hra.vratUvitani());
            while (!hra.jeKonec()) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String radek = scanner.nextLine();
                System.out.println(hra.zpracujPrikaz(radek));
            }
        }
    }
}
