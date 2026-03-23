package Modele;

import java.util.*;

/**
 * Représente un nœud dans une structure arborescente utilisée pour l'évaluation des coups dans un jeu.
 * Chaque nœud correspond à une position sur le plateau (définie par ses coordonnées ligne et colonne),
 * possède une valeur d'évaluation stratégique, et maintient une liste de nœuds enfants représentant
 * les coups possibles suivants. Cette classe est principalement utilisée dans l'algorithme MinMax pour Othello.
 */
public class Noeud {

    /** Valeur d'évaluation du nœud, initialisée à 0. Représente le score stratégique de la position. */
    int value = 0;

    /** Coordonnée de la ligne du nœud sur le plateau (index basé sur 0). */
    int ligne;

    /** Coordonnée de la colonne du nœud sur le plateau (index basé sur 0). */
    int colonne;

    /** Liste des nœuds enfants, représentant les coups possibles à partir de cette position. */
    List<Noeud> noeuds;

    /**
     * Constructeur d'un nœud.
     * Initialise un nœud avec des coordonnées spécifiques et une liste d'enfants fournie.
     *
     * @param l La coordonnée de la ligne sur le plateau (index basé sur 0).
     * @param c La coordonnée de la colonne sur le plateau (index basé sur 0).
     * @param n La liste initiale des nœuds enfants (peut être vide).
     */
    public Noeud(int l, int c, List<Noeud> n) {
        this.ligne = l;
        this.colonne = c;
        this.noeuds = n;
    }

    /**
     * Ajoute un nœud enfant à la liste des enfants de ce nœud.
     * Utilisé pour construire l'arbre des coups possibles dans l'algorithme MinMax.
     *
     * @param n Le nœud enfant à ajouter à la liste.
     */
    public void addN(Noeud n) {
        noeuds.add(n);
    }

    /**
     * Définit la valeur d'évaluation du nœud.
     * Cette valeur est généralement calculée par l'algorithme MinMax pour refléter l'avantage stratégique.
     *
     * @param value La nouvelle valeur d'évaluation à attribuer au nœud.
     */
    public void setValue(int value) {
        this.value = value;
    }

    /**
     * Retourne la valeur d'évaluation actuelle du nœud.
     *
     * @return La valeur stratégique du nœud.
     */
    public int getValue() {
        return value;
    }

    /**
     * Retourne la coordonnée de la ligne du nœud sur le plateau.
     *
     * @return L'index de la ligne (basé sur 0).
     */
    public int getLigne() {
        return ligne;
    }

    /**
     * Retourne la coordonnée de la colonne du nœud sur le plateau.
     *
     * @return L'index de la colonne (basé sur 0).
     */
    public int getColonne() {
        return colonne;
    }

    /**
     * Retourne la liste des nœuds enfants de ce nœud.
     * Chaque enfant représente un coup possible à partir de la position actuelle.
     *
     * @return La liste des nœuds enfants.
     */
    public List<Noeud> getNoeuds() {
        return noeuds;
    }
}