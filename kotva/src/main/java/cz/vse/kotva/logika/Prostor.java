package cz.vse.kotva.logika;

import cz.vse.kotva.prvky.RozsirujiciPrvek;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Jeden prostor (místnost) stanice Kotva.
 * <p>
 * Drží východy v pevném pořadí, přenosné věci ležící na zemi (v pořadí, v jakém přibyly),
 * pevné věci a rozšiřující prvky. Popis místnosti se získává přes {@link Supplier},
 * aby se mohl měnit podle stavu hry.
 */
public class Prostor {

    private final String nazev;
    private final String nadpis;
    private final Supplier<String> popis;
    private final Map<String, Prostor> vychody = new LinkedHashMap<>();
    private final List<Vec> veciNaZemi = new ArrayList<>();
    private final Map<String, Vec> pevneVeci = new LinkedHashMap<>();
    private final Map<String, RozsirujiciPrvek> prvky = new LinkedHashMap<>();

    /**
     * Vytvoří prostor.
     *
     * @param nazev  název bez diakritiky, jak ho hráč píše za {@code jdi}
     * @param nadpis nadpis velkými písmeny, např. {@code DOK 2}
     * @param popis  dodavatel jednořádkového popisu podle aktuálního stavu
     */
    public Prostor(String nazev, String nadpis, Supplier<String> popis) {
        this.nazev = nazev;
        this.nadpis = nadpis;
        this.popis = popis;
    }

    /**
     * @return název prostoru bez diakritiky
     */
    public String getNazev() {
        return nazev;
    }

    /**
     * @return nadpis prostoru
     */
    public String getNadpis() {
        return nadpis;
    }

    /**
     * @return jednořádkový popis podle aktuálního stavu hry
     */
    public String getPopis() {
        return popis.get();
    }

    /**
     * Přidá východ. Pořadí přidání je pořadí ve výpisu {@code Východy:}.
     *
     * @param soused sousední prostor
     */
    public void pridejVychod(Prostor soused) {
        vychody.put(soused.getNazev(), soused);
    }

    /**
     * @param nazevSouseda název sousedního prostoru
     * @return sousední prostor, nebo prázdný Optional, pokud tudy cesta nevede
     */
    public Optional<Prostor> getVychod(String nazevSouseda) {
        return Optional.ofNullable(vychody.get(nazevSouseda));
    }

    /**
     * @return neměnná mapa východů v pořadí z GDD
     */
    public Map<String, Prostor> getVychody() {
        return Collections.unmodifiableMap(vychody);
    }

    /**
     * Položí přenosnou věc na konec řádku {@code Na zemi leží}.
     *
     * @param vec pokládaná věc
     */
    public void polozVec(Vec vec) {
        veciNaZemi.add(vec);
    }

    /**
     * Odebere přenosnou věc ze země.
     *
     * @param nazevVeci název věci
     * @return odebraná věc, nebo prázdný Optional, pokud tu neleží
     */
    public Optional<Vec> odeberVec(String nazevVeci) {
        Optional<Vec> vec = najdiVecNaZemi(nazevVeci);
        vec.ifPresent(veciNaZemi::remove);
        return vec;
    }

    /**
     * @param nazevVeci název věci
     * @return přenosná věc ležící na zemi, nebo prázdný Optional
     */
    public Optional<Vec> najdiVecNaZemi(String nazevVeci) {
        return veciNaZemi.stream()
                .filter(vec -> vec.getNazev().equals(nazevVeci))
                .findFirst();
    }

    /**
     * @return neměnný seznam přenosných věcí na zemi v pořadí, v jakém přibyly
     */
    public List<Vec> getVeciNaZemi() {
        return Collections.unmodifiableList(veciNaZemi);
    }

    /**
     * Odebere ze země všechny přenosné věci (např. před načtením uložené hry).
     */
    public void vyprazdniZem() {
        veciNaZemi.clear();
    }

    /**
     * Přidá pevnou věc, která patří k místnosti.
     *
     * @param vec pevná věc
     */
    public void pridejPevnouVec(Vec vec) {
        pevneVeci.put(vec.getNazev(), vec);
    }

    /**
     * @param nazevVeci název pevné věci
     * @return pevná věc v této místnosti, nebo prázdný Optional
     */
    public Optional<Vec> getPevnaVec(String nazevVeci) {
        return Optional.ofNullable(pevneVeci.get(nazevVeci));
    }

    /**
     * Přidá rozšiřující prvek (postavu, kontejner, rozvaděč) do místnosti.
     *
     * @param prvek rozšiřující prvek
     */
    public void pridejPrvek(RozsirujiciPrvek prvek) {
        prvky.put(prvek.getNazev(), prvek);
    }

    /**
     * @param nazevPrvku název prvku
     * @return rozšiřující prvek v této místnosti, nebo prázdný Optional
     */
    public Optional<RozsirujiciPrvek> getPrvek(String nazevPrvku) {
        return Optional.ofNullable(prvky.get(nazevPrvku));
    }

    /**
     * Zjistí, jestli je v místnosti pevná věc nebo rozšiřující prvek s daným názvem,
     * tedy něco, co hráč vidí, ale nemůže odnést.
     *
     * @param nazev název
     * @return {@code true}, pokud tu taková pevná věc nebo prvek je
     */
    public boolean obsahujeNeprenosne(String nazev) {
        return pevneVeci.containsKey(nazev) || prvky.containsKey(nazev);
    }

    /**
     * Vrátí celý výpis místa podle GDD: nadpis, popis, případně řádek
     * {@code Na zemi leží: … .} a řádek {@code Východy: …}.
     *
     * @return víceřádkový výpis místa
     */
    public String dlouhyPopis() {
        StringBuilder sb = new StringBuilder();
        sb.append(nadpis).append('\n');
        sb.append(getPopis()).append('\n');
        if (!veciNaZemi.isEmpty()) {
            sb.append(veciNaZemi.stream()
                            .map(Vec::getNazev)
                            .collect(Collectors.joining(", ", "Na zemi leží: ", ".")))
                    .append('\n');
        }
        sb.append("Východy: ").append(String.join(", ", vychody.keySet()));
        return sb.toString();
    }

    @Override
    public String toString() {
        return nazev;
    }
}
