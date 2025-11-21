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

---

## Structures de données pour les labyrinthes

Pour le labyrinthe, on l'a représenté par un tableau à double dimension composé de Cellule. \
Les Cellules sont définis par leurs coordonnées (x et y des entiers) et par un boolean Mur (pour savoir si elles sont ou non des murs). \
Pour les labyrinthes aléatoires, on a utilisé une file appelée chemin qui crée un chemin entre une entrée fixe et une sortie aléatoire, ensuite, on choisit au hasard des murs dans le labyrinthe qui ne sont pas dans le chemin.
Pour les labyrinthes parfaits, on utilise une pile aussi appelée chemin, qui va parcourir un labyrinthe en profondeur et enlever les murs entre deux cellules non murs jusqu'à atteindre la sortie. \
Le labyrinthe à plusieurs attributs :
- labyrinthe : un tableau à deux dimensions de Celulle
- height : un entier représentant la longueur du labyrinthe
- width : un entier représentant la largeur du labyrinthe
- canSeeAll : un boolean pour savoir si le joueur a une vue restreinte
- posX : un entier pour la coordonnée x d'un joueur sur la vertical
- posY : un entier pour la coordonnée Y d'un joueur sur l'horizontal
- minChemin : la taille minimale d'un chemin de l'entrée à la sortie d'un labyrinthe
- maxChemin : la taille maximale d'un chemin de l'entrée à la sortie d'un labyrinthe
- chemin : une file de cellule de l'entrée à la sortie
- entree : la cellule qui sert d'entrée
- sortie : la cellule qui sert de sortie
- observateurs : une ArrayList des observateurs de Labyrinthe
- top, bottom, left, right : des KeyCode pour qu'un joueur puisse se déplacer avec le clavier
- gm : le mode de jeu du joueur
- etape : un entier de l'étape choisit par le joueur
- challenge : un entier qui détermine le challenge choisit par le joueur
- MAX_HEIGHT : un entier final pour la longueur maximale d'un labyrinthe
- MAX_WIDTH : un entier final pour la largeur maximale d'un labyrinthe

\newpage

## Algorithme de génération

#### Labyrinthes aléatoires

Pour la génération de labyrinthes aléatoires on utilise 5 méthodes :
- cheminAlea(Labyrinthe l, Cellule entree)
- entreeSortie(Labyrinthe laby)
- getNbCellFree(Labyrinthe l)
- isCellNotAWall(int x, int y, Labyrinthe l)
- generate(double pourcentage, int height, int width, boolean canSeeAll, GameMode gm, int etape, int challenge, ArrayList<LabyrintheObserver> obs)

Et un classe File faites maison appelée UneFile qui a 13 méthodes sans compter le constructeur :
- int next(int idx) : une méthode qui renvoit le prochain indice de la file
- isEmpty() : pour savoir si la file est vide
- isFull () : pour savoir si la file est pleine
- add(E elt) : qui ajoute un élément dans la liste
- remove() : qui retire le premier élément dans la file et le renvoie
- sommet() : qui renvoie le dernier élément dans la file
- getSize() : qui retourne la taille
- getContenu : qui retourne un tableau d'éléments
- getMAX() : qui renvoie la taille maximale de la file
- getQueue() : qui renvoie l'indice de la queue (prochain retrait)
- getTete() : qui renvoie l'indice de la tête (prochain ajout)
- contains(E obj) : qui renvoie un boolean si un objet est dans la file
- getElt(int idx) : qui renvoie l'élément à l'indice idx de la file

Parmis les méthodes utilisées pour la génération aléatoire il y a :

##### boolean isCellNotAWall(int x, int y, Labyrinthe l)
>Retourner si la cellule (x, y) de l est nulle ou si la cellule (x, y) du labyrinthe n'est pas nulle 
> ou si la cellule (x, y) de l est un mur

La méthode isCellNotAWall renvoie si la cellule aux coordnonnées x et y du labyrinthe l est un mur ou non

##### int getNbCellFree(Labyrinthe l)
>Soit un entier free <- 0 \
> Pour i allant de 0 à longueur de l
>  &nbsp; &nbsp; &nbsp; &nbsp; Pour j allant de 0 à largeur de l
>  &nbsp;&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; Si la cellule (i, j) de l est nulle ou si la cellule (i, j) est Mur et chemin de l contient cellule(i, j) \
>  &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; free <- free + 1 \
> Retourner free \

La méthode getNbCellFree renvoie le nombre de cases libres

