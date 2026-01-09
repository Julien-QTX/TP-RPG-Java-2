package main.java.MVC.Controller;

import main.java.Builder.CharacterBuilder;
import main.java.Core.Character;
import main.java.Decorator.FireResistance;
import main.java.Decorator.Invisibility;
import main.java.Decorator.Telepathy;
import main.java.MVC.Model.GameModel;
import main.java.MVC.View.CharacterFormView;
import main.java.MVC.View.CharacterListView;
import main.java.Validation.CharacterValidator;
import main.java.Validation.ValidationResult;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;

import java.util.Comparator;

public class CharacterController {
    private GameModel model;
    private CharacterListView listView;
    private CharacterFormView formView;
    private CharacterValidator validator;

    private FilteredList<Character> filteredCharacters;
    private SortedList<Character> sortedCharacters;

    public CharacterController(GameModel model, CharacterListView listView, CharacterFormView formView) {
        this.model = model;
        this.listView = listView;
        this.formView = formView;
        this.validator = new CharacterValidator();

        setupListView();
        setupFormView();

        refreshCharacterList();
    }

    private void setupListView() {
        filteredCharacters = new FilteredList<>(model.getCharacters(), p -> true);
        sortedCharacters = new SortedList<>(filteredCharacters);
        sortedCharacters.comparatorProperty().bind(listView.getCharacterTable().comparatorProperty());

        listView.getCharacterTable().setItems(sortedCharacters);

        listView.getSearchField().textProperty().addListener((obs, oldVal, newVal) -> {
            filteredCharacters.setPredicate(character -> {
                if (newVal == null || newVal.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newVal.toLowerCase();
                return character.getName().toLowerCase().contains(lowerCaseFilter);
            });
            listView.updateCount(filteredCharacters.size());
        });

        listView.getSortComboBox().setOnAction(e -> {
            String sortType = listView.getSortComboBox().getValue();
            Comparator<Character> comparator = switch (sortType) {
                case "Nom (Z-A)" -> Comparator.comparing(Character::getName).reversed();
                case "Puissance (Croissant)" -> Comparator.comparingInt(Character::getPowerLevel);
                case "Puissance (Décroissant)" -> Comparator.comparingInt(Character::getPowerLevel).reversed();
                case "PV (Croissant)" -> Comparator.comparingInt(Character::getHealth);
                case "PV (Décroissant)" -> Comparator.comparingInt(Character::getHealth).reversed();
                default -> Comparator.comparing(Character::getName);
            };
            sortedCharacters.setComparator(comparator);
        });

        listView.getCharacterTable().getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            listView.updateButtonStates(newVal != null);
        });

        listView.getDeleteButton().setOnAction(e -> deleteSelectedCharacter());
        listView.getEditButton().setOnAction(e -> editSelectedCharacter());
        listView.getViewButton().setOnAction(e -> viewSelectedCharacter());
    }

    private void setupFormView() {
        formView.getCreateButton().setOnAction(e -> createCharacter());

        formView.getResetButton().setOnAction(e -> {
            formView.reset();
        });

        formView.getRandomButton().setOnAction(e -> {
            formView.randomize();
        });
    }

    private void createCharacter() {
        try {
            String name = formView.getNameField().getText().trim();
            if (name.isEmpty()) {
                showError("Erreur", "Le nom du personnage est obligatoire !");
                return;
            }

            if (model.findCharacter(name) != null) {
                showError("Erreur", "Un personnage avec ce nom existe déjà !");
                return;
            }

            CharacterBuilder builder = new CharacterBuilder();
            Character character = builder
                    .setName(name)
                    .setHealth(formView.getHealthSpinner().getValue())
                    .setStrength((int) formView.getStrengthSlider().getValue())
                    .setAgility((int) formView.getAgilitySlider().getValue())
                    .setIntelligence((int) formView.getIntelligenceSlider().getValue())
                    .setLuck((int) formView.getLuckSlider().getValue())
                    .setCharisma((int) formView.getCharismaSlider().getValue())
                    .build();

            ValidationResult validationResult = validator.validate(character);
            if (!validationResult.isValid()) {
                StringBuilder errorMsg = new StringBuilder("Validation échouée:\n\n");
                for (String error : validationResult.getErrors()) {
                    errorMsg.append("✗ ").append(error).append("\n");
                }
                showError("Personnage invalide", errorMsg.toString());
                return;
            }

            if (formView.getFireResistanceCheckBox().isSelected()) {
                character = new FireResistance(character);
            }
            if (formView.getInvisibilityCheckBox().isSelected()) {
                character = new Invisibility(character);
            }
            if (formView.getTelepathyCheckBox().isSelected()) {
                character = new Telepathy(character);
            }

            model.addCharacter(character);

            showInfo("Succès", "Personnage '" + name + "' créé avec succès !\n\n" +
                    "Puissance totale: " + character.getPowerLevel());

            formView.reset();

            refreshCharacterList();

        } catch (Exception e) {
            showError("Erreur", "Impossible de créer le personnage: " + e.getMessage());
        }
    }

    public void deleteSelectedCharacter() {
        Character selected = listView.getCharacterTable().getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Erreur", "Aucun personnage sélectionné !");
            return;
        }

        if (showConfirmation("Confirmation",
                "Êtes-vous sûr de vouloir supprimer '" + selected.getName() + "' ?")) {
            model.removeCharacter(selected);
            refreshCharacterList();
            showInfo("Succès", "Personnage supprimé avec succès");
        }
    }

    private void editSelectedCharacter() {
        Character selected = listView.getCharacterTable().getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Erreur", "Aucun personnage sélectionné !");
            return;
        }

        // TODO: Implémenter l'édition (pré-remplir le formulaire)
        showInfo("Information", "Fonctionnalité d'édition à implémenter");
    }

    private void viewSelectedCharacter() {
        Character selected = listView.getCharacterTable().getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Erreur", "Aucun personnage sélectionné !");
            return;
        }

        String details = String.format("""
            ╔═══════════════════════════════════════════════════════════════╗
            ║                    DÉTAILS DU PERSONNAGE                      ║
            ╚═══════════════════════════════════════════════════════════════╝
            
            Nom: %s
            
             Statistiques de base:
              • Points de vie: %d
              • Force: %d
              • Agilité: %d
              • Intelligence: %d
              • Chance: %d
              • Charisme: %d
            
             Puissance totale: %d
            
            %s
            """,
                selected.getName(),
                selected.getHealth(),
                selected.getStrength(),
                selected.getAgility(),
                selected.getIntelligence(),
                selected.getLuck(),
                selected.getCharisma(),
                selected.getPowerLevel(),
                selected.getDescription()
        );

        showInfo("Détails - " + selected.getName(), details);
    }

    public void refreshCharacterList() {
        model.refreshCharacters();
        listView.updateCount(model.getCharacters().size());
    }

    private void showError(String title, String message) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.ERROR
        );
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String title, String message) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.INFORMATION
        );
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private boolean showConfirmation(String title, String message) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.CONFIRMATION
        );
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        return alert.showAndWait().orElse(javafx.scene.control.ButtonType.CANCEL)
                == javafx.scene.control.ButtonType.OK;
    }
}