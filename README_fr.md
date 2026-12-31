# Arbitre de Handball (Wear OS)

Cette application sert à compter les buts et chronométrer les matchs sur une montre Wear OS.

## Fonctionnalités (Wear OS App)

* **Écran d'accueil**: Démarrage rapide via "Nouveau match" ou configuration des équipes.
* **Personnalisation des maillots**: Couleurs individuelles pour domicile et extérieur.
* **Chronométrage précis**: Démarrer et arrêter le temps en touchant l'affichage.
* **Correction du temps**: Appui long sur le chronomètre arrêté pour ajuster le temps.
* **Machine à états et phases**:
    * **1ère mi-temps**: Durée configurable (20, 25, 30 minutes ou personnalisé).
    * **Mi-temps (pause)**: Durée configurable (10 minutes, personnalisé ou "Inactif" pour transition directe vers la 2ème mi-temps).
    * **2ème mi-temps**: Transition automatique ou manuelle.
* **Correction de phase**: Un appui long sur l'indicateur d'état ouvre un menu pour corriger la phase du match.
* **Affichage 2ème mi-temps**: Configurable (0 à 30 min ou dynamique X à 2X min).
* **Alerte 30 dernières secondes**: Vibration distinctive 30 secondes avant la fin de la 2ème mi-temps (activable, par défaut : Actif).
* **Suivi des buts**: Appuyer pour ajouter un but (+1), appui long pour corriger (-1).
* **Multilingue**: Prend en charge 10 langues avec détection automatique de la langue système.

## Fonctionnalités (Companion App - Smartphone)

* **Gestion des appareils**: Détection automatique des montres Wear OS connectées.
* **Synchronisation**: Transférer tous les réglages du téléphone vers la montre.

## Utilisation (Wear OS)

| Action | Résultat |
|:---|:---|
| **Appuyer sur le temps** | Démarrer / Arrêter le chrono |
| **Boutons de volume** | Démarrer / Arrêter le chrono |
| **Appui long sur le temps** | Ouvrir le dialogue de correction |
| **Appui long sur l'état** | Corriger l'état du match |
| **Appuyer sur la moitié** | Ajouter un but (+1) |
| **Appui long sur la moitié** | Retirer un but (-1) |
| **Menu -> Phase suivante** | Passer à la mi-temps / 2ème mi-temps |
| **Menu -> Réinitialiser** | Tout effacer |

## Tests unitaires
```bash
./gradlew test
```