##### void cheminAlea(Labyrinthe l, Cellule entree)
>créer une file chemin de taille max = labyrinthe.maxchemin \
>labyrinthe.chemin <- chemin \
>ajouter entree à chemin \
>c <- entree \
>labyrinthecells <- labyrinthe.grilledecellules \
>tant que c != sortie ou taille(chemin) < labyrinthe.maxchemin \
> &nbsp; &nbsp; &nbsp; &nbsp; alea <- nombre aléatoire entre 0 et 3 \
> &nbsp; &nbsp; &nbsp; &nbsp; si alea = 0 et c.x < labyrinthe.hauteur - 1 alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; nouvelle cellule c <- (c.x + 1, c.y) \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; mettre c dans labyrinthecells \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; ajouter c à chemin \
> &nbsp; &nbsp; &nbsp; &nbsp; sinon si alea = 1 et c.y < labyrinthe.largeur - 1 alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; nouvelle cellule c <- (c.x, c.y + 1) \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; mettre c dans labyrinthecells \
>&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; ajouter c à chemin \
>&nbsp; &nbsp; &nbsp; &nbsp; sinon si alea = 2 et c.x > 0 alors \
>&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; nouvelle cellule c <- (c.x - 1, c.y) \
>&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; mettre c dans labyrinthecells \
>&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; ajouter c à chemin \
>&nbsp; &nbsp; &nbsp; &nbsp; sinon si alea = 3 et c.y > 0 alors \
>&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; nouvelle cellule c <- (c.x, c.y - 1) \
>&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; mettre c dans labyrinthecells \
>&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; ajouter c à chemin \
>&nbsp; &nbsp; &nbsp; &nbsp; fin si \
>&nbsp; &nbsp; &nbsp; &nbsp; si c = labyrinthe.sortie et taille(chemin) < labyrinthe.minchemin alors \
>&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; retirer le dernier élément de chemin \
>&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; c <- dernier élément restant dans chemin \
>&nbsp; &nbsp; &nbsp; &nbsp; fin si \
>fin tant que \
>si taille(chemin) = labyrinthe.maxchemin alors \
>&nbsp; &nbsp; &nbsp; &nbsp; labyrinthe.sortie <- dernier élément de chemin \
> fin si \

la méthode chemin aléa crée un chemin aléatoire en l'entrée et la sortie

##### void entreeSortie(Labyrinthe laby)
> labyrinthecells <- laby.getlabyrinthe() \
> laby.entree <- nouvelle cellule(2, 0, faux) \
> laby.posx <- 2 \
> laby.posy <- 0 \
> laby.labyrinthe[2][0] <- laby.entree \
> alea <- nombre aléatoire entre 0 et 1 \
> si alea = 0 alors \
> &nbsp; &nbsp; &nbsp; &nbsp; sort <- nombre aléatoire entre 0 et laby.hauteur - 1 \
> &nbsp; &nbsp; &nbsp; &nbsp; laby.sortie <- nouvelle cellule(sort, laby.largeur - 1, faux) \
> &nbsp; &nbsp; &nbsp; &nbsp; laby.labyrinthe[sort][laby.largeur - 1] <- laby.sortie \
> sinon \
> &nbsp; &nbsp; &nbsp; &nbsp; sort <- nombre aléatoire entre 0 et laby.largeur - 1 \
> &nbsp; &nbsp; &nbsp; &nbsp; laby.sortie <- nouvelle cellule(laby.hauteur - 1, sort, faux) \
> &nbsp; &nbsp; &nbsp; &nbsp; labyrinthecells[laby.hauteur - 1][sort] <- laby.sortie \
> fin si \

La méthode entreeSortie initialise une entré fixe et une sortie aléatoire

##### Labyrinthe generate(double pourcentage, int height, int width, boolean canSeeAll, GameMode gm, int etape, int challenge, ArrayList<LabyrintheObserver> obs)
>laby <- nouveau labyrinthe(height, width, canSeeAll, gm, etape, challenge, obs) \
>laby.labyrinthe <- tableau de cellules[height][width] \
> entreeSortie(laby) \
> cheminAlea(laby, laby.entree) \
> laby.pourcentage <- entier(pourcentage * 100) \
> limite <- min( entier(pourcentage * (width * height)), nb_cellules_libres(laby) ) \
> nbwalls <- 0 \
> chemin <- laby.chemin \
> x <- 0 \
> y <- 0 \
> tant que nbwalls < limite \
> &nbsp; &nbsp; &nbsp; &nbsp; si cellule (x, y) n’est pas dans chemin alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; si tirage_aleatoire(0,1) = 1 et cellule_peut_etre_mur(x, y, laby) alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; laby.labyrinthe[x][y] <- nouvelle cellule(x, y, mur = vrai) \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; nbwalls <- nbwalls + 1 \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; fin si \
> &nbsp; &nbsp; &nbsp; &nbsp; fin si \
> &nbsp; &nbsp; &nbsp; &nbsp; y <- y + 1 \
> &nbsp; &nbsp; &nbsp; &nbsp; si y = width alors _
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; y <- 0 \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; x <- x + 1 \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; si x = height alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; x <- 0 \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; fin si \
> &nbsp; &nbsp; &nbsp; &nbsp; fin si \
> fin tant que \
> pour h allant de 0 à height - 1 \
> &nbsp; &nbsp; &nbsp; &nbsp; pour l allant de 0 à width - 1 \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; si laby.labyrinthe[h][l] = null alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp;laby.labyrinthe[h][l] <- nouvelle cellule(h, l, mur = faux) \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; fin si \
> &nbsp; &nbsp; &nbsp; &nbsp; fin pour \
> fin pour \
> notifyObserversLabyrinthe(laby) \
> notifyObservateursDeplacement(laby) \
> retourner laby \

