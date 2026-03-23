package Modele;
import java.util.ArrayList;
import java.util.List;



/**
 * Représente un plateau de jeu pour Othello.
 * Le plateau est initialisé avec la configuration classique (8x8),
 * mais il peut aussi être adapté à d'autres tailles comme 4x4.
 */
public class PlateauOthello implements Plateau {

    /** Taille du plateau (par défaut 8x8). */
    private int taille = 8;

    /** Matrice représentant les cases du plateau. */
    private char[][] plateau = new char[taille][taille];

    /**
     * Constructeur du plateau Othello.
     * Initialise le plateau avec des cases vides ('.') et les pions centraux selon la taille.
     */
    public PlateauOthello() {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                plateau[i][j] = '.';
            }
        }

        if (taille == 8) {
            plateau[3][3] = 'B';
            plateau[3][4] = 'N';
            plateau[4][3] = 'N';
            plateau[4][4] = 'B';
        } else {
            plateau[1][1] = 'B';
            plateau[1][2] = 'N';
            plateau[2][1] = 'N';
            plateau[2][2] = 'B';
        }
    }

    /**
     * Crée une copie du plateau actuel.
     * @return Un nouvel objet PlateauOthello identique à l'original.
     */
    public PlateauOthello copierPlateau() {
        PlateauOthello copie = new PlateauOthello();
        for (int i = 0; i < this.taille; i++) {
            for (int j = 0; j < this.taille; j++) {
                copie.plateau[i][j] = this.plateau[i][j];
            }
        }
        return copie;
    }

    /**
     * Effectue une opération logique OU entre deux booléens.
     * @param b1 premier booléen.
     * @param b2 second booléen.
     * @return Résultat de b1 || b2.
     */
    public boolean operatorJeu(boolean b1, boolean b2) {
        return b1 || b2;
    }

    /**
     * Retourne une représentation textuelle du plateau.
     * Utilisé pour afficher l’état actuel du jeu.
     * @return chaîne de caractères représentant le plateau.
     */
    public String getEtatPlateau() {
        String s = (taille == 4) ? "    A   B   C   D \n" : "    A   B   C   D   E   F   G   H \n";
        for (int i = 0; i < plateau.length; i++) {
            s += (i + 1) + " | ";
            for (int j = 0; j < plateau.length; j++) {
                s += plateau[i][j] + " | ";
            }
            s += "\n";
        }
        return s;
    }

    /**
     * Vérifie si le plateau est entièrement rempli.
     * @return true si toutes les cases sont occupées par 'B' ou 'N', sinon false.
     */
    public boolean estPlein() {
        for (int i = 0; i < plateau.length; i++) {
            for (int j = 0; j < plateau[i].length; j++) {
                if (plateau[i][j] != 'B' && plateau[i][j] != 'N') {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Applique un coup sur le plateau.
     * Place le pion du joueur et retourne les pions encadrés selon les coordonnées données.
     * @param ligne Ligne de la case jouée.
     * @param colone Colonne de la case jouée.
     * @param couleurJoueurCC Couleur du joueur courant ('B' ou 'N').
     * @param l Liste des coordonnées des pions à retourner.
     */
    public void appliquerCouSurPlateau(int ligne, int colone, char couleurJoueurCC, List<List<Integer>> l) {
        plateau[ligne][colone] = couleurJoueurCC;
        for (List<Integer> coords : l) {
            plateau[coords.get(0)][coords.get(1)] = couleurJoueurCC;
        }
    }

    /**
     * Évalue la position donnée pour le jeu de l'IA.
     * Les coins sont les plus avantageux.
     * @param l ligne de la case.
     * @param c colonne de la case.
     * @return score d’évaluation.
     */
    public int evaluate(int l, int c) {
        if (l == 0 || c == 0 || c == taille - 1 || l == taille - 1) {
            if ((l == 0 || l == taille - 1) && (c == 0 || c == taille - 1)) {
                return 11;
            } else {
                return 6;
            }
        } else {
            return 1;
        }
    }

    /**
     * Renvoie la valeur de la case à la position donnée.
     * @param ligne ligne de la case.
     * @param colone colonne de la case.
     * @return caractère représentant le contenu de la case.
     */
    public char getCase(int ligne, int colone) {
        if (ligne == 20 || colone == 20) {
            return 'F';
        } else {
            return plateau[ligne][colone];
        }
    }

    /**
     * Vérifie si un coup est possible selon les règles.
     * @param l liste des positions possibles.
     * @throws RuntimeException si la liste est vide (aucun coup possible).
     */
    public void coupPossible(List<List<Integer>> l) {
        if (l.isEmpty()) {
            throw new RuntimeException("Le coup ne respecte pas les conditions de jeu");
        }
    }

    /**
     * Génère la liste des coups possibles pour un joueur donné.
     * @param couleur couleur du joueur ('B' ou 'N').
     * @return liste des coordonnées valides.
     */
    public List<List<Integer>> getListCoupMachine(char couleur) {
        List<List<Integer>> l = new ArrayList<>();
        for (int i = 0; i < plateau.length; i++) {
            for (int j = 0; j < plateau[i].length; j++) {
                if (plateau[i][j] == '.' && !encadrer(i, j, couleur).isEmpty()) {
                    l.add(List.of(i, j));
                }
            }
        }
        return l;
    }

    /**
     * Vérifie si le joueur courant peut encore jouer.
     * @param couleurJoueurCC couleur du joueur courant.
     * @return true s'il peut jouer, false sinon.
     */
    public boolean PossibiliteDeJouer(char couleurJoueurCC) {
        for (int i = 0; i < plateau.length; i++) {
            for (int j = 0; j < plateau[i].length; j++) {
                if (plateau[i][j] == '.' && !encadrer(i, j, couleurJoueurCC).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Détermine les pions à retourner en jouant à la position (l, c).
     * @param l ligne du coup.
     * @param c colonne du coup.
     * @param couleurJoueurCC couleur du joueur courant.
     * @return liste des coordonnées des pions à retourner.
     */
    public List<List<Integer>> encadrer(int l, int c, char couleurJoueurCC) {
        List<List<Integer>> listeDeCoordonnees = new ArrayList<>();
        //iteration ligne vers gauche à partir de la case de coordonnées l ,c ( pour ajouter à la liste les coordonné des pions à retourner
        int i = l ;
        int j = c ;
        List<List<Integer>> tempsListe2 = new ArrayList<>();
        boolean v = true;
        while (v){
            j--;
            if(j >= 0){
                if (plateau[i][j] != couleurJoueurCC && plateau[i][j] != '.'){
                    tempsListe2.add(List.of(i, j));
                }
                else if (plateau[i][j] == couleurJoueurCC){
                    if (tempsListe2.isEmpty()){
                        v = false;
                    }
                    else{
                        for (List<Integer> coord : tempsListe2) {
                            listeDeCoordonnees.add(List.of(coord.get(0), coord.get(1)));
                        }
                        v = false;
                    }
                }
                else {
                    v = false;
                }
            }
            else{
                v = false;
            }
        }
        //iteration ligne vers doite
        i = l ;
        j = c ;
        tempsListe2 = new ArrayList<>();
        v = true;
        while (v){
            j++;
            if(j < taille){
                if (plateau[i][j] != couleurJoueurCC && plateau[i][j] != '.'){
                    tempsListe2.add(List.of(i, j));
                }
                else if (plateau[i][j] == couleurJoueurCC){
                    if (tempsListe2.isEmpty()){
                        v = false;
                    }
                    else{
                        for (List<Integer> coord : tempsListe2) {
                            listeDeCoordonnees.add(List.of(coord.get(0), coord.get(1)));
                        }
                        v = false;
                    }
                }
                else {
                    v = false;
                }
            }
            else{
                v = false;
            }
        }
        //iteration colone vers bas
        i = l ;
        j = c ;
        tempsListe2 = new ArrayList<>();
        v = true;
        while (v){
            i++;
            if(i < taille){
                if (plateau[i][j] != couleurJoueurCC && plateau[i][j] != '.'){
                    tempsListe2.add(List.of(i, j));
                }
                else if (plateau[i][j] == couleurJoueurCC){
                    if (tempsListe2.isEmpty()){
                        v = false;
                    }
                    else{
                        for (List<Integer> coord : tempsListe2) {
                            listeDeCoordonnees.add(List.of(coord.get(0), coord.get(1)));
                        }
                        v = false;
                    }
                }
                else {
                    v = false;
                }
            }
            else{
                v = false;
            }
        }
        //iteration colone vers haut
        i = l ;
        j = c ;
        tempsListe2 = new ArrayList<>();
        v = true;
        while (v){
            i--;
            if(i >= 0){
                if (plateau[i][j] != couleurJoueurCC && plateau[i][j] != '.'){
                    tempsListe2.add(List.of(i, j));
                }
                else if (plateau[i][j] == couleurJoueurCC){
                    if (tempsListe2.isEmpty()){
                        v = false;
                    }
                    else{
                        for (List<Integer> coord : tempsListe2) {
                            listeDeCoordonnees.add(List.of(coord.get(0), coord.get(1)));
                        }
                        v = false;
                    }
                }
                else {
                    v = false;
                }
            }
            else{
                v = false;
            }
        }
        //iteration diagonal vers bas doite
        i = l ;
        j = c ;
        tempsListe2 = new ArrayList<>();
        v = true;
        while (v){
            i++;
            j++;
            if(j < taille && i < taille){
                if (plateau[i][j] != couleurJoueurCC && plateau[i][j] != '.'){
                    tempsListe2.add(List.of(i, j));
                }
                else if (plateau[i][j] == couleurJoueurCC){
                    if (tempsListe2.isEmpty()){
                        v = false;
                    }
                    else{
                        for (List<Integer> coord : tempsListe2) {
                            listeDeCoordonnees.add(List.of(coord.get(0), coord.get(1)));
                        }
                        v = false;
                    }
                }
                else {
                    v = false;
                }
            }
            else{
                v = false;
            }
        }
        //iteration diagonal vers haut doite
        i = l ;
        j = c ;
        tempsListe2 = new ArrayList<>();
        v = true;
        while (v){
            i++;
            j--;
            if(i < taille && j >= 0){
                if (plateau[i][j] != couleurJoueurCC && plateau[i][j] != '.'){
                    tempsListe2.add(List.of(i, j));
                }
                else if (plateau[i][j] == couleurJoueurCC){
                    if (tempsListe2.isEmpty()){
                        v = false;
                    }
                    else{
                        for (List<Integer> coord : tempsListe2) {
                            listeDeCoordonnees.add(List.of(coord.get(0), coord.get(1)));
                        }
                        v = false;
                    }
                }
                else {
                    v = false;
                }
            }
            else{
                v = false;
            }
        }
        //iteration diagonal vers bas gauche
        i = l ;
        j = c ;
        tempsListe2 = new ArrayList<>();
        v = true;
        while (v){
            i--;
            j++;
            if(j < taille && i >= 0){
                if (plateau[i][j] != couleurJoueurCC && plateau[i][j] != '.'){
                    tempsListe2.add(List.of(i, j));
                }
                else if (plateau[i][j] == couleurJoueurCC){
                    if (tempsListe2.isEmpty()){
                        v = false;
                    }
                    else{
                        for (List<Integer> coord : tempsListe2) {
                            listeDeCoordonnees.add(List.of(coord.get(0), coord.get(1)));
                        }
                        v = false;
                    }
                }
                else {
                    v = false;
                }
            }
            else{
                v = false;
            }
        }
        //iteration diagonal vers haut gauche
        i = l ;
        j = c ;
        tempsListe2 = new ArrayList<>();
        v = true;
        while (v){
            i--;
            j--;
            if(j >= 0 && i >= 0){
                if (plateau[i][j] != couleurJoueurCC && plateau[i][j] != '.'){
                    tempsListe2.add(List.of(i, j));
                }
                else if (plateau[i][j] == couleurJoueurCC){
                    if (tempsListe2.isEmpty()){
                        v = false;
                    }
                    else{
                        for (List<Integer> coord : tempsListe2) {
                            listeDeCoordonnees.add(List.of(coord.get(0), coord.get(1)));
                        }
                        v = false;
                    }
                }
                else {
                    v = false;
                }
            }
            else{
                v = false;
            }
        }



        return listeDeCoordonnees;
    }
    /**
     * Renvoie la taille du plateau.
     * @return la taille (longueur/largeur) du plateau.
     */
    public int getTaille() {
        return taille;
    }

    /**
     * Compte le nombre de pions d'une certaine couleur sur le plateau.
     * Cette méthode est utilisée pour déterminer le score d’un joueur,
     * notamment lors de l'affichage du gagnant.
     * <p>
     * En Othello, le nombre total de pions est toujours pair, donc l’égalité est impossible.
     * </p>
     * @param couleur la couleur du joueur ('B' pour blanc, 'N' pour noir).
     * @return le nombre de pions de cette couleur sur le plateau.
     */
    public int getNombreDePions(char couleur) {
        int i, j;
        int res = 0;
        int t = getTaille();

        for (i = 0; i < t; i++) {
            for (j = 0; j < t; j++) {
                if (couleur == plateau[i][j]) {
                    res++;
                }
            }
        }
        return res;
    }




}
