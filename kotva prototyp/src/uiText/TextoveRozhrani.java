package uiText;

import java.util.Scanner;
import logika.Hra;

public class TextoveRozhrani {
    private final Hra hra;

    public TextoveRozhrani(Hra hra) {
        this.hra = hra;
    }

    public void hraj() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(hra.vratUvitani());
        while (!hra.jeKonec()) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            System.out.println(hra.zpracujPrikaz(scanner.nextLine()));
        }
    }
}
