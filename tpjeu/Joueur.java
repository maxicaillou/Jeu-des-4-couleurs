/*
Groupe CB
Gravier Maximilien
Tchiboukdjian Carla
TP: Jeu des quatre couleurs
06/11/2026
*/
package tpjeu;

import java.util.Scanner;
import java.util.Random;


public class Joueur { //classe joueur qui représente un joueur (humain ou ordinateur)

    // attributs pour tous les joueurs
    private static Scanner sc = new Scanner(System.in);    
    private static Random gen = new Random();               // tirages au sort

    // attributs propres à chaque joueur
    private String pseudo;          // pseudo du joueur
    private boolean humain;         // true = joueur humain et false = ordinateur
    private int[][] grille;         // grille
    private boolean medRouge;       // true si le joueur a déjà la médaille rouge
    private boolean medVerte;       
    private boolean medJaune;       
    private boolean medBleue;       
    private int nbreVides;          // nb de cases vides de la grille

    // numéros des couleurs
    private int rouge;
    private int verte;
    private int jaune;
    private int bleue;
    
    public Joueur(String pseudo) {   // constructeur joueur humain
        this.pseudo = pseudo;
        this.humain = true;
        this.grille = new int[4][4];        // grille vide
        this.medRouge = false;              // aucune médaille au départ
        this.medVerte = false;
        this.medJaune = false;
        this.medBleue = false;
        this.nbreVides = 16;                // 4 x 4 cases vides
        this.rouge = 1;
        this.verte = 2;
        this.jaune = 3;
        this.bleue = 4;
    }

    public void afficher() {    //affichage
        System.out.println("Joueur:" + pseudo);
        System.out.println("    1    2    3    4");
        for (int i = 0; i < grille.length; i++) {
            System.out.print(i + 1 + " ");
            for (int j = 0; j < grille[i].length; j++) {
                System.out.print("|_" + grille[i][j] + "_|");
            }
            System.out.println();
        }
        // médailles et cases vides
        System.out.println("Medaille rouge: " + medRouge);
        System.out.println("Medaille verte: " + medVerte);
        System.out.println("Medaille jaune: " + medJaune);
        System.out.println("Medaille bleue: " + medBleue);
        System.out.println("Cases vides: " + nbreVides);
    }

    public int choixCouleur(int[] tabCoul) { //choix des couleurs tirées au sort 
        System.out.println("Tirage au sort de deux pions: " + tabCoul[0] + " et " + tabCoul[1]);
        System.out.println("(Pour rappel rouge=1,vert=2,jaune=3,bleue=4)");
        System.out.println(pseudo + ", quel pion choisis-tu ?");
        int pion1 = sc.nextInt();
        // vérification
        while (pion1 != tabCoul[0] && pion1 != tabCoul[1]) {
            System.out.println("ERREUR" + pseudo + ", quel pion choisis-tu ?");
            pion1 = sc.nextInt();
        }
        return pion1;
    }

    public int[] placeCouleur(int coul) { //placement du pion par le joueur
        // choix ligne
        System.out.println(pseudo + ", quelle ligne choisis-tu ?");
        int ligne1 = sc.nextInt();
        while (ligne1 != 1 && ligne1 != 2 && ligne1 != 3 && ligne1 != 4) {
            System.out.println("ERREUR" + pseudo + ", quel ligne choisis-tu ?");
            ligne1 = sc.nextInt();
        }
        // choix colonne
        System.out.println(pseudo + ", quelle colonne choisis-tu ?");
        int colonne1;
        colonne1 = sc.nextInt();
        while (colonne1 != 1 && colonne1 != 2 && colonne1 != 3 && colonne1 != 4) {
            System.out.println("ERREUR" + pseudo + ", quel colonne choisis-tu ?");
            colonne1 = sc.nextInt();
        }
        //vérification 
        while (grille[ligne1 - 1][colonne1 - 1] != 0) {
            System.out.println("ERREUR case deja occupee, " + pseudo + ", choisis une autre case.");
            System.out.println(pseudo + ", quelle ligne choisis-tu ?");
            ligne1 = sc.nextInt();
            while (ligne1 != 1 && ligne1 != 2 && ligne1 != 3 && ligne1 != 4) {
                System.out.println("ERREUR" + pseudo + ", quel ligne choisis-tu ?");
                ligne1 = sc.nextInt();
            }
            System.out.println(pseudo + ", quelle colonne choisis-tu ?");
            colonne1 = sc.nextInt();
            while (colonne1 != 1 && colonne1 != 2 && colonne1 != 3 && colonne1 != 4) {
                System.out.println("ERREUR" + pseudo + ", quel colonne choisis-tu ?");
                colonne1 = sc.nextInt();
            }
        }
        // on pose le pion avec -1 car le tableau commence à 0 et on retire une case vide
        grille[ligne1 - 1][colonne1 - 1] = coul;
        nbreVides = nbreVides - 1;
        int[] coord = {ligne1 - 1, colonne1 - 1};
        return coord;
    }

