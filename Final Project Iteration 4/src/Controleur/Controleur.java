package Controleur;

import Modele.*;
import Vue.Ihm;

/**
 * La classe Controleur gère le déroulement du jeu Awalé ou Othello.
 * Elle permet d'initialiser le plateau, les joueurs (humains ou IA),
 * et de faire jouer une ou plusieurs parties en alternance entre les joueurs.
 */
public class Controleur {
    private Ihm ihm;
    private Plateau plateau;
    private Joueur[] joueurs;
    private StrategieIA strategieIA;
    private String typeJeu;

    /**
     * Constructeur principal qui initialise le jeu en fonction du choix de l'utilisateur.
     * @param ihm l'interface homme-machine utilisée pour interagir avec le joueur.
     */
    public Controleur(Ihm ihm) {
        this.ihm = ihm;
        typeJeu = ihm.demanderJeu();

        while (!typeJeu.equals("A") && !typeJeu.equals("O")) {
            ihm.afficher("Mauvaise saisie !!!");
            typeJeu = ihm.demanderJeu();
        }

        if (typeJeu.equals("A")) {
            this.plateau = new PlateauAwale();
        } else {
            this.plateau = new PlateauOthello();
        }

        this.joueurs = new Joueur[2];
        this.joueurs[0] = new Joueur(ihm.demanderNomJoueur(), 'N', 1);

        if (ihm.jouerContreMachine().equals("N")) {
            this.joueurs[1] = new Joueur(ihm.demanderNomJoueur(), 'B', 2);
        } else {
            this.joueurs[1] = new Joueur("IA", 'B', 2);
            this.joueurs[1].setTypeJoueur();
            boolean v = true;

            while (v) {
                String s = ihm.demanderNiveauIA();
                if (s.equals("N")) {
                    this.strategieIA = new StrategieNaive();
                    v = false;
                } else if (s.equals("E")) {
                    this.strategieIA = new StrategieExpert();
                    v = false;
                } else {
                    ihm.afficher("Mauvaise Saisie. Veuillez reesayer N ou E");
                }
            }
        }

        jouer();
    }

    /**
     * Lance la boucle principale du jeu. Gère les tours, les coups des joueurs
     * (humains ou IA), vérifie la validité, applique les règles, affiche les résultats.
     */
    public void jouer() {
        boolean rejouerPartie = true;

        while (rejouerPartie) {
            int i = 0;

            while (!plateau.estPlein() && plateau.operatorJeu(plateau.PossibiliteDeJouer(joueurs[0].getCouleur()), plateau.PossibiliteDeJouer(joueurs[1].getCouleur()))) {
                int joueurActuel = i % 2;

                if (joueurs[joueurActuel].getTypeJoueur()) {
                    char couleurJoueur = joueurs[joueurActuel].getCouleur();
                    ihm.afficher(plateau.getEtatPlateau());

                    if (!plateau.PossibiliteDeJouer(couleurJoueur)) {
                        ihm.afficher(joueurs[joueurActuel].getNomJoueur() + " ne peut pas jouer et passe son tour.");
                        i++;
                        continue;
                    }

                    boolean tourPasValide = true;
                    while (tourPasValide) {
                        String saisie = ihm.demanderCoup(joueurs[joueurActuel].getNomJoueur());

                        if (saisie.equals("P")) {
                            if (plateau.PossibiliteDeJouer(couleurJoueur)) {
                                ihm.afficher("!!! Impossible de passer son tour, vous avez un coup valide !!!");
                            } else {
                                ihm.afficher("Tour passé.");
                                i++;
                                tourPasValide = false;
                            }
                        } else if (saisie.equals("F")) {
                            ihm.afficher("Fin de la partie.");
                            return;
                        } else {
                            Coup coupActuel = new Coup(saisie, plateau.getTaille(), typeJeu);
                            if (coupActuel.CoupValide(plateau.getCase(coupActuel.getLigne(), coupActuel.getColone()), typeJeu, couleurJoueur)) {
                                try {
                                    plateau.coupPossible(plateau.encadrer(coupActuel.getLigne(), coupActuel.getColone(), couleurJoueur));
                                    plateau.appliquerCouSurPlateau(coupActuel.getLigne(), coupActuel.getColone(), couleurJoueur,
                                            plateau.encadrer(coupActuel.getLigne(), coupActuel.getColone(), couleurJoueur));
                                    i++;
                                    tourPasValide = false;
                                } catch (RuntimeException e) {
                                    ihm.afficher("Erreur : " + e.getMessage());
                                }
                            } else {
                                ihm.afficher("!!! Saisie invalide !!!");
                            }
                        }
                    }
                } else {
                    ihm.afficher(plateau.getEtatPlateau());

                    if (!plateau.getListCoupMachine('B').isEmpty()) {
                        int[] l = strategieIA.strategie(plateau.getListCoupMachine('B'), plateau);
                        plateau.appliquerCouSurPlateau(l[0], l[1], 'B', plateau.encadrer(l[0], l[1], 'B'));
                        i++;
                        ihm.afficher(strategieIA.afficherStrategie(l[0], l[1]));
                    } else {
                        i++;
                        ihm.afficher("IA à passer son Tour");
                    }
                }
            }

            ihm.afficher(plateau.getEtatPlateau());
            afficherResultats();
            rejouerPartie = demanderRejouer();
        }

        ihm.afficher("Le Joueur " + joueurs[0].getNomJoueur() + " a " + joueurs[0].getNbVictoires() + " victoires.");
        ihm.afficher("Le Joueur " + joueurs[1].getNomJoueur() + " a " + joueurs[1].getNbVictoires() + " victoires.");

        if (joueurs[0].getNbVictoires() > joueurs[1].getNbVictoires()) {
            ihm.afficher("Le Grand Champion est " + joueurs[0].getNomJoueur() + " !!!");
        } else if (joueurs[0].getNbVictoires() < joueurs[1].getNbVictoires()) {
            ihm.afficher("Le Grand Champion est " + joueurs[1].getNomJoueur() + " !!!");
        } else {
            ihm.afficher("Match nul.");
        }
    }

    /**
     * Affiche les résultats d'une partie terminée et met à jour les victoires des joueurs.
     */
    private void afficherResultats() {
        int nbPionJ1 = plateau.getNombreDePions(joueurs[0].getCouleur());
        int nbPionJ2 = plateau.getNombreDePions(joueurs[1].getCouleur());

        if (nbPionJ1 > nbPionJ2) {
            ihm.afficher("Le Gagnant est " + joueurs[0].getNomJoueur() + " !!!");
            joueurs[0].ajouterVictoire();
        } else if (nbPionJ1 < nbPionJ2) {
            ihm.afficher("Le Gagnant est " + joueurs[1].getNomJoueur() + " !!!");
            joueurs[1].ajouterVictoire();
        } else {
            ihm.afficher("Match null !!!");
        }
    }

    /**
     * Demande au joueur s'il souhaite rejouer une partie.
     * Réinitialise le plateau en conséquence.
     * @return true si le joueur veut rejouer, false sinon.
     */
    private boolean demanderRejouer() {
        while (true) {
            String reponse = ihm.rejouer();
            if (reponse.equals("O")) {
                if (typeJeu.equals("O")) {
                    plateau = new PlateauOthello();
                    System.out.println("Plateau Othello");
                } else {
                    plateau = new PlateauAwale();
                    System.out.println("Plateau Awale");
                }
                return true;
            } else if (reponse.equals("N")) {
                return false;
            } else {
                ihm.afficher("!!! Saisie invalide !!!");
            }
        }
    }
}
