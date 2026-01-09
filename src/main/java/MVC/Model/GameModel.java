package main.java.MVC.Model;

import main.java.Composite.Army;
import main.java.Core.Character;
import main.java.DAO.CharacterDAO;
import main.java.Settings.GameSettings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class GameModel {
    private CharacterDAO characterDAO;
    private GameSettings settings;
    private ObservableList<Character> characters;
    private Army currentArmy;

    public GameModel() {
        this.characterDAO = new CharacterDAO();
        this.settings = GameSettings.getInstance();
        this.characters = FXCollections.observableArrayList();

        // Création des personnages de base
        initializeDefaultCharacters();
    }

    private void initializeDefaultCharacters() {
        // Ces personnages seront créés au démarrage
        // On pourrait aussi les charger depuis une base de données
    }

    // ========== Gestion des personnages ==========

    public void addCharacter(Character character) {
        characterDAO.save(character);
        characters.add(character);
    }

    public void removeCharacter(Character character) {
        characterDAO.delete(character.getName());
        characters.remove(character);
    }

    public Character findCharacter(String name) {
        return characterDAO.findByName(name);
    }

    public ObservableList<Character> getCharacters() {
        return characters;
    }

    public void refreshCharacters() {
        characters.clear();
        characters.addAll(characterDAO.findAll());
    }

    // ========== Gestion des paramètres ==========

    public GameSettings getSettings() {
        return settings;
    }

    public int getMaxStatPoints() {
        return settings.getMaxStatPoints();
    }

    public void setMaxStatPoints(int value) {
        settings.setMaxStatPoints(value);
    }

    // ========== Gestion de l'armée ==========

    public Army getCurrentArmy() {
        return currentArmy;
    }

    public void setCurrentArmy(Army army) {
        this.currentArmy = army;
    }

    public boolean hasArmy() {
        return currentArmy != null;
    }

    // ========== Statistiques ==========

    public int getTotalCharacters() {
        return characters.size();
    }

    public int getAveragePower() {
        if (characters.isEmpty()) return 0;
        return characters.stream()
                .mapToInt(Character::getPowerLevel)
                .sum() / characters.size();
    }

    public Character getStrongestCharacter() {
        return characters.stream()
                .max((c1, c2) -> Integer.compare(c1.getPowerLevel(), c2.getPowerLevel()))
                .orElse(null);
    }
}