# Sędzia Piłki Ręcznej (Wear OS)

Ta aplikacja służy do liczenia bramek i mierzenia czasu na zegarku Wear OS.

## Funkcje (Wear OS App)

* **Ekran startowy**: Szybki start przez "Nowy mecz" lub konfigurację drużyn.
* **Personalizacja koszulek**: Indywidualne kolory koszulek dla gospodarzy i gości.
* **Precyzyjny pomiar czasu**: Start i stop czasu meczu przez dotknięcie ekranu.
* **Maszyna stanów i fazy meczu**:
    * **1. połowa**: Konfigurowalny czas trwania (20, 25, 30 minut lub własny).
    * **Przerwa**: Konfigurowalny czas (10 minut, własny lub "Wyłączone" dla bezpośredniego przejścia do 2. połowy).
    * **2. połowa**: Automatyczne lub ręczne przejście.
* **Korekta fazy meczu**: Przytrzymanie wskaźnika stanu otwiera menu do korekty fazy meczu.
* **Tryb wyświetlania 2. połowy**: Konfigurowalny (od 0 do 30 min lub dynamicznie od X do 2X min).
* **Ostrzeżenie o ostatnich 30 sekundach**: Wyraźny alarm wibracyjny 30 sekund przed końcem 2. połowy (włącznik w ustawieniach, domyślnie: Włączone).
* **Rejestracja bramek**: Dotknięcie dodaje bramkę (+1), przytrzymanie koryguje (-1).
* **Języki**: Obsługuje 10 języków z automatycznym wykrywaniem języka systemowego.

## Funkcje (Companion App - Smartphone)

* **Zarządzanie urządzeniami**: Automatyczne wykrywanie połączonych zegarków Wear OS.
* **Synchronizacja konfiguracji**: Przesyłaj ustawienia z telefonu na zegarek.

## Obsługa (Wear OS)

| Akcja | Wynik |
|:---|:---|
| **Dotknięcie czasu** | Start / Stop zegara |
| **Przyciski głośności** | Start / Stop zegara |
| **Przytrzymanie czasu** | Otwórz korektę czasu |
| **Przytrzymanie statusu** | Skoryguj stan meczu |
| **Dotknięcie połowy** | Dodaj bramkę (+1) |
| **Przytrzymanie połowy** | Odejmij bramkę (-1) |
| **Menu -> Następna faza** | Przejście do przerwy / 2. połowy |
| **Menu -> Reset** | Wyczyszczenie wszystkiego |

## Testy jednostkowe
```bash
./gradlew test
```
