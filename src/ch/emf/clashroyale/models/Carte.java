package ch.emf.clashroyale.models;

/**
 * Classe qui représente une carte du jeu Clash Royale
 */
public class Carte {
    /**
     * Attribut caractérisant le nom d'une carte
     */
    private String nom;
    /**
     * Attribut caractérisant le coût en elixir(monnaie du jeu) de la carte
     */
    private int coutEnElixir;
    /**
     * Attribut caractérisant la rareté de la carte
     */
    private Rarete rarete;

    /**
     * Constructeur de la carte
     * 
     * @param nom          Le nom de la carte
     * @param coutEnElixir Le coût en elixir de la carte
     * @param rarete       La rareté de la carte
     */
    public Carte(String nom, int coutEnElixir, Rarete rarete) {
        this.nom = nom;
        this.coutEnElixir = coutEnElixir;
        this.rarete = rarete;
    }

    /**
     * La représentation textuelle de l'objet "Carte".
     * Il faut mettre le nom de la carte, suivi de l'ouverture de la parenthèse,
     * suivi de la rareté de la carte et enfin la fermeture de la parenthèse.
     * 
     * @return La représentation textuelle de l'objet "Carte"
     */
    @Override
    public String toString() {
        return this.getNom() + "(" + getRarete() + ")";
    }

    /**
     * Getter pour l'attribut nom
     * 
     * @return le nom de la carte
     */
    public String getNom() {
        return nom;
    }

    /**
     * Getter pour l'attribut coutEnElixir
     * 
     * @return le coût en elixir (monnaie du jeu) de la carte
     */
    public int getCoutEnElixir() {
        return coutEnElixir;
    }

    /**
     * Getter pour l'attribut rareté
     * 
     * @return La rareté de la carte
     */
    public Rarete getRarete() {
        return rarete;
    }


}
