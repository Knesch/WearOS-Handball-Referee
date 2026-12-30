# Håndbold Dommer (Wear OS)

Denne app bruges til at tælle mål og stoppe tiden på et Wear OS-ur.

## Funktioner (Wear OS App)

* **Startskærm**: Hurtig start via "Ny kamp" eller holdkonfiguration.
* **Trøjefarvetilpasning**: Individuelle trøjefarver til hjemme- og udehold.
* **Præcis tidsmåling**: Start og stop spilletiden ved at trykke på tidvisningen.
* **Kampstatemachine & faser**:
    * **1. halvleg**: Konfigurerbar varighed (20, 25, 30 minutter eller brugerdefineret).
    * **Halvlegspause**: Konfigurerbar varighed (10 minutter, brugerdefineret eller "Fra" for direkte overgang til 2. halvleg).
    * **2. halvleg**: Automatisk eller manuel overgang.
* **2. halvleg visningstilstand**: Konfigurerbar visning (0 til 30 min eller 30 til 60 min).
* **Sidste 30-sekunders advarsel**: Tydelig vibrationsalarm 30 sekunder før afslutningen af 2. halvleg (kan slås til/fra, standard: Til).
* **Målregistrering**: Tryk for at tilføje mål (+1), lang tryk for at korrigere (-1).
* **Haptisk feedback**: Kort vibration for handlinger, tydelig alarm for de sidste 30 sekunder.
* **Sprogunderstøttelse**: Understøtter tysk, engelsk, dansk, svensk, norsk, fransk, spansk, polsk, kroatisk og portugisisk.

## Funktioner (Companion App - Smartphone)

* **Enhedsstyring**: Automatisk registrering af tilsluttede Wear OS-ure.
* **Installationsassistent**: Kontrollerer, om Wear OS-appen er installeret på uret, og tilbyder et direkte link til Play Butik.
* **Moderne design**: Bruger edge-to-edge layout for optimal udnyttelse af skærmen.
* **Dark-Mode-understøttelse**: Appen tilpasser sig automatisk smartphonens systemindstillinger (Lys/Mørk).
* **Dynamisk farve**: Understøtter Material You (Android 12+) for et harmonisk farveskema.

## Betjening (Wear OS)

| Handling | Resultat |
|:---|:---|
| **Tryk på tid** | Start / Stop ur |
| **Lydstyrkeknapper** | Start / Stop ur |
| **Langt tryk på tid** | Åbn tidsjustering |
| **Tryk på målhalvdel** | Tilføj mål (+1) |
| **Langt tryk på målhalvdel** | Træk fra (-1) |
| **Menu -> Næste fase** | Skift til pause / 2. halvleg |
| **Menu -> Nulstil** | Nulstil alt |

## Enhedstests
```bash
./gradlew test
```
