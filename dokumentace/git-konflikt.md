# Git konflikt a jeho vyřešení

Tento dokument popisuje merge konflikt, který vznikl při práci na prototypu Kotva, a jak jsme ho vyřešili.

## Shrnutí

| | |
| --- | --- |
| Kdy | 3. 12. 2026, 18:45–18:53 |
| Kdo konflikt vyřešil | Tomáš Kotrlík (gery5000) |
| Střetly se větve | `cast-2-batoh-veci` (Kryštof Kubový) a `cast-3-otevri-odlet` (Tomáš Kotrlík) |
| Konfliktní soubory | `kotva prototyp/src/main/java/logika/Hra.java`, `kotva prototyp/src/main/java/logika/PrikazPomoc.java` |
| Commit s vyřešením | `37747f6` Slouč main do cast-3-otevri-odlet a vyřeš konflikt v Hra a PrikazPomoc |
| Výsledek | Zůstaly příkazy obou členů, `mvn test` prochází (14/14 testů) |

## Jak konflikt vznikl

1. Patrik sloučil základ projektu do `main` (PR #1, commit `3301816`).
2. Kryštof i Tomáš si stáhli **stejný** `main` a každý založil svou větev:
   - Kryštof `cast-2-batoh-veci`: příkazy `seber`, `poloz`, `prozkoumej`,
   - Tomáš `cast-3-otevri-odlet`: příkazy `otevri`, `odlet`.
3. Oba nezávisle upravili **stejná místa** ve stejných souborech:
   - na konci konstruktoru `Hra()` přidali registraci svých příkazů,
   - v `PrikazPomoc` přepsali stejný řádek se seznamem příkazů.
4. Kryštof sloučil svou větev do `main` jako první (PR #2, commit `17b6dd8`), bez konfliktu.
5. Tomáš pak sloučil aktualizovaný `main` do své větve. Git nevěděl, kterou z obou verzí ponechat, a ohlásil konflikt:

```text
CONFLICT (content): Merge conflict in kotva prototyp/src/main/java/logika/Hra.java
CONFLICT (content): Merge conflict in kotva prototyp/src/main/java/logika/PrikazPomoc.java
```

## Co git ukázal

`Hra.java`, konstruktor (nahoře Tomášova verze, dole verze z `main` s Kryštofovými příkazy):

```java
        prikazy.vlozPrikaz(new PrikazKonec(this));
<<<<<<< 1e3bfe7
        prikazy.vlozPrikaz(new PrikazOtevri(this));
        prikazy.vlozPrikaz(new PrikazOdlet(this));
=======
        prikazy.vlozPrikaz(new PrikazSeber(this));
        prikazy.vlozPrikaz(new PrikazPoloz(this));
        prikazy.vlozPrikaz(new PrikazProzkoumej(this));
>>>>>>> 17b6dd8
    }
```

`PrikazPomoc.java`:

```java
<<<<<<< 1e3bfe7
        return "Příkazy: jdi, otevri, odlet, pomoc, konec.\n"
=======
        return "Příkazy: jdi, pomoc, konec, seber, poloz, prozkoumej.\n"
>>>>>>> 17b6dd8
```

## Jak jsme konflikt vyřešili

Ani jedna strana nebyla špatně. Každá přidávala jiné příkazy, takže správné řešení je **ponechat obě části**. Nesmí se vybrat jen jedna verze, jinak by se ztratily příkazy druhého člena.

`Hra.java` po vyřešení:

```java
        prikazy.vlozPrikaz(new PrikazJdi(this));
        prikazy.vlozPrikaz(new PrikazPomoc());
        prikazy.vlozPrikaz(new PrikazKonec(this));
        prikazy.vlozPrikaz(new PrikazSeber(this));
        prikazy.vlozPrikaz(new PrikazPoloz(this));
        prikazy.vlozPrikaz(new PrikazProzkoumej(this));
        prikazy.vlozPrikaz(new PrikazOtevri(this));
        prikazy.vlozPrikaz(new PrikazOdlet(this));
```

`PrikazPomoc.java` po vyřešení:

```java
        return "Příkazy: jdi, seber, poloz, prozkoumej, otevri, odlet, pomoc, konec.\n"
```

Postup:

1. Odstranit značky `<<<<<<<`, `=======` a `>>>>>>>`.
2. Spojit obě verze do jedné (viz výše).
3. Spustit `mvn test` a ověřit, že projdou testy obou členů (`BatohTest` i `OtevriAOdletTest`).
4. Commitnout merge: `37747f6`.
5. Pushnout větev a sloučit ji do `main` (PR #3, commit `3aa56c1`).

## Ověření

Na `main` po sloučení (`3aa56c1`) v `kotva prototyp/`:

```text
mvn test
Tests run: 5  -- in logika.BatohTest
Tests run: 5  -- in logika.HraTest
Tests run: 4  -- in logika.OtevriAOdletTest
Tests run: 14, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Kde to najít v historii

```text
*   3aa56c1  Merge pull request #3 from Patrion122/cast-3-otevri-odlet   (Tomáš)
|\
| *   37747f6  Slouč main do cast-3-otevri-odlet a vyřeš konflikt ...    (Tomáš)  ← vyřešení konfliktu
| |\
| |/
|/|
* |   17b6dd8  Merge pull request #2 from Patrion122/cast-2-batoh-veci    (Kryštof)
|\ \
| * | d4d7ed5  Přidej příkazy seber, poloz, prozkoumej a testy batohu    (Kryštof)
| * | fa87f16  Přidej třídy Vec a Batoh a startovní věci v místnostech   (Kryštof)
|/ /
| * 1e3bfe7  Přidej unit testy pro otevri, odlet a konec hry             (Tomáš)
| * 928a890  Přidej příkazy otevri a odlet pro výhru a prohru            (Tomáš)
|/
*   3301816  Merge pull request #1 from Patrion122/cast-1-maven-zaklad   (Patrik)
```

Commit `37747f6` je merge commit se dvěma rodiči: `1e3bfe7` (Tomášova větev) a `17b6dd8` (`main` s Kryštofovou prací). Konflikt si jde kdykoli znovu ukázat bez zásahu do repozitáře:

```text
git merge-tree --write-tree 1e3bfe7 17b6dd8
```
