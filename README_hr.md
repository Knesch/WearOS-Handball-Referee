# Rukometni Sudac (Wear OS)

Ova aplikacija služi za brojanje golova i mjerenje vremena na Wear OS satovima.

## Značajke (Wear OS App)

* **Početni zaslon**: Brzi početak putem "Nova utakmica" ili konfiguracije timova.
* **Prilagodba dresova**: Individualne boje dresova za domaćine i goste.
* **Precizno mjerenje vremena**: Pokretanje i zaustavljanje vremena dodirom na zaslon.
* **Faze utakmice**:
    * **1. poluvrijeme**: Podesivo trajanje (20, 25, 30 minuta ili prilagođeni unos).
    * **Poluvrijeme (pauza)**: Podesivo trajanje (10 minuta, prilagođeno ili "Isključeno" za izravan prelazak na 2. poluvrijeme).
    * **2. poluvrijeme**: Automatski ili ručni prijelaz.
* **Prikaz 2. poluvremena**: Konfigurabilno (0 do 30 min ili 30 do 60 min).
* **Upozorenje zadnjih 30 sekundi**: Prepoznatljiva vibracijska alarmi 30 sekundi prije kraja 2. poluvremena (uključivo/isključivo, zadano: Uključeno).
* **Praćenje golova**: Dodir za dodavanje gola (+1), dugo držanje za ispravak (-1).
* **Jezici**: Podržava njemački, engleski, danski, švedski, norveški, francuski, španjolski, poljski, hrvatski i portugalski.

## Značajke (Companion App - Smartphone)

* **Upravljanje uređajima**: Automatsko prepoznavanje povezanih Wear OS satova.
* **Pomoćnik za instalaciju**: Provjerava je li Wear OS aplikacija instalirana na satu i nudi izravnu vezu na Play Store.
* **Moderni dizajn**: Koristi edge-to-edge izgled za optimalno korištenje zaslona.
* **Podrška za tamni način rada**: Aplikacija se automatski prilagođava postavkama sustava pametnog telefona (Svijetlo/Tamno).
* **Dinamička boja**: Podržava Material You (Android 12+) za usklađenu shemu boja.

## Upravljanje (Wear OS)

| Radnja | Rezultat |
|:---|:---|
| **Dodir na vrijeme** | Pokreni / Zaustavi sat |
| **Tipke glasnoće** | Pokreni / Zaustavi sat |
| **Dugo držanje vremena** | Otvori prilagodbu vremena |
| **Dodir na polovicu** | Dodaj gol (+1) |
| **Dugo držanje polovice** | Oduzmi gol (-1) |
| **Izbornik -> Sljedeća faza** | Prijelaz na pauzu / 2. poluvrijeme |
| **Izbornik -> Reset** | Očisti sve |

## Unit Testovi
```bash
./gradlew test
```
