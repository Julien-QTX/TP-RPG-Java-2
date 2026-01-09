package main.java.MVC.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class HierarchyView {
    private BorderPane root;

    private TreeView<String> hierarchyTree;

    private Button createArmyButton;
    private Button addDivisionButton;
    private Button addSquadButton;
    private Button addCharacterButton;
    private Button removeButton;
    private Button expandAllButton;
    private Button collapseAllButton;

    private TextArea infoArea;

    private Label totalMembersLabel;
    private Label totalPowerLabel;

    public HierarchyView() {
        initializeComponents();
        layoutComponents();
        styleComponents();
    }

    private void initializeComponents() {
        root = new BorderPane();
        root.setPadding(new Insets(15));

        TreeItem<String> rootItem = new TreeItem<>("🏰 Aucune armée");
        rootItem.setExpanded(true);

        hierarchyTree = new TreeView<>(rootItem);
        hierarchyTree.setShowRoot(true);
        hierarchyTree.setPrefWidth(400);

        createArmyButton = new Button("🏰 Créer une armée");
        addDivisionButton = new Button("🛡️ Ajouter une division");
        addSquadButton = new Button("⚔️ Ajouter une escouade");
        addCharacterButton = new Button("👤 Ajouter un personnage");
        removeButton = new Button("🗑️ Retirer");
        expandAllButton = new Button("⬇️ Tout déplier");
        collapseAllButton = new Button("⬆️ Tout replier");

        addDivisionButton.setDisable(true);
        addSquadButton.setDisable(true);
        addCharacterButton.setDisable(true);
        removeButton.setDisable(true);

        infoArea = new TextArea();
        infoArea.setEditable(false);
        infoArea.setWrapText(true);
        infoArea.setPrefHeight(200);
        infoArea.setPromptText("Sélectionnez un élément pour voir les détails...");

        totalMembersLabel = new Label("Membres totaux: 0");
        totalMembersLabel.setFont(Font.font("System", FontWeight.BOLD, 14));

        totalPowerLabel = new Label("Puissance totale: 0");
        totalPowerLabel.setFont(Font.font("System", FontWeight.BOLD, 14));
    }

    private void layoutComponents() {
        Label titleLabel = new Label("🏰 Gestion Hiérarchique des Unités");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 24));

        VBox createButtonsBox = new VBox(10);
        createButtonsBox.setAlignment(Pos.TOP_CENTER);
        createButtonsBox.setPadding(new Insets(10));
        createButtonsBox.getChildren().addAll(
                new Label("Créer:"),
                createArmyButton,
                addDivisionButton,
                addSquadButton,
                addCharacterButton,
                new Separator(),
                removeButton
        );

        HBox displayButtonsBox = new HBox(10);
        displayButtonsBox.setAlignment(Pos.CENTER);
        displayButtonsBox.getChildren().addAll(expandAllButton, collapseAllButton);

        VBox treeBox = new VBox(10);
        treeBox.getChildren().addAll(
                new Label("Structure hiérarchique:"),
                hierarchyTree,
                displayButtonsBox
        );
        VBox.setVgrow(hierarchyTree, Priority.ALWAYS);

        VBox infoBox = new VBox(10);
        infoBox.getChildren().addAll(
                new Label("Informations détaillées:"),
                infoArea
        );
        VBox.setVgrow(infoArea, Priority.ALWAYS);

        HBox statsBox = new HBox(30);
        statsBox.setAlignment(Pos.CENTER);
        statsBox.setPadding(new Insets(10));
        statsBox.setStyle("-fx-background-color: white; -fx-border-color: #e0e0e0; -fx-border-radius: 5; -fx-background-radius: 5;");
        statsBox.getChildren().addAll(totalMembersLabel, totalPowerLabel);

        HBox leftBox = new HBox(10);
        leftBox.getChildren().addAll(treeBox, createButtonsBox);
        HBox.setHgrow(treeBox, Priority.ALWAYS);

        VBox centerBox = new VBox(15);
        centerBox.getChildren().addAll(leftBox, infoBox, statsBox);
        VBox.setVgrow(leftBox, Priority.ALWAYS);

        VBox topBox = new VBox(15);
        topBox.getChildren().add(titleLabel);

        root.setTop(topBox);
        root.setCenter(centerBox);
    }

    private void styleComponents() {
        root.setStyle("-fx-background-color: #f5f5f5;");

        createArmyButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        addDivisionButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        addSquadButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        addCharacterButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        removeButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold;");
    }

    public void updateStats(int members, int power) {
        totalMembersLabel.setText("Membres totaux: " + members);
        totalPowerLabel.setText("Puissance totale: " + power);
    }

    public void setInfo(String info) {
        infoArea.setText(info);
    }

    public void clearInfo() {
        infoArea.clear();
    }

    public BorderPane getRoot() { return root; }
    public TreeView<String> getHierarchyTree() { return hierarchyTree; }
    public Button getCreateArmyButton() { return createArmyButton; }
    public Button getAddDivisionButton() { return addDivisionButton; }
    public Button getAddSquadButton() { return addSquadButton; }
    public Button getAddCharacterButton() { return addCharacterButton; }
    public Button getRemoveButton() { return removeButton; }
    public Button getExpandAllButton() { return expandAllButton; }
    public Button getCollapseAllButton() { return collapseAllButton; }
}