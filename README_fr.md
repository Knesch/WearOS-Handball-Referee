# Arbitre de Handball (Wear OS)

Cette application sert à compter les buts et chronométrer les matchs sur une montre Wear OS.

## Fonctionnalités (Wear OS App)

* **Écran d'accueil**: Démarrage rapide via "Nouveau match" ou configuration des équipes.
* **Personnalisation des maillots**: Couleurs individuelles pour domicile et extérieur.
* **Chronométrage précis**: Démarrer et arrêter le temps en touchant l'affichage.
* **Machine à états et phases**:
    * **1ère mi-temps**: Durée configurable (20, 25, 30 minutes ou personnalisé).
    * **Mi-temps (pause)**: Durée configurable (10 minutes, personnalisé ou "Inactif" pour transition directe vers la 2ème mi-temps).
    * **2ème mi-temps**: Transition automatique ou manuelle.
* **Affichage 2ème mi-temps**: Configurable (0 à 30 min ou 30 à 60 min).
* **Alerte 30 dernières secondes**: Vibration distinctive 30 secondes avant la fin de la 2ème mi-temps (activable, par défaut : Actif).
* **Suivi des buts**: Appuyer pour ajouter un but (+1), appui long pour corriger (-1).
* **Multilingue**: Prend en charge l'allemand, l'anglais, le danois, le suédois, le norvégien, le français, l'espagnol, le polonais, le croate et le portugais.

## Fonctionnalités (Companion App - Smartphone)

* **Gestion des appareils**: Détection automatique des montres Wear OS connectées.
* **Assistant d'installation**: Vérifie si l'application Wear OS est installée sur la montre et propose un lien direct vers le Play Store.
* **Design moderne**: Utilise une disposition edge-to-edge pour une utilisation optimale de l'écran.
* **Support du mode sombre**: L'application s'adapte automatiquement aux paramètres système du smartphone (Clair/Sombre).
* **Couleur dynamique**: Prend en charge Material You (Android 12+) pour un jeu de couleurs harmonieux.

## Utilisation (Wear OS)

| Action | Résultat |
|:---|:---|
| **Appuyer sur le temps** | Démarrer / Arrêter le chrono |
| **Boutons de volume** | Démarrer / Arrêter le chrono |
| **Appui long sur le temps** | Ouvrir le dialogue de correction |
| **Appuyer sur la moitié** | Ajouter un but (+1) |
| **Appui long sur la moitié** | Retirer un but (-1) |
| **Menu -> Phase suivante** | Passer à la mi-temps / 2ème mi-temps |
| **Menu -> Réinitialiser** | Tout effacer |

## Tests unitaires
```bash
./gradlew test
```