Pour le Labyrinthe aléatoire on initialise dans un labyrinthe vide, une entrée fixe et un sortie aléatoire avec la méthode entreeSortie. \
Puis, avec la méthode cheminAlea on crée un chemin aléatoire entre l'entrée et la sortie, puis dans generate, on place des murs au hasard en respectant une limite imposée par le pourcentage.
Et on retourne le labyrinthe avec les murs placés dans le labyrinthe.
---

\newpage

#### Labyrinthes parfait

Pour la génération de labyrinthes parfaits, on utilise 6 méthodes :
- init(Labyrinthe laby)
- generate(double pourcentage, int height, int width, boolean canSeeAll, GameMode gm, int etape, int challenge, ArrayList<LabyrintheObserver> obs)
- parcours(Labyrinthe laby, int limite)
- estBordure(Labyrinthe laby, Cellule cell)
- listeVoisins(Cellule cellule, Labyrinthe laby, ArrayList<Cellule> parcouru)
- getMur(Cellule cell1, Cellule cell2, Labyrinthe laby)

Et un Pile faites maison appelée uneFile qui contient 8 méthodes sans compter le constructeur:

- isFull() : Une méthode qui retourne un boolean si la pile est pleine ou non
- push(E elt) : Une méthode qui rajoute un élément dans la pile
- isEmpty() : Une méthode qui retourne un boolean si la pile est vide ou non
- remove() : Une méthode qui supprime et retourne le dernier élément de la pile
- peek(): Une méthode qui retourne le dernier élément de la pile
- getContenu : Une méthode qui retourne le tableau d'éléments de la pile
- getSommet() : Une méthode qui retourne l'indice du sommet
- getMAX() : Une méthode qui retourne la taille maximale de la pile

Parmis les méthodes de la génération de labyrinthes parfaits il y a :

##### Cellule getMur(Cellule cell1, Cellule cell2, Labyrinthe laby)
> x <- cell1.x \
> y <- cell1.y \
> si cell1.x != cell2.x alors \
> &nbsp; &nbsp; &nbsp; &nbsp; si cell1.x < cell2.x alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; x <- x + 1 \
> &nbsp; &nbsp; &nbsp; &nbsp; sinon \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; x <- x - 1 \
> &nbsp; &nbsp; &nbsp; &nbsp; fin si \
> sinon \
> &nbsp; &nbsp; &nbsp; &nbsp; si cell1.y < cell2.y alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; y <- y + 1 \
> &nbsp; &nbsp; &nbsp; &nbsp; sinon \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; y <- y -1 \
> &nbsp; &nbsp; &nbsp; &nbsp; fin si \
> fin si \
> retourner cellule (x, y) de laby \

Retourne une cellule mur située entre deux cellules non murs dans quadrillage.

