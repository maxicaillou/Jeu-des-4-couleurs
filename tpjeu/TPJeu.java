/*
Groupe CB
Gravier Maximilien
Tchiboukdjian Carla
TP: Jeu des 4 couleurs
06/11/2026
*/
package tpjeu;

import java.util.Scanner;
import java.util.Random;

/**
 * @author jerom
 */
public class TPJeu {

    //main principal : crée les joueurs et fait jouer la partie entière
    public static void main(String[] args) {
        Scanner sc;             
        String pseudo1;         //pseudo du joueur 1
        String pseudo2;         //pseudo du joueur 2
        sc = new Scanner(System.in);

        // choix de l'adversaire (humain ou ordi)
        System.out.println("Veux-tu jouer contre l'ordinateur ? (1 = oui, 0 = non)");
        int contreOrdi = sc.nextInt(); 
        while (contreOrdi != 0 && contreOrdi != 1) {   // vérification + demande jusqu'à ce que réponse soit 1 ou 0
            System.out.println("ERREUR, tape 1 (oui) ou 0 (non)");
            contreOrdi = sc.nextInt();
        }
        sc.nextLine();          // on vide la fin de la ligne après nextInt

        // création des joueurs
        System.out.println("Quel est votre pseudo joueur 1 ?");
        pseudo1 = sc.nextLine();
        Joueur j1 = new Joueur(pseudo1);

        // joueur 2 soit humain soit ordinateur
        Joueur j2;
        if (contreOrdi == 1) {
            pseudo2 = "ordinateur";
            j2 = new Joueur();                      // constructeur de l'ordinateur
        } else {
            System.out.println("Quel est votre pseudo joueur 2 ?");
            pseudo2 = sc.nextLine();
            j2 = new Joueur(pseudo2);
        }

        // affichage des grilles de départ
        j1.afficher();
        j2.afficher();

        // déroulée de partie
        Joueur vainqueur = null; // variable qui contiendra le gagnant donc null tant que partie continue
        boolean tourDeJ1 = true; // true = j1 commence le tour, false = j2 commence le tour
        while (vainqueur == null) {
            if (tourDeJ1) {
                // j1 choisit en premier et j2 place pion restant
                if (contreOrdi == 1) {
                    j1.tourJeuIA(j2);       // version avec ordinateur
                } else {
                    j1.tourJeu(j2);         // version deux humains
                }
            } else {
                // inverse les rôles
                if (contreOrdi == 1) {
                    j2.tourJeuIA(j1);       
                } else {
                    j2.tourJeu(j1);
                }
            }
            tourDeJ1 = !tourDeJ1;  //au tour suivant autre qui commence
            vainqueur = j1.desigVainq(j2); // fin de tour on vérifie si partie terminée
        }

        //fin de la partie
        System.out.println("Partie terminée !");
        if (vainqueur == j1) {
            System.out.println("Le vainqueur est " + pseudo1);
        } else {
            System.out.println("Le vainqueur est " + pseudo2);
        }
        
        //on affiche de nouveau les grilles et les médailles obtenues
        j1.afficher();
        j2.afficher();
    }

    //version partie 1 avec un seul joueur et tout dans une méthode
    public static void seance1(String[] args) {

        Scanner sc;             
        String pseudo1;         //pseudo joueur 1
        String pseudo2;
        int[][] grille1;      //grille du joueur    
        grille1 = new int[4][4];

        Boolean medRouge;      //indique si joueur a déjà remporté med rouge ou non
        final int rouge = 1;
        Boolean medVerte;
        final int verte = 2;
        Boolean medJaune;
        final int jaune = 3;
        Boolean medBleue;
        final int bleue = 4;
        int nbreVides;         //indique nb cases vides de sa grille

        // saisie des pseudos
        sc = new Scanner(System.in);
        System.out.println("Quel est votre pseudo joueur 1 ?");
        pseudo1 = sc.nextLine();
        System.out.println("Quel est votre pseudo joueur 2 ?");
        pseudo2 = sc.nextLine();

        // affichage grille vide
        System.out.println("    1    2    3    4");
        for (int i = 0; i < grille1.length; i++) {
            System.out.print(i + 1 + " ");
            for (int j = 0; j < grille1[i].length; j++) {
                System.out.print("|_" + grille1[i][j] + "_|");
            }
            System.out.println();
        }

        // tirage au sort des deux couleurs
        Random gen;
        gen = new Random();
        int n;
        System.out.println("");
        n = gen.nextInt(rouge, bleue + 1);
        System.out.println();
        int m = gen.nextInt(rouge, bleue + 1);
        System.out.println("Tirage au sort de deux pions: " + m + " et " + n);
        System.out.println("(Pour rappel rouge=1,vert=2,jaune=3,bleue=4)");

        // choix du pion avec vérification
        System.out.println(pseudo1 + ", quel pion choisis-tu ?");
        int pion1 = sc.nextInt();
        while (pion1 != n && pion1 != m) {
            System.out.println("ERREUR" + pseudo1 + ", quel pion choisis-tu ?");
            pion1 = sc.nextInt();
        }

        // choix de la ligne
        System.out.println(pseudo1 + ", quelle ligne choisis-tu ?");
        int ligne1 = sc.nextInt();
        while (ligne1 != 1 && ligne1 != 2 && ligne1 != 3 && ligne1 != 4) {
            System.out.println("ERREUR" + pseudo1 + ", quel ligne choisis-tu ?");
            ligne1 = sc.nextInt();
        }

        // choix de la colonne
        System.out.println(pseudo1 + ", quelle colonne choisis-tu ?");
        int colonne1;
        colonne1 = sc.nextInt();
        while (colonne1 != 1 && colonne1 != 2 && colonne1 != 3 && colonne1 != 4) {
            System.out.println("ERREUR" + pseudo1 + ", quel colonne choisis-tu ?");
            colonne1 = sc.nextInt();
        }

        // on pose le pion avec -1 car le tableau commence à 0
        grille1[ligne1 - 1][colonne1 - 1] = pion1;

        // initialisation avant la boucle de jeu
        medRouge = false;
        medVerte = false;
        medJaune = false;
        medBleue = false;
        nbreVides = 15;          // 16 cases - 1 pion déjà posé
        boolean fini = false;    // passe à true quand la partie s'arrête

        // boucle de jeu
        while (!fini) {

            int l = ligne1 - 1;      // ligne dernier pion dans tableau (0 à 3)
            int c = colonne1 - 1;    // colonne dernier pion dans tableau (0 à 3)
            boolean aligne = false;

            // vérification d'un alignement avec le dernier pion posé
            if (grille1[l][0] == pion1 && grille1[l][1] == pion1 && grille1[l][2] == pion1 && grille1[l][3] == pion1) { //ligne
                aligne = true;
            }

            if (grille1[0][c] == pion1 && grille1[1][c] == pion1 && grille1[2][c] == pion1 && grille1[3][c] == pion1) { //colonne
                aligne = true;
            }

            if (l == c && grille1[0][0] == pion1 && grille1[1][1] == pion1 && grille1[2][2] == pion1 && grille1[3][3] == pion1) { //diagonale comme ça: \
                aligne = true;
            }

            if (l + c == 3 && grille1[0][3] == pion1 && grille1[1][2] == pion1 && grille1[2][1] == pion1 && grille1[3][0] == pion1) { //diagonale comme ça: /
                aligne = true;
            }

            // s'il y a alignement : médaille de la couleur et on vide la grille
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
                System.out.println("Bravo " + pseudo1 + ", alignement de 4 ! Medaille remportee.");
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {
                        grille1[i][j] = 0;
                    }
                }
                nbreVides = 16;
            }

