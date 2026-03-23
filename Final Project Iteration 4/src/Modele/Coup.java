package Modele;

/**
 * Représente un coup joué dans les jeux Awalé ou Othello.
 * Cette classe gère les coordonnées d'un coup (ligne et colonne), valide sa conformité selon les règles
 * du jeu spécifié, et fournit des méthodes pour accéder à ces coordonnées.
 */
public class Coup {

    /** Ligne du coup (index basé sur 0). */
    private int ligne;

    /** Colonne du coup (index basé sur 0). */
    private int colone;

    /**
     * Constructeur d'un coup à partir d'une chaîne de caractères.
     * Analyse la chaîne pour déterminer les coordonnées du coup (ex. "1A" pour Awalé, "4D" pour Othello).
     * Si la chaîne est invalide ou mal formée, les coordonnées sont définies à 20, indiquant un coup invalide.
     *
     * @param chaineCoup La chaîne représentant le coup (ex. "1A" pour Awalé, "4D" pour Othello).
     * @param taille La taille du plateau (8 pour Othello standard, 4 pour Othello réduit, ignorée pour Awalé).
     * @param nomdujeu Le nom du jeu ("O" pour Othello, "A" pour Awalé).
     */
    public Coup(String chaineCoup, int taille, String nomdujeu) {
        if (chaineCoup != null && chaineCoup.length() == 3) {
            String line;
            String colum;
            if (nomdujeu.equals("O")) {
                if (taille == 8) {
                    line = "12345678";
                    colum = "ABCDEFGH";
                } else {
                    line = "1234";
                    colum = "ABCD";
                }
            } else {
                colum = "ABCDEF";
                line = "12";
            }

            if (line.indexOf(chaineCoup.charAt(0)) != -1) {
                this.ligne = line.indexOf(chaineCoup.charAt(0));
            } else {
                this.ligne = 20;
            }

            if (colum.indexOf(chaineCoup.charAt(2)) != -1) {
                this.colone = colum.indexOf(chaineCoup.charAt(2));
            } else {
                this.colone = 20;
            }
        } else {
            this.ligne = 20;
            this.colone = 20;
        }
    }

    /**
     * Méthode destinée à appliquer un coup sur un plateau Othello.
     * Note : Cette méthode est actuellement vide et non implémentée.
     *
     * @param joueur Le joueur effectuant le coup.
     * @param plateauOthello Le plateau Othello sur lequel le coup doit être joué.
     * @param coup L'instance actuelle du coup à jouer.
     */
    public void jouerCoup(Joueur joueur, PlateauOthello plateauOthello, Coup coup) {
        // Méthode non implémentée
    }

    /**
     * Vérifie si le coup est valide selon les règles du jeu spécifié.
     * Pour Othello, le coup est valide si la case est vide (ni 'B' ni 'N').
     * Pour Awalé, le coup est valide si la ligne correspond au camp du joueur (0 pour 'B', 1 pour 'N').
     *
     * @param c Caractère représentant l'état actuel de la case cible (ex. '.', 'B', 'N', 'o').
     * @param nomJeu Le nom du jeu ("O" pour Othello, "A" pour Awalé).
     * @param couleurJoueur La couleur du joueur ('N' pour Noir, 'B' pour Blanc).
     * @return true si le coup est valide, false sinon.
     */
    public boolean CoupValide(char c, String nomJeu, char couleurJoueur) {
        if (nomJeu.equals("O")) {
            return this.ligne != 20 && this.colone != 20 && c != 'B' && c != 'N';
        }
        return this.ligne != 20 && this.colone != 20 && (this.ligne == 1 && couleurJoueur == 'N') || (this.ligne == 0 && couleurJoueur == 'B');
    }

    /**
     * Retourne la ligne du coup.
     *
     * @return L'index de la ligne (basé sur 0), ou 20 si le coup est invalide.
     */
    public int getLigne() {
        return ligne;
    }

    /**
     * Retourne la colonne du coup.
     *
     * @return L'index de la colonne (basé sur 0), ou Usage20 si le coup est invalide.
     */
    public int getColone() {
        return colone;
    }
}