---
title: Rapport de suivi de Labyrinth Story
subtitle: Groupe I2
author: Sacha LECLERCQ, Mathéo LELONG, Florian GAVOILLE, Sulivan CERDAN
header-include:
  - \usepackage{float}
  - \let\origfigure\figure
  - \let\endorigfigure\enfigure
  - \renewenvironment{figure}[1][H]{_origfigure[H]}{\origfigure[H]}{\endorigfigure} 
---

## Semaine 1

Tout le monde s'est occupé du diagramme de cas d'utilisation

- Florian Gavoille :
    - S'est occupé d'un prototype d'interface (afficher progression)
    - Travaille sur l'UML

- Sulivan Cerdan :
    - S'est occupé d'un prototype d'interface (déplacer joueur)

- Mathéo Lelong :
    - S'est occupé d'un prototype d'interface (lancer mode progression)
    - Travaille sur l'UML

- Sacha Leclercq :
    - S'est occupé d'un prototype d'interface(charger profil)
    - Corrige les autres prototypes d'interface
    - Commence le rapport en analyse et commence le rapport de suivi

## Semaine 2


- Florian Gavoille :
    - Finit l'UML et aide au rapport en analyse
    - Ajoute Cellule
    - Modifie Labyrinthe
    - Ajoute une vue pour le Labyrinthe

- Sulivan Cerdan :
    - Corrige l'UML
    - Corrige les problèmes sur les classes, dont la classe Cellule

- Mathéo Lelong :
    - Finit l'UML
    - Implémente les autres classes de bases
    - Organise les dossiers pour le MVC
    - Ajoute pom.xml

- Sacha Leclercq :
    - Finit le rapport en analyse
    - Continue le rapport de suivi
    - Implémente des classes de bases
    - S'occupe de la création des contours

## Semaine 3


- Florian Gavoille :
    - Permet au joueur de se déplacer avec les touches directionnelles
    - S'occupe des vues (visuels et fonctionnement)
    - Corrige les différents codes
    - Crée une autre méthode de génération des murs
    - Enlève les fichiers inutiles
    - S'occupe du menu principal
    - Ajoute un retour arrière
    - Ajoute des effets sur les boutons
    - Ajoute une vérification du pseudo

- Sulivan Cerdan :
    - S'occupe des tests
    - S'occupe de la javadoc
    - Sérialise ChargerUtilisateur et CréerUtilisateur

- Mathéo Lelong :
    - Implémente la vue du labyrinthe
    - Permet au joueur de se déplacer
    - S'occupe des bugs
    - S'occupe du fonctionnement des vues
    - S'occupe de Modeprogress
    - S'occupe de la vision restreinte d'un utilisateur
    - Crée les contrôleurs et les vues

- Sacha Leclercq:
    - Crée une méthode pour le labyrinthe aléatoire
    - Implémente une file
    - Fait un chemin aléatoire pour garantir un chemin entre une entrée et une sortie
    - Continue le rapport de suivi
    - Fait le rapport UML
    - Fait le README

## Semaine 4


- Florian Gavoille :
    - S'occupe des divers bugs
    - Implémente l'interface GameMode et l'interface LabyGen
    - Refactor le code

- Sulivan Cerdan :
    - Crée les interfaces GameMod et LabyGen
    - Ajoute d'un nouvel algorithme pour la génération de labyrinthe aléatoire et modification de la méthode SetMur
    - S'occupe de la description de fonctions

- Mathéo Lelong :
    - Nouvelle vue limitée du labyrinthe

- Sacha Leclercq :
    - Initialisation du labyrinthe parfait et ajout du setMur dans la classe Cellule pour celui-ci
    - Continue le rapport de suivi
    - Met à jour l'UML

## Semaine 5


- Florian Gavoille :
  - S'occupe des divers bugs
  - S'occupe du changement des musiques

- Sulivan Cerdan :
  - Ajoute des musiques
  - Met à jour les tests
  - Met à jour les getters
  - Met à jour les setters
  - Commence le mode temps limité

- Mathéo Lelong :
  - Fait une nouvelle version de la vue limité

- Sacha Leclercq :
  - Fait un premier algorithme de labyrinthe parfait
  - Implémente une pile
  - Fait un premier algorithme de parcours en profondeur
  - Continue le rapport de suivi

## Semaine 6

- Florian Gavoille : 
  - Retravaille le menu principal
  - Ajoute un retour à la sélection de mode jeux
  - Ajoute de la javadoc
  - Corrige les bugs (bouger en cliquant)
  - Ajoute une option paramètres
  - Corrige les tests

- Sulivan Cerdan :
  - Finit le mode temps limité

- Mathéo Lelong :
  - Finit la vue limité du labyrinthe
  - Finit la vue restreinte 

- Sacha Leclercq :
  - Corrige et fini l'algorithme du labyrinthe parfait et du parcours en profondeur
  - Continue et fini le rapport de suivi
  - Met à jour le rapport UML
  - Fait le rapport de Dév Efficace