##### void ArrayList<Cellule> listeVoisins(Cellule cellule, Labyrinthe laby, ArrayList<Cellule> parcouru)
> ArrayList<Cellule> voisins = nouvelle ArrayList<>() \
> int[][] directions <- {{0,2},{2,0},{-2,0},{0,-2}} \
> pour i allant de 0 à longueur de directions \
> &nbsp; &nbsp; &nbsp; &nbsp; si (laby.cellule((x + directions[i][0]), (y + directions[i][1] != null et parcouru ne contient pas laby.cellule((x + directions[i][0]), (y + directions[i][1])) alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; si !estBordure(laby, laby.cellule((x + directions[i][0]), (y + directions[i][1]))) alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; ajouter à voisins laby.cellule((x + directions[i][0]), (y + directions[i][1])) \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; fin si \
> &nbsp; &nbsp; &nbsp; &nbsp; fin si \
> retourner voisins \

Retourne les voisins disponibles non visitées d'un labyrinthe laby

##### estBordure(Labyrinthe laby, Cellule cell)
> si cell n'est pas laby.sortie alors \
> &nbsp; &nbsp; &nbsp; &nbsp; si (cell.x < 0 ou cell.y < 0 ou cell.x > laby.height -1 ou cell.y > laby.width -1) alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; retourner vraie \
> &nbsp; &nbsp; &nbsp; &nbsp; fin si \
> fin si \
> retourner faux \

Retourne un boolean si une cellule est une bordure du labyrinthe ou non

##### void parcours(Labyrinthe)
>Cellule cell <- laby.entree \
> ArrayList<Cellule> voisins \
> UnePile<Cellule> chemin <- nouvelle UnePile<>(laby.height * laby.width) \
> ArrayList<Cellule> parcouru <- nouvelle new ArrayList<>() \
> empiler sur chemin cell \
> ajouter à parcouru cell \
> tant que(chemin n'est pas vide et cell n'est pas la sortie) \
> &nbsp; &nbsp; &nbsp; &nbsp; cell <- chemin.peek \
> &nbsp; &nbsp; &nbsp; &nbsp; voisins <- listeVoisins(cell, laby, parcouru) \
> &nbsp; &nbsp; &nbsp; &nbsp; si voisins est vide alors \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; cell <- chemin.remove() \
> &nbsp; &nbsp; &nbsp; &nbsp; sinon \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; cell <- voisin aléatoire dans voisins \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; getMur(cell, chemin.peek(), laby).setMur(faux) \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; empiler sur chemin cell \
> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; ajouter à parcouru cell \
> &nbsp; &nbsp; &nbsp; &nbsp; fin si
> fin tant que

Enlève les murs en parcourant en profondeur le labyrinthe laby.

##### Labyrinthe generate(double pourcentage, int height, int width, boolean canSeeAll, GameMode gm, int etape, int challenge, ArrayList<LabyrintheObserver> obs)
> Labyrinthe laby <- nouveau labyrinthe(height, width, canSeeAll, gm, etape, challenge, obs) \
> laby.pourcentage <- poucentage * 100 \
> limite <- pourcentage * (width * height) \
> this.init(laby) \
> parcours(laby, limite) \
> laby.notifyObserversLabyrinthe() \
> laby.notifyObserversDeplacement() \
> retourner laby \

On fait un quadrillage de murs dans le labyrinthepour créer des murs dans le labyrinthe, puis on initialise une entrée et un sortie fixe dans initialise. \
Ensuite on parcours le labyrinthe en profondeur et quand on tombe sur un mur entre deux cellules non murs du labyrinthe on l'enlève. \
Et enfin on enlève l'un des murs de manière aléatoire qui bloque la sortie .\

\newpage

---

### Efficacité 

Nous allons maintenant voir le temps pris lors de la génération d'un labyrinthe aléatoire de taille et de pourcentage de murs différents

| Taille\Pourcentage | 20%   | 30%   | 50%   |
|--------------------|-------|-------|-------|
| 10                 | 3 ms  | 0 ms  | 1 ms  |
| 20                 | 1 ms  | 1 ms  | 1 ms  |
| 40                 | 7 ms  | 6 ms  | 1 ms  |
| 50                 | 13 ms | 3 ms  | 2 ms  |
| 80                 | 26 ms | 10 ms | 17 ms |
| 100                | 35 ms | 22 ms | 34 ms |

On peut remarquer que sur des petites valeurs, la génération est plutôt rapide, mais
dès qu'on s'approche de nombres plus grands vers les centaines, la génération est bien plus lente.
Malgré tout, l'algorithme reste assez rapide.


Ensuite nous allons voir pour un Labyrinthe parfait 

| Taille  | --    |
|---------|-------|
| 10      | 3 ms  |
| 20      | 1 ms  |
| 40      | 7 ms  |
| 50      | 10 ms |
| 80      | 27 ms |
| 100     | 56 ms |

On peut voir que pour l'algorithme de génération labyrinthe parfait, le temps augmente bien plus vite
que celui aléatoire mais, que les temps de générations sont quand même assez proche et donc qu'ils sont autant efficace l'un que l'autre.


### Complément et Bilan
Pour améliorer l'efficacité du code, nous avons implémenté une limite à nos chemins, pour qu'ils soient rapides ainsi que des piles et des files. \
Nous avons regardés plusieurs algorithmes notamment, l'exploration exhaustive pour le labyrinthe parfait dont nous nous sommes grandement inspirés
pour créer le nôtre. \
Hélas, au cours de cette SAE, on a rencontré plusieurs difficultés dans la génération de l'algorithme parfait, on n'avait pas mur entre nos cellules,
et il fallut créer un quadrillage nous-même, mais on a pu en faire un qui marche. \
Pour nous améliorer il faudrait à l'avenir mieux se renseigner, mieux communiquer, la communication est arriver assez tardivement et ne pas hésiter à  demander de l'aide. \

