package Modele;

import java.util.List;

/**
 * Implémentation d'une stratégie naïve pour l'intelligence artificielle (IA) dans les jeux Awalé ou Othello.
 * Cette stratégie choisit un coup de manière aléatoire parmi les coups possibles, sans évaluation approfondie
 * du plateau, offrant une approche simple et rapide pour simuler un adversaire de niveau débutant.
 */
public class StrategieNaive implements StrategieIA {

    /**
     * Sélectionne un coup aléatoire parmi une liste de coups possibles.
     * Cette méthode utilise un générateur de nombres aléatoires pour choisir un coup sans tenir compte
     * de la valeur stratégique des positions sur le plateau.
     *
     * @param l Liste des coups possibles, chaque coup étant représenté par une liste de coordonnées [ligne, colonne].
     * @param p Le plateau de jeu actuel (instance de PlateauAwale ou PlateauOthello), non utilisé dans cette stratégie.
     * @return Un tableau de deux entiers représentant les coordonnées [ligne, colonne] du coup choisi aléatoirement.
     */
    public int[] strategie(List<List<Integer>> l, Plateau p) {
        int r = (int) (Math.random() * l.size()); // Correction : Math.random() * l.size() pour inclure tous les indices
        int ligne = l.get(r).get(0);
        int colone = l.get(r).get(1);
        int[] n = new int[2];
        n[0] = ligne;
        n[1] = colone;
        return n;
    }

    /**
     * Retourne une représentation textuelle du coup joué par l'IA.
     * Convertit les coordonnées en une notation lisible pour l'utilisateur, adaptée au format d'Othello
     * (ex. "IA a joué 4 D"), bien que cela puisse être utilisé pour Awalé avec une adaptation.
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