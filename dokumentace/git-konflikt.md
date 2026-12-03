# Git konflikt

Konflikt vznikl mezi větvemi `cast-2-batoh-veci` (Kryštof) a `cast-3-otevri-odlet` (Tomáš).
Vyřešil ho **Tomáš Kotrlík (gery5000)** v commitu **`37747f6`** „Slouč main do cast-3-otevri-odlet a vyřeš konflikt v Hra a PrikazPomoc“.

## Hra.java

Konflikt:

```java
<<<<<<< 1e3bfe7
        prikazy.vlozPrikaz(new PrikazOtevri(this));
        prikazy.vlozPrikaz(new PrikazOdlet(this));
=======
        prikazy.vlozPrikaz(new PrikazSeber(this));
        prikazy.vlozPrikaz(new PrikazPoloz(this));
        prikazy.vlozPrikaz(new PrikazProzkoumej(this));
>>>>>>> 17b6dd8
```

Vyřešení:

```java
        prikazy.vlozPrikaz(new PrikazSeber(this));
        prikazy.vlozPrikaz(new PrikazPoloz(this));
        prikazy.vlozPrikaz(new PrikazProzkoumej(this));
        prikazy.vlozPrikaz(new PrikazOtevri(this));
        prikazy.vlozPrikaz(new PrikazOdlet(this));
```

## PrikazPomoc.java

Konflikt:

```java
<<<<<<< 1e3bfe7
        return "Příkazy: jdi, otevri, odlet, pomoc, konec.\n"
=======
        return "Příkazy: jdi, pomoc, konec, seber, poloz, prozkoumej.\n"
>>>>>>> 17b6dd8
```

Vyřešení:

```java
        return "Příkazy: jdi, seber, poloz, prozkoumej, otevri, odlet, pomoc, konec.\n"
```
