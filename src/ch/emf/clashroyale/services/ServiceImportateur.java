package ch.emf.clashroyale.services;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import ch.emf.clashroyale.models.Batiment;
import ch.emf.clashroyale.models.Carte;
import ch.emf.clashroyale.models.Rarete;
import ch.emf.clashroyale.models.Sort;
import ch.emf.clashroyale.models.Troupe;

public class ServiceImportateur {
    public static final String PATH_BASE = "src/ch/emf/clashroyale/services/ressources";
    public static final String PROJECTILE = "CRcards_stats_projectile.json";
    public static final String BUILDING = "CRcards_stats_building.json";
    public static final String CHARACTERS = "CRcards_stats_characters.json";
    public static final String SPELL = "CRcards_stats_spell.json";
    public static final String TROOP = "CRcards_stats_troop.json";

    public ServiceImportateur() {

    }

    public ArrayList<Carte> importerCartes() {
        Path resourcesPath = Paths.get(PATH_BASE);
        ArrayList<Carte> cartes = new ArrayList<Carte>();

        // Lecture des Cartes de type batiments
        try (FileReader reader = new FileReader(resourcesPath.resolve(BUILDING).toFile())) {
            // Utilisez Gson pour parser le fichier JSON
            JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();

            // Traitez chaque objet du tableau
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject jsonObject = jsonArray.get(i).getAsJsonObject();

                // Extraire les valeurs spécifiques
                String nom = jsonObject.get("name").getAsString();
                JsonElement elixirCostElement = jsonObject.get("elixir");
                int elixirCost = 0;
                if (elixirCostElement != null) {
                    elixirCost = elixirCostElement.getAsInt();
                }
                String rarity = jsonObject.get("rarity").getAsString();
                int speed = jsonObject.get("speed").getAsInt();
                Rarete r = Rarete.valueOf(rarity.toUpperCase());
                // Crée l'objet
                cartes.add(new Batiment(nom, elixirCost, r, speed));

            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Lecture des cartes de type sorts
        try (FileReader reader = new FileReader(resourcesPath.resolve(SPELL).toFile())) {
            // Utilisez Gson pour parser le fichier JSON
            JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();

            // Traitez chaque objet du tableau
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject jsonObject = jsonArray.get(i).getAsJsonObject();

                // Extraire les valeurs spécifiques
                String nom = jsonObject.get("name").getAsString();
                JsonElement elixirCostElement = jsonObject.get("elixir");
                int elixirCost = 0;
                if (elixirCostElement != null) {
                    elixirCost = elixirCostElement.getAsInt();
                }
                String rarity = jsonObject.get("rarity").getAsString();
                Rarete r = Rarete.valueOf(rarity.toUpperCase());
                int rayonDaction = jsonObject.get("radius").getAsInt();
                int effetDeRecul = jsonObject.get("pushback").getAsInt();

                // Crée l'objet
                cartes.add(new Sort(nom, elixirCost, r, rayonDaction, effetDeRecul));

            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Lecture des cartes de type sorts
        try (FileReader reader = new FileReader(resourcesPath.resolve(CHARACTERS).toFile())) {
            // Utilisez Gson pour parser le fichier JSON
            JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();

            // Traitez chaque objet du tableau
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject jsonObject = jsonArray.get(i).getAsJsonObject();

                // Extraire les valeurs spécifiques
                String nom = jsonObject.get("name").getAsString();

                JsonArray pointsDeVies = jsonObject.getAsJsonArray("hitpoints_per_level");
                int pointDeVie = pointsDeVies.get(pointsDeVies.size() - 1).getAsInt();
                JsonElement elixirCostElement = jsonObject.get("elixir");
                int elixirCost = 0;
                if (elixirCostElement != null) {
                    elixirCost = elixirCostElement.getAsInt();
                }
                String rarity = jsonObject.get("rarity").getAsString();
                Rarete r = Rarete.valueOf(rarity.toUpperCase());
                int speed = jsonObject.get("speed").getAsInt();
                int effetDeRecul = jsonObject.get("pushback").getAsInt();

                // Crée l'objet
                cartes.add(new Troupe(nom, pointDeVie, elixirCost, r, speed, effetDeRecul));

            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return cartes;
    }
}
