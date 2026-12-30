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
* **Tryb wyświetlania 2. połowy**: Konfigurowalny (od 0 do 30 min lub od 30 do 60 min).
* **Ostrzeżenie o ostatnich 30 sekundach**: Wyraźny alarm wibracyjny 30 sekund przed końcem 2. połowy (włącznik w ustawieniach, domyślnie: Włączone).
* **Rejestracja bramek**: Dotknięcie dodaje bramkę (+1), przytrzymanie koryguje (-1).
* **Języki**: Obsługuje niemiecki, angielski, duński, szwedzki, norweski, francuski, hiszpański, polski, chorwacki i portugalski.

## Funkcje (Companion App - Smartphone)

* **Zarządzanie urządzeniami**: Automatyczne wykrywanie połączonych zegarków Wear OS.
* **Asystent instalacji**: Sprawdza, czy aplikacja Wear OS jest zainstalowana na zegarku i oferuje bezpośredni link do Sklepu Play.
* **Nowoczesny design**: Wykorzystuje układ edge-to-edge dla optymalnego wykorzystania ekranu.
* **Obsługa trybu ciemnego**: Aplikacja automatycznie dopasowuje się do ustawień systemowych smartfona (Jasny/Ciemny).
* **Dynamiczny kolor**: Obsługuje Material You (Android 12+) dla harmonijnej schematy kolorów.

## Obsługa (Wear OS)

| Akcja | Wynik |
|:---|:---|
| **Dotknięcie czasu** | Start / Stop zegara |
| **Przyciski głośności** | Start / Stop zegara |
| **Przytrzymanie czasu** | Otwórz korektę czasu |
| **Dotknięcie połowy** | Dodaj bramkę (+1) |
| **Przytrzymanie połowy** | Odejmij bramkę (-1) |
| **Menu -> Następna faza** | Przejście do przerwy / 2. połowy |
| **Menu -> Reset** | Wyczyszczenie wszystkiego |

## Testy jednostkowe
```bash
./gradlew test
```
