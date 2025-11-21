---
title: Rapport de Labyrinth Story pour le rendu UE2
subtitle: Groupe I2
author: Sacha LECLERCQ, Mathéo LELONG, Florian GAVOILLE, Sulivan CERDAN
header-include:
 - \usepackage{float}
 - \let\origfigure\figure
 - \let\endorigfigure\enfigure
 - \renewenvironment{figure}[1][H]{_origfigure[H]}{\origfigure[H]}{\endorigfigure} 
---

## Investissement dans le projet
**Membres** :

- Florian Gavoille : 30 %

- Sulivan Cerdan : 23 %

- Mathéo Lelong : 25 %

- Sacha Leclercq : 22 %

On trouve avoir un pourcentage plutôt proche en fonction de nos compétences à chacun. \ 
Florian est la personne qui a le plus travaillé et qui était le plus investit tout au long du projet, à s'occuper des bugs, du javafx,
à aider tous ceux qui ont eu des problèmes dans le groupe. \
Mathéo a, lui aussi beaucoup travaillé pendant le jalon 1 principalement et un peu moins pendant le jalon 2. \
Sulivan s'était occupé des tests, de la documentation et de plusieurs fonctions bonus avec Florian. \
Sacha s'est occupé des différents rapports, a créé les différents algorithmes de génération de labyrinthe (aléatoire et parfait) et a implémenté une pile et une file.

## Structures de données pour les labyrinthes

Pour le labyrinthe, on l'a représenté par un tableau à double dimension composé de Cellule. \
Les Cellules sont définis par leurs coordonnées (x et y des entiers) et par un boolean Mur (pour savoir si elles sont ou non des murs). \
Pour les labyrinthes aléatoires, on a utilisé une file appelée chemin qui crée un chemin entre une entrée fixe et une sortie aléatoire, ensuite, on choisit au hasard des murs dans le labyrinthe qui ne sont pas dans le chemin.
Pour les labyrinthes parfaits, on utilise une pile aussi appelée chemin, qui va parcourir un labyrinthe en profondeur et enlever les murs entre deux cellules non murs jusqu'à atteindre la sortie. \

## Algorithme de génération





\newpage

