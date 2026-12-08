package prikazy;

import logika.HerniPlan;
import logika.Hra;
import logika.Prostor;
import prvky.Kontejner;

import java.util.Optional;

/**
 * Příkaz {@code otevri <co>}.
 * <p>
 * Kontejnery ({@code truhla}, {@code schranka}) otevírá přes jejich metodu
 * {@link Kontejner#otevri(HerniPlan)}. U zásuvky a dveří jen vysvětlí, čím se otvírají.
 * Když otevření kontejneru vede k prohře (schránka), ukončí hru.
 */
public class PrikazOtevri implements IPrikaz {

    private final HerniPlan plan;
    private final Hra hra;

    /**
     * @param plan herní plán
     * @param hra  hra, kterou příkaz ukončí při prohře
     */
    public PrikazOtevri(HerniPlan plan, Hra hra) {
        this.plan = plan;
        this.hra = hra;
    }

    /**
     * @param parametry jedno slovo, co se má otevřít
     * @return text podle GDD
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám otevřít?";
        }
        String nazev = parametry[0];
        Prostor prostor = plan.getAktualniProstor();

        Optional<Kontejner> kontejner = najdiKontejner(nazev);
        if (kontejner.isPresent()) {
            if (kontejner.get().getProstor() != prostor) {
                return kontejner.get().getHlaskaMimoProstor();
            }
            String vysledek = kontejner.get().otevri(plan);
            if (plan.isProhra()) {
                hra.setKonec(true);
            }
            return vysledek;
        }
        if (nazev.equals("zasuvka")) {
            return "Zásuvka se otvírá klíčem.";
        }
        if (nazev.equals("dvere")) {
            return otevriDvere(prostor);
        }
        return "To otevřít nejde.";
    }

    /**
     * Najde kontejner podle názvu kdekoli na stanici.
     *
     * @param nazev název kontejneru
     * @return kontejner, nebo prázdný Optional, pokud takový kontejner neexistuje
     */
    private Optional<Kontejner> najdiKontejner(String nazev) {
        return plan.getProstory().stream()
                .map(p -> p.getPrvek(nazev))
                .flatMap(Optional::stream)
                .filter(Kontejner.class::isInstance)
                .map(Kontejner.class::cast)
                .findFirst();
    }

    private String otevriDvere(Prostor prostor) {
        switch (prostor.getNazev()) {
            case "prstenec":
                if (plan.isLaboratorOtevrena()) {
                    return "Dveře laboratoře už jsou otevřené.";
                }
                return plan.isProud()
                        ? "Dveře laboratoře se otvírají kartou."
                        : "Dveře laboratoře jsou bez proudu.";
            case "dilna":
                return "Marek je drží zevnitř. Tudy neprojdeš.";
            case "velin":
                return plan.isProud()
                        ? "Dveře komory už jsou otevřené."
                        : "Dveře komory jsou bez proudu.";
            default:
                return "Tady žádné takové dveře nejsou.";
        }
    }

    @Override
    public String getNazev() {
        return "otevri";
    }

    @Override
    public int getMaxParametru() {
        return 1;
    }
}
