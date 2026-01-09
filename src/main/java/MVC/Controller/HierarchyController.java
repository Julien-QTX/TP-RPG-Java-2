package main.java.MVC.Controller;

import main.java.Composite.*;
import main.java.Core.Character;
import main.java.MVC.Model.GameModel;
import main.java.MVC.View.HierarchyView;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HierarchyController {
    private GameModel model;
    private HierarchyView view;

    public HierarchyController(GameModel model, HierarchyView view) {
        this.model = model;
        this.view = view;

        setupListeners();
        refresh();
    }

    private void setupListeners() {
        view.getCreateArmyButton().setOnAction(e -> createArmy());

        view.getAddDivisionButton().setOnAction(e -> addDivision());

        view.getAddSquadButton().setOnAction(e -> addSquad());

        view.getAddCharacterButton().setOnAction(e -> addCharacter());

        view.getRemoveButton().setOnAction(e -> removeSelected());

        view.getExpandAllButton().setOnAction(e -> expandAll());
        view.getCollapseAllButton().setOnAction(e -> collapseAll());

        view.getHierarchyTree().getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                displayNodeInfo(newVal);
                view.getRemoveButton().setDisable(newVal == view.getHierarchyTree().getRoot());
            } else {
                view.clearInfo();
                view.getRemoveButton().setDisable(true);
            }
        });
    }

    private void createArmy() {
        TextInputDialog nameDialog = new TextInputDialog("Armée Royale");
        nameDialog.setTitle("Créer une armée");
        nameDialog.setHeaderText("Création d'une nouvelle armée");
        nameDialog.setContentText("Nom de l'armée:");

        Optional<String> nameResult = nameDialog.showAndWait();
        if (nameResult.isEmpty() || nameResult.get().trim().isEmpty()) return;

        TextInputDialog maxDialog = new TextInputDialog("3");
        maxDialog.setTitle("Créer une armée");
        maxDialog.setHeaderText("Configuration de l'armée");
        maxDialog.setContentText("Nombre maximum de divisions:");

        Optional<String> maxResult = maxDialog.showAndWait();
        int maxDivisions = 3;
        if (maxResult.isPresent()) {
            try {
                maxDivisions = Integer.parseInt(maxResult.get());
            } catch (NumberFormatException e) {
                showError("Erreur", "Nombre invalide, utilisation de la valeur par défaut (3)");
            }
        }

        TextInputDialog factionDialog = new TextInputDialog("Alliance");
        factionDialog.setTitle("Créer une armée");
        factionDialog.setHeaderText("Faction (optionnel)");
        factionDialog.setContentText("Faction:");

        Optional<String> factionResult = factionDialog.showAndWait();

        Army army = new Army(nameResult.get(), maxDivisions);
        if (factionResult.isPresent() && !factionResult.get().trim().isEmpty()) {
            army.setFaction(factionResult.get());
        }

        model.setCurrentArmy(army);

        refresh();

        view.getAddDivisionButton().setDisable(false);

        showInfo("Succès", "Armée '" + army.getName() + "' créée avec succès !");
    }

    private void addDivision() {
        if (!model.hasArmy()) {
            showError("Erreur", "Créez d'abord une armée !");
            return;
        }

        Army army = model.getCurrentArmy();

        if (army.isFull()) {
            showError("Erreur", "L'armée est pleine !");
            return;
        }

        TextInputDialog nameDialog = new TextInputDialog("Division Alpha");
        nameDialog.setTitle("Ajouter une division");
        nameDialog.setHeaderText("Création d'une nouvelle division");
        nameDialog.setContentText("Nom de la division:");

        Optional<String> nameResult = nameDialog.showAndWait();
        if (nameResult.isEmpty() || nameResult.get().trim().isEmpty()) return;

        TextInputDialog maxDialog = new TextInputDialog("5");
        maxDialog.setTitle("Ajouter une division");
        maxDialog.setHeaderText("Configuration de la division");
        maxDialog.setContentText("Nombre maximum d'escouades:");

        Optional<String> maxResult = maxDialog.showAndWait();
        int maxSquads = 5;
        if (maxResult.isPresent()) {
            try {
                maxSquads = Integer.parseInt(maxResult.get());
            } catch (NumberFormatException e) {
                showError("Erreur", "Nombre invalide, utilisation de la valeur par défaut (5)");
            }
        }

        Division division = new Division(nameResult.get(), maxSquads);
        army.add(division);

        refresh();

        view.getAddSquadButton().setDisable(false);

        showInfo("Succès", "Division '" + division.getName() + "' ajoutée avec succès !");
    }

    private void addSquad() {
        if (!model.hasArmy()) {
            showError("Erreur", "Créez d'abord une armée !");
            return;
        }

        Army army = model.getCurrentArmy();
        List<Unit> divisions = army.getChildren();

        if (divisions.isEmpty()) {
            showError("Erreur", "Ajoutez d'abord une division !");
            return;
        }

        ChoiceDialog<String> divisionDialog = new ChoiceDialog<>();
        for (Unit div : divisions) {
            divisionDialog.getItems().add(div.getName());
        }
        divisionDialog.setSelectedItem(divisions.get(0).getName());
        divisionDialog.setTitle("Ajouter une escouade");
        divisionDialog.setHeaderText("Sélection de la division");
        divisionDialog.setContentText("Division:");

        Optional<String> divisionResult = divisionDialog.showAndWait();
        if (divisionResult.isEmpty()) return;

        Division selectedDivision = null;
        for (Unit div : divisions) {
            if (div.getName().equals(divisionResult.get())) {
                selectedDivision = (Division) div;
                break;
            }
        }

        if (selectedDivision == null || selectedDivision.isFull()) {
            showError("Erreur", "Division pleine ou introuvable !");
            return;
        }

        TextInputDialog nameDialog = new TextInputDialog("Escouade Faucon");
        nameDialog.setTitle("Ajouter une escouade");
        nameDialog.setHeaderText("Création d'une nouvelle escouade");
        nameDialog.setContentText("Nom de l'escouade:");

        Optional<String> nameResult = nameDialog.showAndWait();
        if (nameResult.isEmpty() || nameResult.get().trim().isEmpty()) return;

        TextInputDialog maxDialog = new TextInputDialog("10");
        maxDialog.setTitle("Ajouter une escouade");
        maxDialog.setHeaderText("Configuration de l'escouade");
        maxDialog.setContentText("Nombre maximum de membres:");

        Optional<String> maxResult = maxDialog.showAndWait();
        int maxMembers = 10;
        if (maxResult.isPresent()) {
            try {
                maxMembers = Integer.parseInt(maxResult.get());
            } catch (NumberFormatException e) {
                showError("Erreur", "Nombre invalide, utilisation de la valeur par défaut (10)");
            }
        }

        Squad squad = new Squad(nameResult.get(), maxMembers);
        selectedDivision.add(squad);

        refresh();

        view.getAddCharacterButton().setDisable(false);

        showInfo("Succès", "Escouade '" + squad.getName() + "' ajoutée avec succès !");
    }

    private void addCharacter() {
        if (!model.hasArmy()) {
            showError("Erreur", "Créez d'abord une armée !");
            return;
        }

        if (model.getCharacters().isEmpty()) {
            showError("Erreur", "Aucun personnage disponible !");
            return;
        }

        List<Squad> allSquads = new ArrayList<>();
        Army army = model.getCurrentArmy();
        for (Unit division : army.getChildren()) {
            for (Unit squad : division.getChildren()) {
                allSquads.add((Squad) squad);
            }
        }

        if (allSquads.isEmpty()) {
            showError("Erreur", "Ajoutez d'abord une escouade !");
            return;
        }

        ChoiceDialog<String> squadDialog = new ChoiceDialog<>();
        for (Squad squad : allSquads) {
            squadDialog.getItems().add(squad.getHierarchyPath() +
                    " [" + squad.getMemberCount() + "/" + squad.getMaxMembers() + "]");
        }
        squadDialog.setSelectedItem(squadDialog.getItems().get(0));
        squadDialog.setTitle("Ajouter un personnage");
        squadDialog.setHeaderText("Sélection de l'escouade");
        squadDialog.setContentText("Escouade:");

        Optional<String> squadResult = squadDialog.showAndWait();
        if (squadResult.isEmpty()) return;

        Squad selectedSquad = null;
        String selectedSquadPath = squadResult.get().split(" \\[")[0];
        for (Squad squad : allSquads) {
            if (squad.getHierarchyPath().equals(selectedSquadPath)) {
                selectedSquad = squad;
                break;
            }
        }

        if (selectedSquad == null || selectedSquad.isFull()) {
            showError("Erreur", "Escouade pleine ou introuvable !");
            return;
        }

        ChoiceDialog<String> characterDialog = new ChoiceDialog<>();
        for (Character character : model.getCharacters()) {
            characterDialog.getItems().add(character.getName() + " (⚡ " + character.getPowerLevel() + ")");
        }
        characterDialog.setSelectedItem(characterDialog.getItems().get(0));
        characterDialog.setTitle("Ajouter un personnage");
        characterDialog.setHeaderText("Sélection du personnage");
        characterDialog.setContentText("Personnage:");

        Optional<String> characterResult = characterDialog.showAndWait();
        if (characterResult.isEmpty()) return;

        String selectedCharacterName = characterResult.get().split(" \\(")[0];
        Character selectedCharacter = model.findCharacter(selectedCharacterName);

        if (selectedCharacter == null) {
            showError("Erreur", "Personnage introuvable !");
            return;
        }

        CharacterUnit characterUnit = new CharacterUnit(selectedCharacter);
        selectedSquad.add(characterUnit);

        refresh();

        showInfo("Succès", "Personnage '" + selectedCharacter.getName() +
                "' ajouté à l'escouade '" + selectedSquad.getName() + "' !");
    }

    private void removeSelected() {
        TreeItem<String> selected = view.getHierarchyTree().getSelectionModel().getSelectedItem();

        if (selected == null || selected == view.getHierarchyTree().getRoot()) {
            showError("Erreur", "Sélectionnez un élément à retirer !");
            return;
        }

        if (!showConfirmation("Confirmation",
                "Êtes-vous sûr de vouloir retirer '" + selected.getValue() + "' ?")) {
            return;
        }

        // TODO: Implémenter la suppression réelle dans la hiérarchie
        showInfo("Information", "Fonctionnalité de suppression à implémenter complètement");

        refresh();
    }

    public void refresh() {
        TreeItem<String> root;

        if (!model.hasArmy()) {
            root = new TreeItem<>("🏰 Aucune armée");
            view.updateStats(0, 0);
            view.clearInfo();
        } else {
            Army army = model.getCurrentArmy();
            root = buildTreeItem(army);
            view.updateStats(army.getMemberCount(), army.getTotalPower());
        }

        root.setExpanded(true);
        view.getHierarchyTree().setRoot(root);
    }

    private TreeItem<String> buildTreeItem(Unit unit) {
        String label = unit.getSymbol() + " " + unit.getName();

        if (unit instanceof Army) {
            Army army = (Army) unit;
            label += " [" + army.getFaction() + "] - " +
                    army.getMemberCount() + " membres, " +
                    army.getTotalPower() + " puissance";
        } else if (unit instanceof Division) {
            Division division = (Division) unit;
            label += " - " + division.getMemberCount() + " membres, " +
                    division.getTotalPower() + " puissance";
        } else if (unit instanceof Squad) {
            Squad squad = (Squad) unit;
            label += " [" + squad.getMemberCount() + "/" + squad.getMaxMembers() + "] - " +
                    squad.getTotalPower() + " puissance";
        } else if (unit instanceof CharacterUnit) {
            CharacterUnit cu = (CharacterUnit) unit;
            label += " - ⚡ " + cu.getTotalPower();
        }

        TreeItem<String> item = new TreeItem<>(label);
        item.setExpanded(true);

        if (unit.isComposite()) {
            for (Unit child : unit.getChildren()) {
                item.getChildren().add(buildTreeItem(child));
            }
        }

        return item;
    }

    private void displayNodeInfo(TreeItem<String> node) {
        String info = "Élément sélectionné:\n" + node.getValue() + "\n\n";

        if (node == view.getHierarchyTree().getRoot() && model.hasArmy()) {
            Army army = model.getCurrentArmy();
            info += "Type: Armée\n";
            info += "Faction: " + army.getFaction() + "\n";
            info += "Divisions: " + army.getChildren().size() + "/" + army.getMaxDivisions() + "\n";
            info += "Membres totaux: " + army.getMemberCount() + "\n";
            info += "Puissance totale: " + army.getTotalPower() + "\n";
        } else {
            info += "Chemin: " + getNodePath(node) + "\n";
        }

        view.setInfo(info);
    }

    private String getNodePath(TreeItem<String> node) {
        if (node == null || node.getParent() == null) {
            return node != null ? node.getValue() : "";
        }
        return getNodePath(node.getParent()) + " → " + node.getValue();
    }

    private void expandAll() {
        expandTreeItem(view.getHierarchyTree().getRoot());
    }

    private void expandTreeItem(TreeItem<String> item) {
        if (item != null && !item.isLeaf()) {
            item.setExpanded(true);
            for (TreeItem<String> child : item.getChildren()) {
                expandTreeItem(child);
            }
        }
    }

    private void collapseAll() {
        collapseTreeItem(view.getHierarchyTree().getRoot());
        view.getHierarchyTree().getRoot().setExpanded(true);
    }

    private void collapseTreeItem(TreeItem<String> item) {
        if (item != null && !item.isLeaf()) {
            item.setExpanded(false);
            for (TreeItem<String> child : item.getChildren()) {
                collapseTreeItem(child);
            }
        }
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private boolean showConfirmation(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }
}