package Modele;

import java.util.List;

/**
 * Interface définissant les fonctionnalités communes à un plateau de jeu pour Awalé et Othello.
 * Cette interface fournit les méthodes nécessaires pour gérer l'état du plateau, les coups des joueurs,
 * et les règles spécifiques à chaque jeu.
 */
public interface Plateau {

    /**
     * Retourne le nombre total de pions ou graines appartenant à un joueur donné.
     *
     * @param couleur La couleur du joueur ('N' pour Noir, 'B' pour Blanc).
     * @return Le nombre total de pions ou graines du joueur spécifié.
     */
    int getNombreDePions(char couleur);

    /**
     * Effectue une opération logique entre deux conditions de jeu, selon les règles spécifiques du jeu.
     * Pour Awalé, il s'agit d'une opération ET (&&), pour Othello, une opération OU (||).
     *
     * @param b1 Première condition booléenne.
     * @param b2 Deuxième condition booléenne.
     * @return Le résultat de l'opération logique (b1 && b2 pour Awalé, b1 || b2 pour Othello).
     */
    boolean operatorJeu(boolean b1, boolean b2);

    /**
     * Vérifie si le plateau est dans un état de fin de partie.
     * Pour Awalé, cela signifie qu'un grenier a atteint ou dépassé 25 graines.
     * Pour Othello, cela signifie que toutes les cases sont occupées.
     *
     * @return true si le plateau est plein ou la partie terminée, false sinon.
     */
    boolean estPlein();

    /**
     * Retourne le contenu d'une case spécifique sur le plateau.
     *
     * @param ligne La ligne de la case (index basé sur 0).
     * @param colone La colonne de la case (index basé sur 0).
     * @return Un caractère représentant l'état de la case ('N', 'B', '.', 'F' pour invalide, ou 'o' selon le jeu).
     */
    char getCase(int ligne, int colone);

    /**
     * Vérifie si une liste de coups possibles est valide, et lance une exception si elle est vide.
     *
     * @param l Liste des coups possibles sous forme de coordonnées.
     * @throws RuntimeException Si aucun coup n'est possible dans la liste.
     */
    void coupPossible(List<List<Integer>> l);

    /**
     * Retourne la liste des coups possibles pour une intelligence artificielle (IA).
     *
     * @param couleur La couleur du joueur IA ('N' pour Noir, 'B' pour Blanc).
     * @return Une liste de listes contenant les coordonnées des coups possibles.
     */
    List<List<Integer>> getListCoupMachine(char couleur);

    /**
     * Calcule les coordonnées des cases affectées par un coup donné, selon les règles du jeu.
     * Pour Awalé, cela représente la distribution des graines.
     * Pour Othello, cela représente les pions à retourner.
     *
     * @param l Ligne de départ du coup.
     * @param c Colonne de départ du coup.
     * @param couleurJoueurCC Couleur du joueur courant ('N' ou 'B').
     * @return Liste des coordonnées des cases affectées par le coup.
     */
    List<List<Integer>> encadrer(int l, int c, char couleurJoueurCC);

    /**
     * Vérifie si le joueur courant a au moins un coup valide à jouer.
     *
     * @param couleurJoueurCC Couleur du joueur courant ('N' pour Noir, 'B' pour Blanc).
     * @return true si un coup est possible, false sinon.
     */
    boolean PossibiliteDeJouer(char couleurJoueurCC);

    /**
     * Retourne la taille du plateau (nombre de lignes ou colonnes).
     * Pour Othello, retourne généralement 8 (ou 4 pour une version réduite).
     * Pour Awalé, retourne 0 car la taille est fixe (2x6) et gérée différemment.
     *
     * @return La taille du plateau.
     */
    int getTaille();

    /**
     * Applique un coup sur le plateau en modifiant son état.
     * Pour Awalé, distribue les graines et effectue les captures.
     * Pour Othello, place un pion et retourne les pions adverses encadrés.
     *
     * @param n Ligne où le coup est joué.
     * @param t Colonne où le coup est joué.
     * @param couleurJoueurCC Couleur du joueur courant ('N' ou 'B').
     * @param l Liste des coordonnées des cases affectées par le coup.
     * @throws RuntimeException Si le coup est invalide ou enfreint les règles (ex. famine en Awalé).
     */
    void appliquerCouSurPlateau(int n, int t, char couleurJoueurCC, List<List<Integer>> l);

    /**
     * Retourne une représentation textuelle de l'état actuel du plateau.
     *
     * @return Une chaîne de caractères décrivant le plateau et ses éléments (pions ou graines).
     */
    String getEtatPlateau();

    /**
     * Crée une copie exacte du plateau actuel.
     * Utilisé principalement pour Othello; retourne null pour Awalé.
     *
     * @return Une nouvelle instance de PlateauOthello identique à l'original, ou null pour Awalé.
     */
    PlateauOthello copierPlateau();

    /**
     * Évalue la valeur stratégique d'une position sur le plateau.
     * Utilisé pour l'IA dans Othello (ex. coins plus précieux), retourne 0 pour Awalé.
     *
     * @param l Ligne de la position à évaluer.
     * @param c Colonne de la position à évaluer.
     * @return Un score représentant la valeur stratégique de la position.
     */
    int evaluate(int l, int c);
}