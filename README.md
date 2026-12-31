# Handball Schiedsrichter (Wear OS)

Diese App dient zum Tore zählen und Zeit stoppen auf einer Wear OS-Uhr.

Die Motivation für diese App ist, dass das heutige Handballspiel sehr schnell geworden ist und es uns als Schiedsrichtern kaum noch möglich ist, die Tore im laufenden Spiel auf der Notizkarte zu notieren, ohne Gefahr zu laufen, kritische Situationen nicht wahrzunehmen.

Ziel der App ist eine einfache und intuitive Bedienung während des Spiels.

## Features (Wear OS App)

* **Startbildschirm**: Schneller Einstieg über "Neues Spiel" oder Anpassung der Teams über "Konfiguration".
* **Trikotfarben-Anpassung**: Individuelle Trikotfarben für Heim- und Gastmannschaft (Weiß, Schwarz, Rot, Blau, Gelb, Grün, Orange, Lila).
* **Präzise Zeitnahme**: Starten und Stoppen der Spielzeit durch Tippen auf die Zeitanzeige.
* **Zeit-Korrektur**: Bei gestoppter Stoppuhr öffnet langes Drücken auf die Zeitanzeige einen Korrektur-Dialog mit Minuten- und Sekunden-Pickern (0–90 min, hohe Kontraste).
* **Zustandsautomat & Spielphasen**:
    * **1. Halbzeit**: Konfigurierbare Halbzeit-Dauer (20, 25, 30 Minuten oder freie Eingabe).
    * **Halbzeitpause**: Konfigurierbare Dauer (10 Minuten, freie Eingabe oder „Aus“ für Direktwechsel in die 2. Halbzeit).
    * **2. Halbzeit**: Automatischer Übergang oder nach Halbzeitpause.
* **Spielphasen-Korrektur**: Langes Drücken auf die Status-Anzeige zwischen Heim und Gast öffnet ein Menü zum manuellen Korrigieren des Spielstatus (1. Halbzeit, Halbzeitpause, 2. Halbzeit).
* **2. Halbzeit Anzeige-Modus**: Konfigurierbar, ob die Zeit in der 2. Halbzeit von **0 bis 30 Minuten** (Reset) oder dynamisch von **X bis 2X Minuten** (fortlaufend) angezeigt wird.
* **Letzte 30-Sekunden Warnung**: Eindeutiger Vibrationsalarm 30 Sekunden vor Ende der zweiten Halbzeit (in den Einstellungen ein-/ausschaltbar, Default: An).
* **Tor-Erfassung**: Tippen fügt Tor hinzu (+1), langes Drücken korrigiert Spielstand (-1).
* **Haptisches Feedback**: Kurze Vibration bei Aktionen, eindeutiger Alarm bei den letzten 30 Sekunden.
* **Anzeigemodus**: Always-On Display oder Ongoing Activity.
* **Mehrsprachigkeit**: Unterstützt Deutsch, Englisch, Dänisch, Schwedisch, Norwegisch, Französisch, Spanisch, Polnisch, Kroatisch und Portugiesisch (mit automatischer Erkennung der Systemsprache).

## Features (Companion App - Smartphone)

* **Geräteverwaltung**: Automatische Erkennung von verbundenen Wear OS Uhren.
* **Installations-Assistent**: Prüft, ob die Wear OS App auf der Uhr installiert ist, und bietet einen direkten Link zum Play Store an.
* **Synchronisation**: Übertragung aller Konfigurationen (Halbzeit-Dauer, Pausen, Display-Modus, Warnungen, Trikotfarben) von der Smartphone-App auf die Smartwatch.
* **Modernes Design & Lokalisierung**: Nutzt Edge-to-Edge Layout, Dark-Mode Support, Dynamic Color und unterstützt alle 10 App-Sprachen.

## Bedienung (Wear OS)

| Aktion | Ergebnis |
|:---|:---|
| **Tippen auf Zeit** | Start / Stopp der Uhr |
| **Lautstärke-Tasten** | Start / Stopp der Uhr |
| **Langes Drücken auf Zeit** | Zeit-Korrektur öffnen (Minuten & Sekunden) |
| **Langes Drücken auf Status** | Spielstatus korrigieren (1. Halbzeit, Pause, 2. Halbzeit) |
| **Tippen auf Tor-Hälfte** | Tor hinzufügen (+1) |
| **Langes Drücken auf Tor-Hälfte** | Tor abziehen (-1) |
| **Menü -> Nächste Phase** | Wechsel zur Halbzeitpause / 2. Halbzeit |
| **Menü -> Reset** | Alles löschen |

## Unit Tests
```bash
./gradlew test
```