            // victoire, défaite ou on continue
            if (medRouge && medVerte && medJaune && medBleue) {
                System.out.println("Victoire ! Tu as les 4 médailles !");
                fini = true;
            } else if (nbreVides == 0) {
                System.out.println("Grille pleine : tu as perdu.");
                fini = true;
            } else {

                // nouveau tour avec affichage de la grille
                System.out.println("    1    2    3    4");
                for (int i = 0; i < grille1.length; i++) {
                    System.out.print(i + 1 + " ");
                    for (int j = 0; j < grille1[i].length; j++) {
                        System.out.print("|_" + grille1[i][j] + "_|");
                    }
                    System.out.println();
                }

                // tirage au sort des 2 couleurs
                int n2 = gen.nextInt(rouge, bleue + 1);
                int m2 = gen.nextInt(rouge, bleue + 1);
                System.out.println("Tirage au sort de deux pions : " + m2 + " et " + n2);

                // choix pion
                System.out.println(pseudo1 + ", quel pion choisis-tu ?");
                int pion2 = sc.nextInt();
                while (pion2 != n2 && pion2 != m2) {
                    System.out.println("ERREUR " + pseudo1 + ", quel pion choisis-tu ?");
                    pion2 = sc.nextInt();
                }

                // choix ligne
                System.out.println(pseudo1 + ", quelle ligne choisis-tu ?");
                int ligne2 = sc.nextInt();
                while (ligne2 != 1 && ligne2 != 2 && ligne2 != 3 && ligne2 != 4) {
                    System.out.println("ERREUR " + pseudo1 + ", quelle ligne choisis-tu ?");
                    ligne2 = sc.nextInt();
                }

                // choix colonne
                System.out.println(pseudo1 + ", quelle colonne choisis-tu ?");
                int colonne2 = sc.nextInt();
                while (colonne2 != 1 && colonne2 != 2 && colonne2 != 3 && colonne2 != 4) {
                    System.out.println("ERREUR " + pseudo1 + ", quelle colonne choisis-tu ?");
                    colonne2 = sc.nextInt();
                }

                // si case déjà occupée on redemande ligne et colonne
                while (grille1[ligne2 - 1][colonne2 - 1] != 0) {
                    System.out.println("ERREUR case deja occupee, " + pseudo1 + ", choisis une autre case.");
                    System.out.println(pseudo1 + ", quelle ligne choisis-tu ?");
                    ligne2 = sc.nextInt();
                    while (ligne2 != 1 && ligne2 != 2 && ligne2 != 3 && ligne2 != 4) {
                        System.out.println("ERREUR " + pseudo1 + ", quelle ligne choisis-tu ?");
                        ligne2 = sc.nextInt();
                    }
                    System.out.println(pseudo1 + ", quelle colonne choisis-tu ?");
                    colonne2 = sc.nextInt();
                    while (colonne2 != 1 && colonne2 != 2 && colonne2 != 3 && colonne2 != 4) {
                        System.out.println("ERREUR " + pseudo1 + ", quelle colonne choisis-tu ?");
                        colonne2 = sc.nextInt();
                    }
                }

                // on pose le pion et on retire une case vide
                grille1[ligne2 - 1][colonne2 - 1] = pion2;
                nbreVides = nbreVides - 1;

                // on recopie dans les variables que le début de la boucle
                // utilise pour vérifier l'alignement
                pion1 = pion2;
                ligne1 = ligne2;
                colonne1 = colonne2;
            }
        }//while
    }//seance1
}//classe