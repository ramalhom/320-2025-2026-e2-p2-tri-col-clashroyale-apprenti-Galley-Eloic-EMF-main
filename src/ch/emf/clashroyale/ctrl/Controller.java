package ch.emf.clashroyale.ctrl;


import java.util.ArrayList;

import ch.emf.clashroyale.models.Carte;
import ch.emf.clashroyale.models.Rarete;
import ch.emf.clashroyale.services.ServiceFormatter;
import ch.emf.clashroyale.services.ServiceImportateur;
import ch.emf.clashroyale.services.ServiceIndexation;
import ch.emf.clashroyale.views.IViewForController;
import ch.emf.clashroyale.views.View;

public class Controller implements IControllerForView {

    private IViewForController view;

    private ServiceImportateur importer;
    private ServiceIndexation indexer;
    private ServiceFormatter formatter;

    private ArrayList<Carte> cartes;

    /**
     * Constructeur de la classe Controller. C'est ici qu'on initialise TOUS les
     * attributs de la classe.
     */
    public Controller() {
        view = new View(this);
        importer = new ServiceImportateur();
        indexer = new ServiceIndexation();
        formatter = new ServiceFormatter();
    }

    /**
     * Méthode qui va demander le démarrage de la vue.
     */
    public void start() {
        view.start();
    }

    /**
     * Méthode qui va demander l'importation des cartes du jeu clash royale
     */
    @Override
    public void importerCartes() {
        cartes = importer.importerCartes();
    }

    /**
     * Méthode qui va demander l'indexation des cartes du jeu clash royale
     */
    @Override
    public void indexerCartes() {
        indexer.initialiserIndexation();
        for (Carte carte : cartes) {
            indexer.indexer(carte);
        }
        indexer.finaliserIndexation();
    }

    @Override
    public void rapido1() {
        view.resetMessageArea();
        view.messageInfo("Nombre de cartes lues : " + indexer.rapido_stat1_nbreCarte());
    }

    @Override
    public void rapido2() {
        view.resetMessageArea();
        for (Carte carte : indexer.rapido_list2_ToutesLesCartes()) {
            view.messageInfo(carte.toString());
        }
    }

    @Override
    public void rapido3() {
        view.resetMessageArea();
        for (Carte carte : indexer.rapido_list3_CartesAvecEffetRecul()) {
            view.messageInfo(carte.toString());
        }
    }

    @Override
    public ArrayList<Rarete> getListRarete() {
        view.resetMessageArea();
        return indexer.rapido4_liste_rarete();
    }

    @Override
    public void rapido4(Rarete rarete) {
        view.resetMessageArea();
        view.messageInfo("Cartes de la rareté : " + rarete);
        for (Carte carte : indexer.rapido4_CarteDeLaRarete(rarete)) {
            view.messageInfo(carte.toString());
        }
    }

    @Override
    public void rapido5() {
        view.resetMessageArea();
        double pourcentage = indexer.rapido5_pourcentageSort();
        view.messageInfo("Il y a " + formatter.formatterPourcentage(pourcentage) + "% de sorts");
    }

}
