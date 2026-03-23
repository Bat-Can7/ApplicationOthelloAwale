package Modele;

import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation d'une stratégie experte pour l'intelligence artificielle (IA) dans le jeu Othello.
 * Cette stratégie utilise l'algorithme MinMax avec une profondeur limitée pour évaluer les coups possibles
 * et choisir le meilleur coup en fonction d'une évaluation stratégique.
 */
public class StrategieExpert implements StrategieIA {

    /**
     * Détermine le meilleur coup à jouer parmi une liste de coups possibles en utilisant l'algorithme MinMax.
     *
     * @param l Liste des coups possibles, chaque coup étant représenté par une liste de coordonnées [ligne, colonne].
     * @param p Le plateau de jeu actuel (doit être une instance de PlateauOthello).
     * @return Un tableau de deux entiers représentant les coordonnées [ligne, colonne] du coup choisi.
     */
    public int[] strategie(List<List<Integer>> l, Plateau p) {
        int[] coupjouer = new int[2];
        if (l.size() != 1) {
            int profondeur = 8;
            char couleur = 'B';
            Noeud[] traitement = new Noeud[l.size()];
            int i = 0;
            for (List<Integer> coup : l) {
                traitement[i] = new Noeud(coup.get(0), coup.get(1), new ArrayList<>());
                creerArbre(traitement[i], profondeur - 1, p, 'B');
                traitement[i].setValue(minMax(traitement[i], 'B', profondeur - 1));
                i++;
            }

            int evalMax = 0;
            for (int o = 0; o < l.size(); o++) {
                int eval = traitement[o].getValue();
                evalMax = Math.max(evalMax, eval);
            }
            for (int h = 0; h < l.size(); h++) {
                if (traitement[h].getValue() == evalMax) {
                    coupjouer[0] = traitement[h].getLigne();
                    coupjouer[1] = traitement[h].getColonne();
                }
            }
        } else {
            List<Integer> coord = l.get(0);
            coupjouer[0] = coord.get(0);
            coupjouer[1] = coord.get(1);
        }
        return coupjouer;
    }

    /**
     * Construit un arbre de jeu récursivement à partir d'un nœud donné jusqu'à une profondeur spécifiée.
     * Chaque nœud représente un coup possible, et ses enfants représentent les coups possibles suivants.
     *
     * @param noeud Le nœud racine à partir duquel l'arbre est construit.
     * @param prof La profondeur restante dans l'arbre (décrémentée à chaque niveau).
     * @param p Le plateau de jeu actuel (doit être une instance de PlateauOthello).
     * @param couleur La couleur du joueur courant ('B' pour Blanc, 'N' pour Noir).
     */
    public void creerArbre(Noeud noeud, int prof, Plateau p, char couleur) {
        PlateauOthello plat = p.copierPlateau();
        plat.appliquerCouSurPlateau(noeud.getLigne(), noeud.getColonne(), couleur, plat.encadrer(noeud.getLigne(), noeud.getColonne(), couleur));
        if (prof == 0) {
            noeud.setValue(p.evaluate(noeud.getLigne(), noeud.getColonne()));
        } else {
            char c = changerCouleur(couleur);
            List<List<Integer>> l = plat.getListCoupMachine(c);
            for (List<Integer> cor : l) {
                Noeud ne = new Noeud(cor.get(0), cor.get(1), new ArrayList<>());
                noeud.addN(ne);
                creerArbre(ne, prof - 1, plat, c);
            }
        }
    }

    /**
     * Implémente l'algorithme MinMax pour évaluer un nœud dans l'arbre de jeu.
     * Si le joueur est 'B' (maximisant), choisit la valeur maximale parmi les enfants.
     * Si le joueur est 'N' (minimisant), choisit la valeur minimale.
     *
     * @param noeud Le nœud à évaluer.
     * @param couleur La couleur du joueur courant ('B' pour maximiser, 'N' pour minimiser).
     * @param prof La profondeur restante dans l'arbre.
     * @return La valeur évaluée du nœud selon l'algorithme MinMax.
     */
    public int minMax(Noeud noeud, char couleur, int prof) {
        if (noeud.getNoeuds().isEmpty()) {
            return noeud.getValue();
        } else {
            if (couleur == 'B') {
                couleur = 'N';
                int evalMax = 0;
                for (Noeud enfant : noeud.getNoeuds()) {
                    int eval = minMax(enfant, couleur, prof - 1);
                    evalMax = Math.max(evalMax, eval);
                }
                noeud.setValue(evalMax);
                return evalMax;
            } else {
                couleur = 'B';
                int evalMin = 99;
                for (Noeud enfant : noeud.getNoeuds()) {
                    int eval = minMax(enfant, couleur, prof - 1);
                    evalMin = Math.min(evalMin, eval);
                }
                noeud.setValue(evalMin);
                return evalMin;
            }
        }
    }

    /**
     * Affiche les informations d'un nœud à des fins de débogage.
     * Inclut les coordonnées, la valeur et le nombre d'enfants du nœud.
     *
     * @param n Le nœud à afficher.
     */
    public void affN(Noeud n) {
        System.out.println("noeud coord : " + n.getLigne() + ";" + n.getColonne() + "; valeur :" + n.getValue() + "; nombre enfant :" + n.getNoeuds().size());
    }

    /**
     * Change la couleur du joueur courant pour passer au joueur adverse.
     *
     * @param couleur La couleur actuelle ('B' ou 'N').
     * @return La couleur adverse ('N' si entrée est 'B', 'B' si entrée est 'N').
     */
    public char changerCouleur(char couleur) {
        if (couleur == 'B') {
            return 'N';
        }
        return 'B';
    }

    /**
     * Retourne une représentation textuelle du coup joué par l'IA.
     * Convertit les coordonnées en une notation lisible (ex. "IA a joué 4 D").
     *
     * @param l La ligne du coup joué (index basé sur 0, incrémenté de 1 pour l'affichage).
     * @param c La colonne du coup joué (convertie en lettre A-H).
     * @return Une chaîne de caractères décrivant le coup joué.
     */
    public String afficherStrategie(int l, int c) {
        String x = "ABCDEFGH";
        l++;
        return "IA a joué " + l + " " + x.charAt(c);
    }
}