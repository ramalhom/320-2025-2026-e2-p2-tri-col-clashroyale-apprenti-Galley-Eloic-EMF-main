package ch.emf.clashroyale.models;

/**
 * Classe qui représente une carte "Sort"
 * 
 * @author Dimitri Colella
 */
public class Sort extends Carte implements IEffetDeRecul {
    /**
     * Attribut caractérisant le rayon d'action du sort
     */
    private int rayonDAction;
    /**
     * Attribut caractérisant l'effet de recul du sort
     */
    private int effetDeRecul;

    /**
     * Constructeur du Sort
     * 
     * @param nom          Le nom du sort
     * @param coutEnElixir Le coût en elixir (monnaie du jeu) du sort
     * @param rarete       La rareté du sort
     * @param rayonDAction Le rayon d'action du sort
     * @param effetDeRecul L'effet de recul du sort
     */
    public Sort(String nom, int coutEnElixir, Rarete rarete, int rayonDAction, int effetDeRecul) {
        super(nom, coutEnElixir, rarete);
        this.rayonDAction = rayonDAction;
        this.effetDeRecul = effetDeRecul;
    }

    /**
     * La représentation textuelle du l'objet "Sort".
     * Il faut mettre la représentation textuelle de la classe Carte suivi du texte
     * " recul : " et de la valeur de l'effet de recul du sort
     * 
     * @return la représentation textuelle de l'objet "Sort"
     */
    @Override
    public String toString() {
        return super.toString() + " recul : " + getEffetDeRecul();
    }

    /**
     * Getter pour l'attribut effetDeRecul
     * 
     * @return l'effet de recul du sort
     */
    @Override
    public int getEffetDeRecul() {
        return effetDeRecul;
    }

    /**
     * Getter pour l'attribut rayonDAction
     * 
     * @return Le rayon d'action du sort
     */
    public int getRayonDAction() {
        return rayonDAction;
    }
}
