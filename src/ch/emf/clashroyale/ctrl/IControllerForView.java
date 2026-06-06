package ch.emf.clashroyale.ctrl;

import java.util.ArrayList;

import ch.emf.clashroyale.models.Rarete;

/**
 * L'interface pour le controller qui sera utilisée depuis la view.
 *
 * @author Dimitri Colella
 */
public interface IControllerForView {
    /**
     * Appelée par la view lorsque l'utilisateur souhaite importer les données.
     */
    void importerCartes();

    /**
     * Appelée par la view lorsque l'utilisateur souhaite indexer les données.
     */
    void indexerCartes();

    /**
     * Appelée par la view lorsque l'utilisateur souhaite obtenir le rapport 1. (Le
     * nombre de carte indexée)
     */
    void rapido1();

    /**
     * Appelée par la view lorsque l'utilisateur souhaite obtenir le rapport 2. (Le
     * nom de toutes les cartes du jeu)
     */
    void rapido2();

    /**
     * Appelée par la view lorsque l'utilisateur souhaite obtenir le rapport 3. (Le
     * nom des cartes ayant un effet de recul)
     */
    void rapido3();

    /**
     * Appelée par la view lors du démarrage pour remplir la liste des rareté des
     * cartes.
     * 
     * @return La liste des rareté des cartes sans doublons
     */
    ArrayList<Rarete> getListRarete();

    /**
     * Appelée par l'îhm lorsque l'utilisateur souhaite obtenir le rapport 4. (Le
     * noms des cartes de la rareté sélectionnée)
     * 
     * @param rarete La rareté dont l'utilisateur veut connaître la liste.
     */
    void rapido4(Rarete rarete);

    /**
     * Appelée par la view lorsque l'utilisateur souhaite obtenir le rapport 5. (Le
     * pourcentage de sort par rapport au total des cartes)
     */
    void rapido5();
}
