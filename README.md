# Kotva

Konzolová textová adventura v Javě (Java 21) zasazená na vesmírnou stanici Kotva. Hráč v roli pilota záchranného člunu prozkoumává dvanáct místností stanice, řeší příčinu nouzového volání SOS, komunikuje s posádkou a snaží se bezpečně odletět.

**Verze:** `1.0.0`

## Členové týmu

| Jméno a příjmení | xname | GitHub účet | Příkazy | Rozšiřující prvky |
| --- | --- | --- | --- | --- |
| Patrik Plaňanský | `plap04` | `Patrion122` | `prozkoumej`, `precist` | rozvaděč (`Rozvadec`) |
| Kryštof Kubový | `kubk25` | `krystofkubovy` | `pouzij`, `zadej` *(+ `uloz`, `nacti`)* | — |
| Tomáš Kotrlík | `kott14` | `gery5000` | `otevri`, `odlet` | truhla (`Truhla`), schránka (`Schranka`) |
| Marek Kučera | `kucm35` | `mcre911` | `mluv`, `dej` | Eva (`Eva`), Marek (`Marek`) |

## Struktura repozitáře

- `kotva/` – hotová verze hry (Maven projekt, zdrojové kódy v `src/`, JUnit 5 testy v `test/`)
- `gamedesign/` – herní návrh (`GDD.md`) a mapa stanice (`mapa.png`, `mapa.svg`)
- `kotva prototyp/` – starší školní prototyp (původní nástřel, hotová hra je v `kotva/`)

## Sestavení, testy a spuštění

Všechny příkazy spouštěj ve složce `kotva/`:

```bash
# Spuštění JUnit 5 testů
mvn test

# Sestavení spustitelného archivu target/kotva.jar
mvn package

# Spuštění hry
java -jar target/kotva.jar
```

## Uložení hry

Příkaz `uloz` zapíše rozehranou hru do souboru `save.txt` ve složce, odkud se hra spouští (při dalším uložení jej přepíše). Příkaz `nacti` tento soubor ověří a obnoví uložený stav hry.
