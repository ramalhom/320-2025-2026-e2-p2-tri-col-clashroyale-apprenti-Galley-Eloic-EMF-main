package ch.emf.clashroyale.services;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.TreeSet;

import ch.emf.clashroyale.models.Carte;
import ch.emf.clashroyale.models.IEffetDeRecul;
import ch.emf.clashroyale.models.Rarete;
import ch.emf.clashroyale.models.Sort;
import ch.emf.clashroyale.models.Troupe;

public class ServiceIndexation {

    ArrayList<Carte> cartes;

    public ServiceIndexation() {
        cartes = new ArrayList<>();
    }

    /**
     * Cette méthode est appelée avant l'indexation. Elle permet de vider
     * tous les index nécessaires à l'indexation des données.
     */
    public void initialiserIndexation() {
        cartes.clear();
    }

    /**
     * Cette méthode reçoit une carte qui est utilisé afin de remplir les
     * structures d'indexation nécessaires à l'obtention rapide et efficace des
     * informations dans les méthodes "rapido".
     *
     * @param carte Une carte du jeu.
     */
    public void indexer(Carte carte) {
        cartes.add(carte);
    }

    /**
     * Cette méthode est appelée après l'indexation (méthode
     * {@link #indexer(ch.emf.clashroyale.beans.Carte)}). Elle permet
     * d'effectuer des traitement sur l'indexation qui nécessite d'avoir
     * connaissance de l'ensemble des données à indexer.
     */
    public void finaliserIndexation() {
        // j'ai pas compris à quoi sert cette méthode car même sans mon code fonctionne donc en soi si ça fonctionne on ne touche pas :D
    }

    /**
     * Cette méthode permet de retrouver rapidement le nombre de carte du jeu
     * clash royale.
     *
     * @return Le nombre de cartes lues au total
     */
    public int rapido_stat1_nbreCarte() {
        int count = 0;

        for (Carte carte : cartes) {
            count++;
        }

        return count;
    }

    /**
     * Cette méthode permet de retrouver rapidement toutes les cartes du jeu clash
     * royale.
     * Elle doivent être triée de manière alphabétique sur le nom.
     *
     * @return Liste de toutes les cartes triée de manière alphabétique sur le nom.
     */
    public ArrayList<Carte> rapido_list2_ToutesLesCartes() {
        ArrayList<Carte> newArrayList = new ArrayList<>();

        Collections.sort(cartes, new Comparator<Carte>() {

            @Override
            public int compare(Carte c1, Carte c2) {
                return c1.getNom().compareTo(c2.getNom());
            }

        });

        newArrayList = cartes;
        return newArrayList;
    }

    /**
     * Cette méthode permet de retrouver rapidement toutes les cartes ayant un effet
     * de recul dans le jeu clash royale. Le 0 est un effet de recul qu'il faut
     * maintenir dans la liste.
     * Elle doivent être triée de manière décroissante sur l'effet de recul puis de
     * manière alphabétique sur le nom.
     *
     * @return Liste de toutes les cartes ayant un effet de recul triées de manière
     *         décroissante sur l'effet de recul puis de manière alphabétique sur le
     *         nom.
     */
    public ArrayList<Carte> rapido_list3_CartesAvecEffetRecul() {
        ArrayList<Carte> total = new ArrayList<>();
        ArrayList<Carte> sorts = new ArrayList<>();

        Collections.sort(cartes, new Comparable<Sort>() {

            @Override
            public int compareTo(Sort c1) {
                return c1.getEffetDeRecul().compareTo(this.getEffetDeRecul());
            }

        });
    }

    /**
     * Cette méthode permet de retrouver rapidement la liste de toutes les raretés
     * des cartes de clash royale.
     *
     * @return La liste de toutes les raretés sans doublons.
     */
    public ArrayList<Rarete> rapido4_liste_rarete() {
        TreeSet<Rarete> carteRarete = new TreeSet<>();

        for (Carte carte : cartes) {
            carteRarete.add(carte.getRarete());
        }

        ArrayList<Rarete> carteRareteSansDoublons = new ArrayList<>();

        for (Rarete rarete : carteRarete) {
            carteRareteSansDoublons.add(rarete);
        }

        return carteRareteSansDoublons;
    }

    /**
     * Cette méthode permet de retrouver rapidement la liste de toutes les cartes de
     * clash royale ayant la rareté selectionnée. Trié de manière alphabétique sur
     * le nom.
     *
     * @return La liste de toutes les cartes de la raretée sélectionnée.
     */
    public ArrayList<Carte> rapido4_CarteDeLaRarete(Rarete rarete) {
        ArrayList<Carte> carteDeRarete = new ArrayList<>();

        for (Carte carte : cartes) {
            if (carte.getRarete() == rarete) {
                carteDeRarete.add(carte);
            }
        }

        return carteDeRarete;
    }

    /**
     * Cette méthode permet de retrouver rapidement le pourcentage de cartes
     * d'instance "Sort" par rapport à toutes les cartes.
     *
     * @return Le pourcentage de sort par rapport à toutes les cartes.
     */
    public double rapido5_pourcentageSort() {
        double resultat = 0;
        double total = 0;
        double pourcentage = 0;

        for (Carte carte : cartes) {
            if (carte instanceof Sort) {
                resultat++;
                total++;
            } else {
                total++;
            }

            pourcentage = (100 / total * resultat);
        }

        return pourcentage;

    }

}
