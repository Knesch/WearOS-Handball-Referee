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
* **2:a halvlek visningsläge**: Konfigurerbart (0 till 30 min eller 30 till 60 min).
* **Sista 30 sekunderna varning**: Tydlig vibrationsalarm 30 sekunder före slutet av 2:a halvlek (på/av i inställningar, standard: På).
* **Målregistrering**: Tryck för att lägga till mål (+1), långt tryck för att korrigera (-1).
* **Språkstöd**: Stöder tyska, engelska, danska, svenska, norska, franska, spanska, polska, kroatiska och portugisiska.

## Funktioner (Companion App - Smartphone)

* **Enhetshantering**: Automatisk upptäckt av anslutna Wear OS-klockor.
* **Installationsassistent**: Kontrollerar om Wear OS-appen är installerad på klockan och erbjuder en direktlänk till Play Butik.
* **Modern design**: Använder edge-to-edge-layout för optimal skärmanvändning.
* **Stöd för mörkt läge**: Appen anpassar sig automatiskt till smarttelefonens systeminställningar (Ljust/Mörkt).
* **Dynamisk färg**: Stöder Material You (Android 12+) för ett harmoniskt färgtema.

## Användning (Wear OS)

| Åtgärd | Resultat |
|:---|:---|
| **Tryck på tid** | Starta / Stoppa klockan |
| **Volymknapper** | Starta / Stoppa klockan |
| **Långt tryck på tid** | Öppna tidsjustering |
| **Tryck på målhalva** | Lägg till mål (+1) |
| **Långt tryck på målhalva** | Dra av mål (-1) |
| **Meny -> Nästa fas** | Byt till paus / 2:a halvlek |
| **Meny -> Återställ** | Rensa allt |

## Enhetstester
```bash
./gradlew test
```