    public boolean verifAligne(int[] tabCoord) { //vérifie si dernier pion posé forme un alignement de 4 pions de même couleur
        int l = tabCoord[0];                // ligne dernier pion
        int c = tabCoord[1];                // colonne dernier pion
        int pion1 = grille[l][c];           // couleur dernier pion
        boolean aligne = false;
        // on teste ligne, colonne et les deux diagonales
        if (grille[l][0] == pion1 && grille[l][1] == pion1 && grille[l][2] == pion1 && grille[l][3] == pion1) { //ligne
            aligne = true;
        }
        if (grille[0][c] == pion1 && grille[1][c] == pion1 && grille[2][c] == pion1 && grille[3][c] == pion1) { //colonne
            aligne = true;
        }
        if (l == c && grille[0][0] == pion1 && grille[1][1] == pion1 && grille[2][2] == pion1 && grille[3][3] == pion1) { //diagonale \
            aligne = true;
        }
        if (l + c == 3 && grille[0][3] == pion1 && grille[1][2] == pion1 && grille[2][1] == pion1 && grille[3][0] == pion1) { //diagonale /
            aligne = true;
        }
        // s'il y a alignement on donne la médaille de couleur
        if (aligne) {
            if (pion1 == rouge) {
                medRouge = true;
            } else if (pion1 == verte) {
                medVerte = true;
            } else if (pion1 == jaune) {
                medJaune = true;
            } else {
                medBleue = true;
            }
            System.out.println("Bravo " + pseudo + ", alignement de 4 ! Medaille remportee.");
        }
        return aligne;
    }

