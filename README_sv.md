# Handbollsdomare (Wear OS)

Denna app används för att räkna mål och ta tid på en Wear OS-klokka.

## Funktioner (Wear OS App)

* **Startskärm**: Snabbstart via "Ny match" eller lagkonfiguration.
* **Tröjfärgstajling**: Individuella tröjfärger för hemma- och bortalag.
* **Exakt tidtagning**: Starta och stoppa matchtiden genom att trycka på tidsvisningen.
* **Matchstatemaskin & faser**:
    * **1:a halvlek**: Konfigurerbar halvlekstid (20, 25, 30 minuter eller anpassad inmatning).
    * **Halvtidspaus**: Konfigurerbar tid (10 minuter, anpassad eller "Av" för direkt övergång till 2:a halvlek).
    * **2:a halvlek**: Automatisk eller manuell övergång.
* **Matchfasjustering**: Långt tryck på statusindikatorn öppnar en meny för att korrigera matchfasen.
* **2:a halvlek visningsläge**: Konfigurerbart (0 till 30 min eller dynamiskt X till 2X min).
* **Sista 30 sekunderna varning**: Tydlig vibrationsalarm 30 sekunder före slutet av 2:a halvlek (på/av i inställningar, standard: På).
* **Målregistrering**: Tryck för att lägga till mål (+1), långt tryck för att korrigera (-1).
* **Språkstöd**: Stöder 10 språk med automatisk identifiering av systemspråk.

## Funktioner (Companion App - Smartphone)

* **Enhetshantering**: Automatisk upptäckt av anslutna Wear OS-klockor.
* **Konfigurationssynkronisering**: Överför inställningar från telefon till klocka.

## Användning (Wear OS)

| Åtgärd | Resultat |
|:---|:---|
| **Tryck på tid** | Starta / Stoppa klockan |
| **Volymknapper** | Starta / Stoppa klockan |
| **Långt tryck på tid** | Öppna tidsjustering |
| **Långt tryck på status** | Korrigera matchstatus |
| **Tryck på målhalva** | Lägg till mål (+1) |
| **Långt tryck på målhalva** | Dra av mål (-1) |
| **Meny -> Nästa fas** | Byt till paus / 2:a halvlek |
| **Meny -> Återställ** | Rensa allt |

## Enhetstester
```bash
./gradlew test
```
