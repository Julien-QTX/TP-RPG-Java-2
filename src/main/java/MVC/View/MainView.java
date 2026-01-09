package main.java.MVC.View;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class MainView {
    private BorderPane root;
    private TabPane tabPane;

    private CharacterListView characterListView;
    private CharacterFormView characterFormView;
    private CombatView combatView;
    private HierarchyView hierarchyView;

    private MenuBar menuBar;
    private ToolBar toolBar;
    private Label statusLabel;

    public MainView() {
        initializeComponents();
        layoutComponents();
        styleComponents();
    }

    private void initializeComponents() {
        root = new BorderPane();
        tabPane = new TabPane();

        characterListView = new CharacterListView();
        characterFormView = new CharacterFormView();
        combatView = new CombatView();
        hierarchyView = new HierarchyView();

        menuBar = createMenuBar();

        toolBar = createToolBar();

        statusLabel = new Label("Prêt");
        statusLabel.setPadding(new Insets(5, 10, 5, 10));
    }

    private void layoutComponents() {
        Tab listTab = new Tab("📋 Liste des personnages", characterListView.getRoot());
        Tab createTab = new Tab("➕ Créer un personnage", characterFormView.getRoot());
        Tab combatTab = new Tab("⚔️ Combat", combatView.getRoot());
        Tab hierarchyTab = new Tab("🏰 Hiérarchie", hierarchyView.getRoot());

        listTab.setClosable(false);
        createTab.setClosable(false);
        combatTab.setClosable(false);
        hierarchyTab.setClosable(false);

        tabPane.getTabs().addAll(listTab, createTab, combatTab, hierarchyTab);

        VBox topContainer = new VBox(menuBar, toolBar);
        root.setTop(topContainer);
        root.setCenter(tabPane);
        root.setBottom(statusLabel);
    }

    private void styleComponents() {
        root.setStyle("-fx-background-color: #f5f5f5;");
        statusLabel.setStyle("-fx-background-color: #e0e0e0; -fx-border-color: #cccccc; -fx-border-width: 1 0 0 0;");
        tabPane.setStyle("-fx-background-color: white;");
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("Fichier");
        MenuItem newItem = new MenuItem("Nouveau personnage");
        MenuItem openItem = new MenuItem("Ouvrir...");
        MenuItem saveItem = new MenuItem("Sauvegarder");
        MenuItem exitItem = new MenuItem("Quitter");
        fileMenu.getItems().addAll(newItem, openItem, saveItem, new SeparatorMenuItem(), exitItem);

        Menu editMenu = new Menu("Edition");
        MenuItem deleteItem = new MenuItem("Supprimer");
        MenuItem preferencesItem = new MenuItem("Préférences");
        editMenu.getItems().addAll(deleteItem, new SeparatorMenuItem(), preferencesItem);

        Menu viewMenu = new Menu("Affichage");
        MenuItem refreshItem = new MenuItem("Rafraîchir");
        CheckMenuItem showStatsItem = new CheckMenuItem("Afficher les statistiques");
        showStatsItem.setSelected(true);
        viewMenu.getItems().addAll(refreshItem, new SeparatorMenuItem(), showStatsItem);

        Menu helpMenu = new Menu("Aide");
        MenuItem aboutItem = new MenuItem("À propos");
        MenuItem helpItem = new MenuItem("Documentation");
        helpMenu.getItems().addAll(helpItem, aboutItem);

        menuBar.getMenus().addAll(fileMenu, editMenu, viewMenu, helpMenu);

        return menuBar;
    }

    private ToolBar createToolBar() {
        ToolBar toolBar = new ToolBar();

        Button newBtn = new Button("➕ Nouveau");
        Button saveBtn = new Button("💾 Sauvegarder");
        Button deleteBtn = new Button("🗑️ Supprimer");
        Button refreshBtn = new Button("🔄 Rafraîchir");
        Button combatBtn = new Button("⚔️ Combat");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button settingsBtn = new Button("⚙️ Paramètres");
        Button helpBtn = new Button("❓ Aide");

        toolBar.getItems().addAll(
                newBtn, saveBtn, deleteBtn, new Separator(), refreshBtn, combatBtn,
                spacer, settingsBtn, helpBtn
        );

        return toolBar;
    }

    public BorderPane getRoot() { return root; }
    public TabPane getTabPane() { return tabPane; }
    public CharacterListView getCharacterListView() { return characterListView; }
    public CharacterFormView getCharacterFormView() { return characterFormView; }
    public CombatView getCombatView() { return combatView; }
    public HierarchyView getHierarchyView() { return hierarchyView; }
    public MenuBar getMenuBar() { return menuBar; }
    public ToolBar getToolBar() { return toolBar; }

    public void setStatus(String message) {
        statusLabel.setText(message);
    }

    public void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public boolean showConfirmation(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }
}