// encoding: UTF-8

package ch.emf.clashroyale.models;

/**
 * Classe qui représente une Carte "Bâtiment"
 * 
 * @author Dimitri Colella
 */
public class Batiment extends Carte {
    /**
     * Attribut caractérisant la durée de vie d'un bâtiment
     */
    private int dureeDeVie;

    /**
     * Constructeur du Bâtiment
     * 
     * @param nom          Le nom du bâtiment
     * @param coutEnElixir Le coût en elixir(Monnaie du jeu) du bâtiment
     * @param rarete       La rareté du bâtiment
     * @param dureeDeVie   La durée de vie du bâtiment
     */
    public Batiment(String nom, int coutEnElixir, Rarete rarete, int dureeDeVie) {
        super(nom, coutEnElixir, rarete);
        this.dureeDeVie = dureeDeVie;
    }

    /**
     * Getter pour l'attribut dureeDeVie
     * 
     * @return La durée de vie du bâtiment
     */
    public int getDureeDeVie() {
        return dureeDeVie;
    }

}
