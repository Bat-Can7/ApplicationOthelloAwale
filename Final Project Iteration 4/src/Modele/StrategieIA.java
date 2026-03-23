package Modele;

import java.util.List;

/**
 * Interface définissant les comportements d'une stratégie pour une intelligence artificielle (IA)
 * dans les jeux Awalé ou Othello. Les implémentations de cette interface doivent fournir une logique
 * pour choisir un coup parmi les coups possibles et une méthode pour afficher ce coup.
 */
public interface StrategieIA {

    /**
     * Détermine le meilleur coup à jouer parmi une liste de coups possibles en fonction d'une stratégie donnée.
     * Cette méthode est utilisée par l'IA pour sélectionner un coup optimal en évaluant l'état du plateau.
     *
     * @param l Liste des coups possibles, chaque coup étant représenté par une liste de coordonnées [ligne, colonne].
     * @param p Le plateau de jeu actuel, qui peut être une instance de PlateauAwale ou PlateauOthello.
     * @return Un tableau de deux entiers représentant les coordonnées [ligne, colonne] du coup choisi.
     */
    int[] strategie(List<List<Integer>> l, Plateau p);

    /**
     * Retourne une représentation textuelle du coup joué par l'IA.
     * Permet d'afficher le coup sous une forme lisible pour l'utilisateur.
     *
     * @param l La ligne du coup joué (index basé sur 0, généralement incrémenté pour l'affichage).
     * @param c La colonne du coup joué (peut être convertie en lettre ou autre notation selon le jeu).
     * @return Une chaîne de caractères décrivant le coup joué (ex. "IA a joué 4 D" pour Othello).
     */
    String afficherStrategie(int l, int c);
}