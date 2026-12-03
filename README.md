# Kotva

Semestrální týmová textová adventura v Javě (4IT107) zasazená na vesmírnou stanici Kotva.

**Verze:** `0.1.0` (týmový prototyp)

## Členové týmu

| Jméno a příjmení | GitHub účet | Podíl na prototypu |
| --- | --- | --- |
| Patrik Plaňanský | `Patrion122` | Maven základ, kostra hry, mapa stanice, `jdi`, `pomoc`, `konec`, `HraTest` |
| Kryštof Kubový | `krystofkubovy` | `Vec`, `Batoh`, `seber`, `poloz`, `prozkoumej`, `BatohTest`, dokumentace konfliktu |
| Tomáš Kotrlík | `gery5000` | `otevri`, `odlet`, výhra a prohra, `OtevriAOdletTest`, vyřešení Git konfliktu |
| Marek Kučera | `mcre911` | `Postava`, `mluv` (Marek), testy postavy a průchodu |

## Struktura repozitáře

- `gamedesign/` – Game Design Document (`GDD.md`) a mapa stanice (`mapa.png`, `mapa.svg`)
- `kotva prototyp/` – Maven projekt s hratelným prototypem a JUnit 5 testy
- `dokumentace/` – dokumentace týmové spolupráce a vyřešeného Git konfliktu

## Sestavení, testy a spuštění prototypu

Ve složce `kotva prototyp/`:

```bash
# Spuštění unit testů (JUnit 5)
mvn test

# Sestavení spustitelného .jar archivu
mvn package

# Spuštění hry
java -jar target/kotva.jar
```
