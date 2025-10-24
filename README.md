# Une histoire de Labyrinthes


##  Objectif

Ce projet universitaire consiste à développer un **jeu de labyrinthe** en Java, selon l’architecture **Modèle-Vue-Contrôleur (MVC)**.
Le joueur doit se déplacer dans un labyrinthe généré aléatoirement pour atteindre la **sortie** en respectant les consignes des jalons.

---

## 🧱 Fonctionnalités principales

* Génération **aléatoire** du labyrinthe à chaque partie.
* Interface **graphique JavaFX**.
* Contrôle du joueur via le **clavier** ou **souris**.
* Gestion de **plusieurs modes de jeu** (par exemple : mode libre, challenge, etc.).
* Système d’**utilisateurs** (création, chargement, sauvegarde).
* Possibilité de **reprendre une partie** ou de **démarrer une nouvelle**.

---

## 🧩 Architecture du projet

### 🔹 Structure des packages

```
src/main/java/fr/univlille/iut/sae302/labyrinthstory/
├── controleur/
│   ├── LabyrintheController.java
│   ├── ModeLibreController.java
│   ├── ModeProgressController.java
│   ├── ChoisirUtilisateurController.java
│   └── CreerUtilisateurController.java
│
├── modele/
│   ├── Labyrinthe.java
│   ├── Cellule.java
│   ├── Utilisateur.java
│   ├── ModeLibre.java
│   ├── Challenge.java
│   ├── Etape.java
│   └── Difficulty.java
│
├── vue/
│   ├── LabyrintheView.java
│   ├── ModeLibreView.java
│   ├── ModeProgressView.java
│   ├── ChoisirUtilisateurView.java
│   ├── CreerUtilisateurView.java
│   └── UnifieView.java
│
└── App.java   ← Point d’entrée principal (JavaFX)
```

---

## Détails techniques

###  Modèle

Contient toute la logique métier :

* Génération et stockage du labyrinthe (`Labyrinthe`, `Cellule`).
* Données utilisateur (`Utilisateur`, `ModeLibre`, `Challenge`, etc.).
* Gestion de la difficulté et de la progression (`Difficulty`, `Etape`).

###  Vue

Responsable de l’affichage avec **JavaFX** :

* Interface de jeu (`LabyrintheView`, `ModeLibreView`).
* Écrans de sélection ou de création d’utilisateur.
* Vue unifiée (`UnifieView`) permettant de naviguer entre les différents écrans.

###  Contrôleur

Intermédiaire entre la vue et le modèle :

* Gère les événements (clavier, boutons, etc.).
* Met à jour le modèle et notifie la vue des changements.
* Exemples : `LabyrintheController`, `ModeProgressController`, `ChoisirUtilisateurController`.

---

##  Aspects MVC

* **Modèle** : indépendant des interfaces.
* **Vue** : observe le modèle (mise à jour automatique des affichages).
* **Contrôleur** : traduit les interactions de l’utilisateur en actions sur le modèle.

> Le projet respecte ainsi le découplage entre les couches et favorise la maintenabilité.

---

##  Technologies utilisées

* **Java 17+**
* **JavaFX 21**
* **Pattern MVC**
* **Git / GitLab**
* **VS Code** (avec extension Java et JavaFX)
* **JUnit 5** pour les tests unitaires

---

## Exécution du projet

1. Cloner le projet :

   ```bash
   git clone <url_du_dépôt_git>
   ```
2. Lancer l’application :

   ```bash
   App.java
   ```
3. (Si nécessaire) ajouter le module JavaFX :

   ```
   --module-path "chemin/vers/javafx/lib" --add-modules javafx.controls,javafx.fxml
   ```

---


## Améliorations possibles

* Ajouter un **système de score**.
* Implémenter une **sauvegarde de progression**.
* Ajouter des **pièges ou ennemis**.
* Personnaliser les labyrinthes (taille, thème graphique).

---

##  Équipe

* **Gavoille Florian** — Université de Lille — BUT Informatique, S3
* **Cerdan sulivan** — Université de Lille — BUT Informatique, S3
* **Gavoille Florian** — Université de Lille — BUT Informatique, S3