    public void videGrille() { //vide la grille avec tutes les cases à 0
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                grille[i][j] = 0;
            }
        }
        nbreVides = 16;
    }

    public void tourJeu(Joueur adv) { //tour de jeu entre 2 joueurs humains
        System.out.println("");
        // tirage au sort des 2 couleurs
        int[] tabCoul = new int[2];
        tabCoul[0] = gen.nextInt(rouge, bleue + 1);
        tabCoul[1] = gen.nextInt(rouge, bleue + 1);

        // ce joueur choisit sa couleur
        this.afficher();
        int choix = this.choixCouleur(tabCoul);
        int autre;          // couleur pour l'adversaire
        if (choix == tabCoul[0]) {
            autre = tabCoul[1];
        } else {
            autre = tabCoul[0];
        }
        // il place son pion et on vérifie l'alignement
        int[] coord = this.placeCouleur(choix);
        if (this.verifAligne(coord)) {
            this.videGrille();              // vide que s'il y a alignement
        }

        // l'adversaire place le pion restant
        adv.afficher();
        System.out.println(adv.pseudo + ", tu dois placer le pion " + autre);
        int[] coord2 = adv.placeCouleur(autre);
        if (adv.verifAligne(coord2)) {
            adv.videGrille();
        }
    }

    public int verifTermine() { //vérifie si partie terminée 
        if (medRouge && medVerte && medJaune && medBleue) {
            return 2;
        }
        if (nbreVides == 0) {
            return 1;
        }
        return 0;
    }

    public Joueur desigVainq(Joueur adv) { // désigne vainqueur
        int r1 = this.verifTermine();
        int r2 = adv.verifTermine();
        if (r1 == 2) {
            return this;
        }
        if (r2 == 2) {
            return adv;
        }
        if (r1 == 1) {
            return adv;              //perdant donc adversaire gagne
        }
        if (r2 == 1) {
            return this;
        }
        return null;                 // personne n'a encore gagné ni perdu
    }

    
    public Joueur() { //constructeur ordinateur
        this("ordinateur");         // on réutilise l'autre constructeur
        this.humain = false;        // pas un humain
    }

    private int scoreLigne(int[] cases, int coul) { //note ligne colonne ou diagonale pour une couleur
        int nb = 0;             // nb pions de la couleur dans la ligne
        for (int i = 0; i < 4; i++) {
            if (cases[i] == coul) {
                nb = nb + 1;
            } else if (cases[i] != 0) {
                return 0;          // pion d'une autre couleur donc ligne bloquée
            }
        }
        return (nb + 1) * (nb + 1); // +1 car on va ajouter un pion
    }

    private int scoreCase(int l, int c, int coul) { //on additionne les scores de toutes les lignes qui passent par la case
        int score = 0;
        score = score + scoreLigne(grille[l], coul); // la ligne
        int[] colonne = {grille[0][c], grille[1][c], grille[2][c], grille[3][c]};
        score = score + scoreLigne(colonne, coul); // la colonne
        if (l == c) {      // diagonale \          
            int[] diag1 = {grille[0][0], grille[1][1], grille[2][2], grille[3][3]};
            score = score + scoreLigne(diag1, coul);
        }
        if (l + c == 3) {           // diagonale /
            int[] diag2 = {grille[0][3], grille[1][2], grille[2][1], grille[3][0]};
            score = score + scoreLigne(diag2, coul);
        }
        return score;
    }

    private int meilleurScore(int coul) { //cherche meilleur score qu'on peut obtenir avec une couleur sur cases vides
        int meilleur = 0;
        for (int l = 0; l < 4; l++) {
            for (int c = 0; c < 4; c++) {
                if (grille[l][c] == 0) {     //que les cases vides
                    int s = scoreCase(l, c, coul);
                    if (s > meilleur) {
                        meilleur = s;
                    }
                }
            }
        }
        return meilleur;
    }

    public int choixCouleurIA(int[] tabCoul, Joueur adv) {  //ordinateur choisit une des 2 couleurs
        System.out.println("Tirage au sort de deux pions: " + tabCoul[0] + " et " + tabCoul[1]);
        // valeur de chaque choix donc ce que ça m'apporte - ce que l'autre pion apporte à l'adversaire
        int valeur0 = this.meilleurScore(tabCoul[0]) - adv.meilleurScore(tabCoul[1]);
        int valeur1 = this.meilleurScore(tabCoul[1]) - adv.meilleurScore(tabCoul[0]);
        int choix;
        // on garde la 1ere couleur sauf si 2e est strictement meilleure
        if (valeur1 > valeur0) {
            choix = tabCoul[1];
        } else {
            choix = tabCoul[0];
        }
        System.out.println(pseudo + " choisit le pion " + choix);
        return choix;
    }

    public int[] placeCouleurIA(int coul) { //ordinateur place pion sur meilleure case de sa grille
        int meilleurL = 0;           // ligne meilleure case trouvée
        int meilleurC = 0;           // colonne meilleure case trouvée
        int meilleurS = -1;          // -1 pour que première case vide soit toujours retenue
        // on note chaque case vide et on garde la meilleure
        for (int l = 0; l < 4; l++) {
            for (int c = 0; c < 4; c++) {
                if (grille[l][c] == 0) {
                    int s = scoreCase(l, c, coul);
                    if (s > meilleurS) {     // on garde la case que si elle est strictement meilleure
                        meilleurS = s;
                        meilleurL = l;
                        meilleurC = c;
                    }
                }
            }
        }
        grille[meilleurL][meilleurC] = coul; // on place le pion
        nbreVides = nbreVides - 1;
        System.out.println(pseudo + " place le pion " + coul + " en case (" + (meilleurL + 1) + "," + (meilleurC + 1) + ")");
        this.afficher();         // pour que l'utilisateur voie la grille de l'ordinateur
        int[] coord = {meilleurL, meilleurC};
        return coord;
    }

    public void tourJeuIA(Joueur adv) { //tour de jeu quand ordinateur joue
        System.out.println("");
        // tirage au sort des 2 couleurs
        int[] tabCoul = new int[2];
        tabCoul[0] = gen.nextInt(rouge, bleue + 1);
        tabCoul[1] = gen.nextInt(rouge, bleue + 1);

        // 1er joueur choisit son pion (humain ou ordinateur)
        int choix;
        if (this.humain) {
            this.afficher();
            choix = this.choixCouleur(tabCoul);
        } else {
            choix = this.choixCouleurIA(tabCoul, adv);
        }
        int autre;          // couleur qui reste pour adversaire
        if (choix == tabCoul[0]) {
            autre = tabCoul[1];
        } else {
            autre = tabCoul[0];
        }

        //1er joueur place son pion et on vérifie alignement
        int[] coord;
        if (this.humain) {
            coord = this.placeCouleur(choix);
        } else {
            coord = this.placeCouleurIA(choix);
        }
        if (this.verifAligne(coord)) {
            this.videGrille();
        }

        // adversaire place le pion restant
        int[] coord2;
        if (adv.humain) {
            adv.afficher();
            System.out.println(adv.pseudo + ", tu dois placer le pion " + autre);
            coord2 = adv.placeCouleur(autre);
        } else {
            coord2 = adv.placeCouleurIA(autre);
        }
        if (adv.verifAligne(coord2)) {
            adv.videGrille();
        }
    }
}//classe