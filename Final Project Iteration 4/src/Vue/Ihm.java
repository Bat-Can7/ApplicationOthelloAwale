package Vue;

import java.util.Scanner;

/**
 * Interface Homme-Machine (IHM) pour interagir avec les joueurs dans les jeux Awalé et Othello.
 * Cette classe utilise un Scanner pour recueillir les entrées de l'utilisateur via la console
 * et affiche les messages nécessaires pour guider le déroulement du jeu.
 */
public class Ihm {

    /** Scanner utilisé pour lire les entrées de l'utilisateur depuis la console. */
    private Scanner scanner;

    /**
     * Constructeur de l'IHM.
     * Initialise le Scanner pour permettre la lecture des entrées utilisateur.
     */
    public Ihm() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Demande et retourne le nom d'un joueur.
     * Continue de demander tant que l'entrée est vide, garantissant un nom valide.
     *
     * @return Le nom du joueur saisi par l'utilisateur.
     */
    public String demanderNomJoueur() {
        String nom;
        do {
            System.out.println("Entrez le nom du joueur : ");
            nom = scanner.nextLine();
            if (nom.isEmpty()) {
                System.out.println("Le nom du joueur ne peut pas être vide");
            }
        } while (nom.isEmpty());
        return nom;
    }

    /**
     * Invite le joueur courant à saisir un coup via la console et retourne cette saisie.
     * Affiche un message personnalisé incluant le nom du joueur pour indiquer à qui c'est le tour.
     * La saisie attendue suit un format de trois caractères (ligne, espace, colonne), adapté au jeu en cours :
     * - Pour Awalé : ligne "1" ou "2" (rangée du joueur), colonne "A" à "F" (trou).
     * - Pour Othello : ligne "1" à "8" (ou "1" à "4" pour un plateau réduit), colonne "A" à "H" (ou "A" à "D").
     *
     * @param nomJoueur Le nom du joueur dont c'est le tour, utilisé pour personnaliser le message affiché.
     * @return La saisie brute de l'utilisateur sous forme de chaîne, représentant le coup (ex. "1 A" pour Awalé, "4 D" pour Othello).
     */
    public String demanderCoup(String nomJoueur) {
        String saisi;
        System.out.println(nomJoueur + " à vous de jouer : ");
        saisi = scanner.nextLine();
        return saisi;
    }

    /**
     * Demande à l'utilisateur s'il souhaite rejouer une partie.
     * Attend une réponse sous forme de "O" (oui) ou "N" (non).
     *
     * @return La réponse de l'utilisateur ("O" pour rejouer, "N" pour arrêter).
     */
    public String rejouer() {
        System.out.println("Voulez-vous rejouer ? Tapez O pour rejouer et N pour arrêter");
        return scanner.nextLine();
    }

    /**
     * Demande à l'utilisateur s'il souhaite jouer contre l'IA.
     * Attend une réponse sous forme de "O" (oui) ou "N" (non).
     *
     * @return La réponse de l'utilisateur ("O" pour jouer contre l'IA, "N" pour jouer contre un humain).
     */
    public String jouerContreMachine() {
        System.out.println("Voulez-vous jouer contre la machine ? Tapez O pour oui et N pour jouer contre un joueur");
        return scanner.nextLine();
    }

    /**
     * Demande à l'utilisateur le niveau de difficulté souhaité pour l'IA.
     * Attend une réponse sous forme de "N" (naïve) ou "E" (experte).
     *
     * @return La réponse de l'utilisateur ("N" pour stratégie naïve, "E" pour stratégie experte).
     */
    public String demanderNiveauIA() {
        System.out.println("Quel niveau de difficulté ? Tapez N pour Naïve et E pour Expert.");
        return scanner.nextLine();
    }

    /**
     * Affiche un message à l'utilisateur dans la console.
     *
     * @param s Le message à afficher.
     */
    public void afficher(String s) {
        System.out.println(s);
    }

    /**
     * Demande à l'utilisateur de choisir le jeu auquel jouer.
     * Attend une réponse sous forme de "A" (Awalé) ou "O" (Othello).
     *
     * @return La réponse de l'utilisateur ("A" pour Awalé, "O" pour Othello).
     */
    public String demanderJeu() {
        System.out.println("Vous voulez jouer à quel jeu ? Saisir A pour Awalé et O pour Othello ");
        return scanner.nextLine();
    }


}