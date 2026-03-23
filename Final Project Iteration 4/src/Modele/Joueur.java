package Modele;

/**
 * Représente un joueur dans les jeux Awalé ou Othello.
 * Cette classe gère les informations du joueur telles que son nom, sa couleur, son type (humain ou IA),
 * son nombre de victoires, et éventuellement son grenier (pour Awalé, bien que non utilisé ici).
 */
public class Joueur {
    /** Nom du joueur. */
    private String nom;

    /** Couleur du joueur ('N' pour Noir, 'B' pour Blanc). */
    private char couleur;

    /** Type du joueur : true pour humain, false pour IA. */
    private boolean typeJoueur;

    /** Nombre de victoires accumulées par le joueur. */
    private int nbVictoires = 0;

    /** Score du grenier (pour Awalé), initialisé à 0 mais non utilisé dans cette implémentation. */
    private int grenier = 0;

    /**
     * Constructeur d'un joueur.
     * Initialise un joueur avec un nom, une couleur et un identifiant, et le définit par défaut comme humain.
     *
     * @param nom Le nom du joueur.
     * @param couleur La couleur du joueur ('N' pour Noir, 'B' pour Blanc).
     * @param id Un identifiant unique (non utilisé dans cette implémentation mais conservé pour d'éventuelles extensions).
     */
    public Joueur(String nom, char couleur, int id) {
        this.nom = nom;
        this.couleur = couleur;
        this.typeJoueur = true; // Par défaut, le joueur est humain
    }

    /**
     * Retourne le nom du joueur.
     *
     * @return Le nom du joueur.
     */
    public String getNom() {
        return nom;
    }

    /*
     * Retourne l'identifiant du joueur.
     * Note : Cette méthode est commentée dans le code original car l'identifiant n'est pas utilisé,
     * les indices du tableau de joueurs servant à identifier le joueur courant.
     *
     * @return L'identifiant du joueur.
     */
    // public int getId() {
    //     return id;
    // }

    /**
     * Retourne le nombre de victoires du joueur.
     *
     * @return Le nombre total de victoires accumulées.
     */
    public int getNbVictoires() {
        return nbVictoires;
    }

    /**
     * Incrémente le nombre de victoires du joueur de 1.
     */
    public void ajouterVictoire() {
        nbVictoires++;
    }

    /**
     * Retourne la couleur du joueur.
     *
     * @return La couleur du joueur ('N' pour Noir, 'B' pour Blanc).
     */
    public char getCouleur() {
        return couleur;
    }

    /**
     * Retourne le nom du joueur pour les besoins d'affichage.
     * Note : Cette méthode est redondante avec getNom(), mais conservée pour des raisons spécifiques d'affichage.
     *
     * @return Le nom du joueur.
     */
    public String getNomJoueur() {
        return nom;
    }

    /*
     * Retourne la valeur actuelle du grenier du joueur (pour Awalé).
     * Note : Cette méthode est commentée dans le code original et non utilisée dans cette implémentation,
     * le grenier étant géré directement dans PlateauAwale.
     *
     * @return Le nombre de graines dans le grenier du joueur.
     */
    // public int getGrenier() {
    //     return grenier;
    // }

    /*
     * Ajoute un nombre spécifié de graines au grenier du joueur (pour Awalé).
     * Note : Cette méthode est commentée dans le code original et non utilisée dans cette implémentation,
     * la gestion du grenier étant déléguée à PlateauAwale.
     *
     * @param n Le nombre de graines à ajouter au grenier.
     */
    // public void addGrenier(int n) {
    //     grenier += n;
    // }

    /**
     * Définit le joueur comme étant une IA.
     * Change le type du joueur de humain (true) à IA (false).
     */
    public void setTypeJoueur() {
        this.typeJoueur = false;
    }

    /**
     * Indique si le joueur est humain ou une IA.
     *
     * @return true si le joueur est humain, false si c'est une IA.
     */
    public boolean getTypeJoueur() {
        return typeJoueur;
    }
}