# Håndbold Dommer (Wear OS)

Denne app bruges til at tælle mål og stoppe tiden på et Wear OS-ur.

## Funktioner (Wear OS App)

* **Startskærm**: Hurtig start via "Ny kamp" eller holdkonfiguration.
* **Trøjefarvetilpasning**: Individuelle trøjefarver til hjemme- og udehold.
* **Præcis tidsmåling**: Start og stop spilletiden ved at trykke på tidvisningen.
* **Tidsjustering**: Langt tryk på stoppet stopur åbner en justeringsdialog med høj kontrast.
* **Kampstatemaskin & faser**:
    * **1. halvleg**: Konfigurerbar varighed (20, 25, 30 minutter eller brugerdefineret).
    * **Halvlegspause**: Konfigurerbar varighed (10 minutter, brugerdefineret eller "Fra" for direkte overgang til 2. halvleg).
    * **2. halvleg**: Automatisk eller manuel overgang.
* **Kampfasekorrektur**: Langt tryk på statusindikatoren mellem Hjemme og Ude åbner en menu til manuel korrektur af kampfasen.
* **2. halvleg visningstilstand**: Konfigurerbar visning (0 til 30 min eller dynamisk X til 2X min).
* **Sidste 30-sekunders advarsel**: Tydelig vibrationsalarm 30 sekunder før afslutningen af 2. halvleg (kan slås til/fra, standard: Til).
* **Målregistrering**: Tryk for at tilføje mål (+1), lang tryk for at korrigere (-1).
* **Haptisk feedback**: Kort vibration for handlinger, tydelig alarm for de sidste 30 sekunder.
* **Sprogunderstøttelse**: Understøtter 10 sprog med automatisk registrering af systemsprog.

## Funktioner (Companion App - Smartphone)

* **Enhedsstyring**: Automatisk registrering af tilsluttede Wear OS-ure.
* **Konfigurationssynkronisering**: Overfør alle indstillinger fra telefon til smartwatch.
* **Moderne design**: Edge-to-edge layout, mørk tilstand og dynamiske farver.

## Betjening (Wear OS)

| Handling | Resultat |
|:---|:---|
| **Tryk på tid** | Start / Stop ur |
| **Lydstyrkeknapper** | Start / Stop ur |
| **Langt tryk på tid** | Åbn tidsjustering |
| **Langt tryk på status** | Ret kampstatus |
| **Tryk på målhalvdel** | Tilføj mål (+1) |
| **Langt tryk på målhalvdel** | Træk fra (-1) |
| **Menu -> Næste fase** | Skift til pause / 2. halvleg |
| **Menu -> Nulstil** | Nulstil alt |

## Enhedstests
```bash
./gradlew test
```
