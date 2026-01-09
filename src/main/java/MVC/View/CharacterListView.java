package main.java.MVC.View;

import main.java.Core.Character;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class CharacterListView {
    private VBox root;
    private TableView<Character> characterTable;
    private TextField searchField;
    private ComboBox<String> sortComboBox;
    private Label countLabel;
    private Button deleteButton;
    private Button editButton;
    private Button viewButton;

    public CharacterListView() {
        initializeComponents();
        layoutComponents();
        styleComponents();
    }

    private void initializeComponents() {
        root = new VBox(10);
        root.setPadding(new Insets(15));

        characterTable = new TableView<>();
        characterTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Character, String> nameCol = new TableColumn<>("Nom");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setMinWidth(150);

        TableColumn<Character, Integer> healthCol = new TableColumn<>("PV");
        healthCol.setCellValueFactory(new PropertyValueFactory<>("health"));
        healthCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Character, Integer> strengthCol = new TableColumn<>("Force");
        strengthCol.setCellValueFactory(new PropertyValueFactory<>("strength"));
        strengthCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Character, Integer> agilityCol = new TableColumn<>("Agilité");
        agilityCol.setCellValueFactory(new PropertyValueFactory<>("agility"));
        agilityCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Character, Integer> intelligenceCol = new TableColumn<>("Intelligence");
        intelligenceCol.setCellValueFactory(new PropertyValueFactory<>("intelligence"));
        intelligenceCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Character, Integer> luckCol = new TableColumn<>("Chance");
        luckCol.setCellValueFactory(new PropertyValueFactory<>("luck"));
        luckCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Character, Integer> charismaCol = new TableColumn<>("Charisme");
        charismaCol.setCellValueFactory(new PropertyValueFactory<>("charisma"));
        charismaCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Character, Integer> powerCol = new TableColumn<>("Puissance");
        powerCol.setCellValueFactory(new PropertyValueFactory<>("powerLevel"));
        powerCol.setStyle("-fx-alignment: CENTER; -fx-font-weight: bold;");

        characterTable.getColumns().addAll(
                nameCol, healthCol, strengthCol, agilityCol,
                intelligenceCol, luckCol, charismaCol, powerCol
        );

        searchField = new TextField();
        searchField.setPromptText("🔍 Rechercher un personnage...");
        searchField.setPrefWidth(300);

        sortComboBox = new ComboBox<>();
        sortComboBox.getItems().addAll(
                "Nom (A-Z)", "Nom (Z-A)",
                "Puissance (Croissant)", "Puissance (Décroissant)",
                "PV (Croissant)", "PV (Décroissant)"
        );
        sortComboBox.setValue("Nom (A-Z)");
        sortComboBox.setPrefWidth(200);

        countLabel = new Label("0 personnage(s)");
        countLabel.setFont(Font.font("System", FontWeight.BOLD, 12));

        deleteButton = new Button("🗑️ Supprimer");
        editButton = new Button("✏️ Modifier");
        viewButton = new Button("👁️ Voir détails");

        deleteButton.setDisable(true);
        editButton.setDisable(true);
        viewButton.setDisable(true);
    }

    private void layoutComponents() {
        Label titleLabel = new Label("Liste des Personnages");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 20));

        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.getChildren().addAll(
                new Label("Recherche:"), searchField,
                new Label("Tri:"), sortComboBox,
                countLabel
        );

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.getChildren().addAll(viewButton, editButton, deleteButton);

        VBox.setVgrow(characterTable, Priority.ALWAYS);
        root.getChildren().addAll(titleLabel, searchBox, characterTable, buttonBox);
    }

    private void styleComponents() {
        searchField.setStyle("-fx-background-radius: 15; -fx-padding: 5 10;");

        deleteButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold;");
        editButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        viewButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");

        characterTable.setStyle("-fx-selection-bar: #2196F3; -fx-selection-bar-non-focused: #BBDEFB;");
    }

    public VBox getRoot() { return root; }
    public TableView<Character> getCharacterTable() { return characterTable; }
    public TextField getSearchField() { return searchField; }
    public ComboBox<String> getSortComboBox() { return sortComboBox; }
    public Label getCountLabel() { return countLabel; }
    public Button getDeleteButton() { return deleteButton; }
    public Button getEditButton() { return editButton; }
    public Button getViewButton() { return viewButton; }

    public void updateCount(int count) {
        countLabel.setText(count + " personnage(s)");
    }

    public void updateButtonStates(boolean hasSelection) {
        deleteButton.setDisable(!hasSelection);
        editButton.setDisable(!hasSelection);
        viewButton.setDisable(!hasSelection);
    }
}