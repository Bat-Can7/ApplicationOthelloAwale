package Modele;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente le plateau de jeu pour le jeu Awalé.
 * Cette classe gère l'état du jeu, les greniers des joueurs, la logique des coups,
 * et la règle de la famine.
 */
public class PlateauAwale implements Plateau {

    /** Score du joueur 1 (Noir). */
    private int grenierJ1 = 0;

    /** Score du joueur 2 (Blanc). */
    private int grenierJ2 = 0;

    /** Plateau de jeu composé de 2 lignes (joueurs) et 6 colonnes (cases). */
    private int[][] plateau = new int[2][6];

    /**
     * Initialise le plateau avec 4 graines dans chaque case.
     */
    public PlateauAwale() {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 6; j++) {
                plateau[i][j] = 4;
            }
        }
    }

    /**
     * Retourne le nombre total de pions du joueur spécifié.
     *
     * @param couleur 'N' pour le joueur 1 (Noir), 'B' pour le joueur 2 (Blanc)
     * @return Le nombre total de pions dans le camp du joueur
     */
    public int getNombreDePions(char couleur) {
        if (couleur == 'N') {
            if (grenierJ1 < 25 && grenierJ2 < 25) {
                for (int i = 0; i < 6; i++) {
                    grenierJ1 += plateau[1][i];
                }
            }
            return grenierJ1;
        } else {
            if (grenierJ1 < 25 && grenierJ2 < 25) {
                for (int i = 0; i < 6; i++) {
                    grenierJ2 += plateau[0][i];
                }
            }
            return grenierJ2;
        }
    }

    /**
     * Vérifie si l'un des greniers a atteint ou dépassé 25 graines, ce qui signifie la fin de la partie.
     *
     * @return true si un grenier a >= 25 graines, false sinon
     */
    public boolean estPlein() {
        return (grenierJ1 >= 25 || grenierJ2 >= 25);
    }

    /**
     * Retourne un caractère représentant une case selon ses coordonnées.
     *
     * @param ligne ligne de la case
     * @param colone colonne de la case
     * @return 'F' si la case est invalide (ligne ou colonne == 20), 'o' sinon
     */
    public char getCase(int ligne, int colone) {
        if (ligne == 20 || colone == 20) {
            return 'F';
        } else {
            return 'o';
        }
    }

    /**
     * Vérifie si une liste de coups est vide et lance une exception si c'est le cas.
     *
     * @param l Liste des coups possibles
     * @throws RuntimeException si la liste est vide
     */
    public void coupPossible(List<List<Integer>> l) {
        if (l.isEmpty()) {
            throw new RuntimeException("Le coup ne respecte pas les conditions de jeu");
        }
    }

    /**
     * Retourne le résultat d'une opération logique AND entre deux booléens.
     *
     * @param b1 Premier booléen
     * @param b2 Deuxième booléen
     * @return Le résultat de b1 && b2
     */
    public boolean operatorJeu(boolean b1, boolean b2) {
        return b1 && b2;
    }

    /**
     * Retourne la liste des coups possibles pour la machine.
     * Cette méthode est laissée vide pour l'instant.
     *
     * @param couleur couleur du joueur ('N' ou 'B')
     * @return Une liste vide
     */
    public List<List<Integer>> getListCoupMachine(char couleur) {
        return List.of();
    }

    /**
     * Calcule les coordonnées des cases affectées par un coup, selon la direction et la couleur du joueur.
     *
     * @param l Ligne de départ
     * @param c Colonne de départ
     * @param couleurJoueurCC Couleur du joueur courant
     * @return Liste des cases affectées par le coup
     */
    public List<List<Integer>> encadrer(int l, int c, char couleurJoueurCC) {
        List<List<Integer>> li = new ArrayList<>();
        char couleur = couleurJoueurCC;
        int co = c;
        int lig = l;
        int taille = plateau[l][c];
        while (taille > 0) {
            if (couleur == 'B') {
                co--;
                if (l != lig || co != c) {
                    if (co < 0) {
                        couleur = 'N';
                        lig = 1;
                        co = 0;
                    }
                    li.add(List.of(lig, co));
                    taille--;
                }
            } else {
                co++;
                if (l != lig || co != c) {
                    if (co > 5) {
                        couleur = 'B';
                        lig = 0;
                        co = 5;
                    }
                    li.add(List.of(lig, co));
                    taille--;
                }
            }
        }
        return li;
    }

    /**
     * Vérifie si le joueur courant peut effectuer un coup valide.
     *
     * @param couleurJoueurCC Couleur du joueur courant
     * @return true si un coup est possible, false sinon
     */
    public boolean PossibiliteDeJouer(char couleurJoueurCC) {
        boolean possibilite = false;

        if (couleurJoueurCC == 'N') {
            for (int i = 0; i < 6; i++) {
                if (plateau[1][i] != 0 && (testeFamine(1, i, couleurJoueurCC, encadrer(1, i, couleurJoueurCC)))) {
                    possibilite = true;
                }
            }
        } else {
            for (int i = 0; i < 6; i++) {
                if (plateau[0][i] != 0 && (testeFamine(0, i, couleurJoueurCC, encadrer(0, i, couleurJoueurCC)))) {
                    possibilite = true;
                }
            }
        }
        return possibilite;
    }

    /**
     * Retourne la taille du plateau (toujours 0 ici, car cette méthode est spécifique à un autre jeu).
     *
     * @return 0
     */
    public int getTaille() {
        return 0;
    }

    /**
     * Applique un coup sur le plateau, redistribue les graines et effectue les captures
     * en vérifiant la règle de famine.
     *
     * @param n Ligne de départ
     * @param t Colonne de départ
     * @param couleurJoueurCC Couleur du joueur courant
     * @param l Liste des cases affectées par le coup
     * @throws RuntimeException Si le coup entraîne une famine
     */
    public void appliquerCouSurPlateau(int n, int t, char couleurJoueurCC, List<List<Integer>> l) {
        if (!(testeFamine(n, t, couleurJoueurCC, l))) {
            throw new RuntimeException("Regle de la famine: vous ne pouvez pas affamer votre adversaire");
        } else {
            int li = 0;
            int co = 0;
            plateau[n][t] = 0;
            for (List<Integer> coord : l) {
                li = coord.get(0);
                co = coord.get(1);
                plateau[li][co] = plateau[li][co] + 1;
            }
            if ((plateau[li][co] == 3) || (plateau[li][co] == 2) && (li == 1 && couleurJoueurCC == 'B') || (li == 0 && couleurJoueurCC == 'N')) {
                boolean b = true;
                while ((plateau[li][co] == 3) || (plateau[li][co] == 2) && b) {
                    if (couleurJoueurCC == 'N') {
                        grenierJ1 += plateau[li][co];
                        plateau[li][co] = 0;
                        if (co == 5) {
                            b = false;
                        } else {
                            co++;
                        }
                    } else {
                        grenierJ2 += plateau[li][co];
                        plateau[li][co] = 0;
                        if (co == 0) {
                            b = false;
                        } else {
                            co--;
                        }
                    }
                }
            }
        }
    }

    /**
     * Retourne l'état actuel du plateau sous forme de chaîne de caractères.
     *
     * @return Représentation textuelle du plateau et des greniers
     */
    public String getEtatPlateau() {
        String s = "GrenierJ2    A  B  C  D  E  F  GrenierJ1\n";
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                if (grenierJ2 > 9) {
                    s += "|   " + grenierJ2 + "  |";
                } else {
                    s += "|   " + grenierJ2 + "   |";
                }
            } else {
                s += "|       |";
            }
            s += " " + String.valueOf(i + 1) + " |";
            for (int j = 0; j < 6; j++) {
                s += plateau[i][j];
                if (plateau[i][j] > 9) {
                    s += "|";
                } else {
                    s += " |";
                }
            }

            if (i == 1) {
                if (grenierJ1 > 9) {
                    s += "   " + grenierJ1 + "  |";
                } else {
                    s += "   " + grenierJ1 + "   |";
                }
            } else {
                s += "       |";
            }
            s += "\n";
        }
        return s;
    }

    /**
     * Crée une copie du plateau actuel.
     *
     * @return Une nouvelle instance du PlateauAwale identique à l’actuel
     */
    public PlateauAwale copierPlateauAwale() {
        PlateauAwale copie = new PlateauAwale();
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 6; j++) {
                copie.plateau[i][j] = this.plateau[i][j];
            }
        }
        return copie;
    }

    /**
     * Méthode de l'interface Plateau. Retourne null pour Awalé.
     *
     * @return null (inutilisé dans Awalé)
     */
    @Override
    public PlateauOthello copierPlateau() {
        return null;
    }

    /**
     * Évalue une case du plateau (non utilisé ici).
     *
     * @param l Ligne de la case
     * @param c Colonne de la case
     * @return Toujours 0
     */
    @Override
    public int evaluate(int l, int c) {
        return 0;
    }

    /**
     * Définit la valeur d'une case.
     *
     * @param ligne Ligne de la case
     * @param colonne Colonne de la case
     * @param valeur Nouvelle valeur à attribuer à la case
     */
    public void setCase(int ligne, int colonne, int valeur) {
        plateau[ligne][colonne] = valeur;
    }

    /**
     * Récupère la valeur d'une case donnée.
     *
     * @param l Ligne de la case
     * @param c Colonne de la case
     * @return La valeur de la case
     */
    public int prendreValeur(int l, int c) {
        return plateau[l][c];
    }

    /**
     * Vérifie si un coup entraîne une famine (empêche l'adversaire de jouer).
     *
     * @param n Ligne de départ
     * @param t Colonne de départ
     * @param couleurJoueurCC Couleur du joueur
     * @param l Liste des cases affectées par le coup
     * @return true si le coup ne provoque pas de famine, false sinon
     */
    public boolean testeFamine(int n, int t, char couleurJoueurCC, List<List<Integer>> l) {
        PlateauAwale p = copierPlateauAwale();
        int lt = 0;
        int ct = 0;
        p.setCase(n, t, 0);
        for (List<Integer> coordt : l) {
            lt = coordt.get(0);
            ct = coordt.get(1);
            p.setCase(lt, ct, (p.prendreValeur(lt, ct)) + 1);
        }
        if ((p.prendreValeur(lt, ct) == 3) || (p.prendreValeur(lt, ct) == 2) && (lt == 1 && couleurJoueurCC == 'B') || (lt == 0 && couleurJoueurCC == 'N')) {
            boolean b = true;
            while ((p.prendreValeur(lt, ct) == 3) || (p.prendreValeur(lt, ct) == 2) && b) {
                if (couleurJoueurCC == 'N') {
                    p.setCase(lt, ct, 0);
                    if (ct == 5) {
                        b = false;
                    } else {
                        ct++;
                    }
                } else {
                    p.setCase(lt, ct, 0);
                    if (ct == 0) {
                        b = false;
                    } else {
                        ct--;
                    }
                }
            }
        }
        char couleurt = couleurJoueurCC;
        if (couleurJoueurCC == 'N') {
            couleurt = 'B';
        } else {
            couleurt = 'N';
        }
        boolean possibilite = false;
        if (couleurt == 'N') {
            for (int i = 0; i < 6; i++) {
                if (p.prendreValeur(1, i) != 0) {
                    possibilite = true;
                }
            }
        } else {
            for (int i = 0; i < 6; i++) {
                if (p.prendreValeur(0, i) != 0) {
                    possibilite = true;
                }
            }
        }

        return possibilite;
    }
}
