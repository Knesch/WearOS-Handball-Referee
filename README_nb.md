# Håndball Dommer (Wear OS)

Denne appen brukes til å telle mål og stoppe tiden på en Wear OS-klokke.

## Funksjoner (Wear OS App)

* **Startskjerm**: Rask start via "Ny kamp" eller lagkonfigurasjon.
* **Drakttilpasning**: Individuelle drakffarger for hjemme- og bortelag.
* **Presis tidtaking**: Start og stopp spilletiden ved å trykke på tidsvisningen.
* **Kampstatemaskin og faser**:
    * **1. omgang**: Konfigurerbar varighet (20, 25, 30 minutter eller egendefinert).
    * **Pause**: Konfigurerbar varighet (10 minutter, egendefinert eller "Av" for direkte overgang til 2. omgang).
    * **2. omgang**: Automatisk eller manuell overgang.
* **Kampfasekorrektur**: Langt trykk på statusindikatoren åpner en meny for å korrigere kampfasen.
* **2. omgang visningsmodus**: Konfigurerbar visning (0 til 30 min eller dynamisk X til 2X min).
* **Siste 30 sekunder advarsel**: Tydelig vibrationsalarm 30 sekunder før slutten av 2. omgang (kan slås av/på, standard: På).
* **Målregistrering**: Trykk for å legge til mål (+1), lang trykk for å korrigere (-1).
* **Flerspråklig**: Støtter 10 språk med automatisk gjenkjenning av systemspråk.

## Funksjoner (Companion App - Smartphone)

* **Enhetsbehandling**: Automatisk gjenkjenning av tilkoblede Wear OS-klokker.
* **Konfigurasjonssynkronisering**: Overfør innstillinger fra telefon til klokke.

## Betjening (Wear OS)

| Handling | Resultat |
|:---|:---|
| **Trykk på tid** | Start / Stopp klokken |
| **Volumknapper** | Start / Stopp klokken |
| **Langt trykk på tid** | Åpne tidsjustering |
| **Langt trykk på status** | Korriger kampstatus |
| **Trykk på målhalvdel** | Legg til mål (+1) |
| **Langt trykk på målhalvdel** | Trekk fra mål (-1) |
| **Meny -> Neste fase** | Bytt til pause / 2. omgang |
| **Meny -> Nullstill** | Slett alt |

## Enhetstester
```bash
./gradlew test
```
