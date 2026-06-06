package ch.emf.clashroyale.models;

/**
 * Classe qui représente une Carte "Troupe"
 * 
 * @author Dimitri Colella
 */
public class Troupe extends Carte implements IEffetDeRecul {
    /**
     * Attribut caractérisant la vitesse de déplacement d'une troupe
     */
    private int vitesseDeDeplacement;
    /**
     * Attribut caractérisant l'effet de recul d'une troupe
     */
    private int effetDeRecul;
    /**
     * Attribut caractérisant les points de vie d'une troupe
     */
    private int pointDeVie;

    /**
     * Constructeur d'une troupe
     * 
     * @param nom                  Le nom de la troupe
     * @param pointDeVie           Les points de vie de la troupe
     * @param coutEnElixir         Le coût en elixir (monnaie du jeu) de la troupe
     * @param rarete               La rareté de la troupe
     * @param vitesseDeDeplacement La vitesse de déplacement de la troupe
     * @param effetDeRecul         L'effet de recul de l'attaque de la troupe
     */
    public Troupe(String nom, int pointDeVie, int coutEnElixir, Rarete rarete, int vitesseDeDeplacement,
            int effetDeRecul) {
        super(nom, coutEnElixir, rarete);
        this.vitesseDeDeplacement = vitesseDeDeplacement;
        this.effetDeRecul = effetDeRecul;
        this.pointDeVie = pointDeVie;
    }

    /**
     * La représentation textuelle du l'objet "Troupe".
     * Il faut mettre la représentation textuelle de la classe Carte suivi du texte
     * " recul : " et de la valeur de l'effet de recul de la troupe
     * 
     * @return la représentation textuelle de l'objet "Troupe"
     */
    @Override
    public String toString() {
        return super.toString() + " recul : " + getEffetDeRecul();
    }

    /**
     * Getter pour l'attribut effetDeRecul
     * 
     * @return l'effet de recul de l'attaque de la troupe
     */
    @Override
    public int getEffetDeRecul() {
        return effetDeRecul;
    }

    /**
     * Getter pour l'attribut vitesseDeDeplacement
     * 
     * @return la vitesse de déplacement de la troupe
     */
    public int getVitesseDeDeplacement() {
        return vitesseDeDeplacement;
    }

    /**
     * Getter pour l'attribut pointDeVie
     * 
     * @return Les points de vie de la troupe
     */
    public int getPointDeVie() {
        return pointDeVie;
    }

}
