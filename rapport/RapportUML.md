---
title: Rapport UML
subtitle: Groupe I2
author: Sacha LECLERCQ, Mathéo LELONG, Florian GAVOILLE, Sulivan CERDAN
header-include:
- \usepackage{float}
- \let\origfigure\figure
- \let\endorigfigure\enfigure
- \renewenvironment{figure}[1][H]{_origfigure[H]}{\origfigure[H]}{\endorigfigure} 
---
# Rapport UML de Labyrinth Story


![](img/UML.png "UML")

ModeLibre permet de créer un labyrinthe selon des paramètres définis.

ModeProgress gère la progression de l’utilisateur, notamment le chargement et la sauvegarde des données.

La classe Utilisateur représente le profil du joueur avec ses informations personnelles et sa progression (nom, score, etapeMax).
Elle est associée à la classe Etape par une relation de type 0..*, ce qui signifie qu’un utilisateur peut avoir plusieurs étapes liées à sa progression.
S
Chaque étape du mode progressif est identifiée par un numéro (numEtape).
Elle contient trois challenges. Cette classe permet de regrouper les défis selon leur niveau.

La classe Challenge définit un défi. Elle est liée à un attribut de type Difficulty, qui précise la difficulté du challenge à partir d’un type énuméré.

La classe Labyrinthe gère la structure du jeu : dimensions et position.
Elle contient plusieurs cellules, chacune définie par ses coordonnées et son état (estMur).