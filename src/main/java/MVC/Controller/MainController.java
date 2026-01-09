package main.java.MVC.Controller;

import main.java.MVC.Model.GameModel;
import main.java.MVC.View.MainView;
import javafx.scene.control.MenuItem;

public class MainController {
    private GameModel model;
    private MainView view;

    private CharacterController characterController;
    private CombatController combatController;
    private HierarchyController hierarchyController;

    public MainController(GameModel model, MainView view) {
        this.model = model;
        this.view = view;

        initializeSubControllers();

        setupListeners();

        view.setStatus("Bienvenue dans le Générateur de Personnages RPG !");
    }

    private void initializeSubControllers() {
        characterController = new CharacterController(
                model,
                view.getCharacterListView(),
                view.getCharacterFormView()
        );

        combatController = new CombatController(
                model,
                view.getCombatView()
        );

        hierarchyController = new HierarchyController(
                model,
                view.getHierarchyView()
        );
    }

    private void setupListeners() {
        setupMenuListeners();
        setupToolBarListeners();
        setupTabListeners();
    }

    private void setupMenuListeners() {

        MenuItem newItem = (MenuItem) view.getMenuBar().getMenus().get(0).getItems().get(0);
        newItem.setOnAction(e -> {
            view.getTabPane().getSelectionModel().select(1); // Onglet création
            view.setStatus("Création d'un nouveau personnage...");
        });

        MenuItem saveItem = (MenuItem) view.getMenuBar().getMenus().get(0).getItems().get(2);
        saveItem.setOnAction(e -> handleSave());

        MenuItem exitItem = (MenuItem) view.getMenuBar().getMenus().get(0).getItems().get(4);
        exitItem.setOnAction(e -> handleExit());

        MenuItem deleteItem = (MenuItem) view.getMenuBar().getMenus().get(1).getItems().get(0);
        deleteItem.setOnAction(e -> characterController.deleteSelectedCharacter());

        MenuItem preferencesItem = (MenuItem) view.getMenuBar().getMenus().get(1).getItems().get(2);
        preferencesItem.setOnAction(e -> showPreferences());

        MenuItem refreshItem = (MenuItem) view.getMenuBar().getMenus().get(2).getItems().get(0);
        refreshItem.setOnAction(e -> {
            characterController.refreshCharacterList();
            view.setStatus("Liste rafraîchie");
        });

        MenuItem aboutItem = (MenuItem) view.getMenuBar().getMenus().get(3).getItems().get(1);
        aboutItem.setOnAction(e -> showAbout());

        MenuItem helpItem = (MenuItem) view.getMenuBar().getMenus().get(3).getItems().get(0);
        helpItem.setOnAction(e -> showHelp());
    }

    private void setupToolBarListeners() {

        view.getToolBar().getItems().get(0).setOnMouseClicked(e -> {
            view.getTabPane().getSelectionModel().select(1);
        });

        view.getToolBar().getItems().get(1).setOnMouseClicked(e -> handleSave());

        view.getToolBar().getItems().get(2).setOnMouseClicked(e ->
                characterController.deleteSelectedCharacter()
        );

        view.getToolBar().getItems().get(4).setOnMouseClicked(e ->
                characterController.refreshCharacterList()
        );

        view.getToolBar().getItems().get(5).setOnMouseClicked(e -> {
            view.getTabPane().getSelectionModel().select(2);
        });

        view.getToolBar().getItems().get(7).setOnMouseClicked(e -> showPreferences());

        view.getToolBar().getItems().get(8).setOnMouseClicked(e -> showHelp());
    }

    private void setupTabListeners() {
        view.getTabPane().getSelectionModel().selectedIndexProperty().addListener((obs, oldVal, newVal) -> {
            switch (newVal.intValue()) {
                case 0:
                    view.setStatus("Liste des personnages");
                    characterController.refreshCharacterList();
                    break;
                case 1:
                    view.setStatus("Création de personnage");
                    break;
                case 2:
                    view.setStatus("Mode combat");
                    combatController.refreshCombatants();
                    break;
                case 3:
                    view.setStatus("Gestion de la hiérarchie");
                    hierarchyController.refresh();
                    break;
            }
        });
    }

    private void handleSave() {
        try {
            // TODO: Implémenter la sauvegarde dans un fichier
            view.showInfo("Sauvegarde", "Fonctionnalité de sauvegarde à implémenter");
            view.setStatus("Données sauvegardées");
        } catch (Exception e) {
            view.showError("Erreur", "Impossible de sauvegarder: " + e.getMessage());
        }
    }

    private void handleExit() {
        if (view.showConfirmation("Quitter", "Êtes-vous sûr de vouloir quitter l'application ?")) {
            System.exit(0);
        }
    }

    private void showPreferences() {
        javafx.scene.control.Dialog<javafx.scene.control.ButtonType> dialog = new javafx.scene.control.Dialog<>();
        dialog.setTitle(" Paramètres du jeu");
        dialog.setHeaderText(" Configuration des règles de jeu");

        // Contenu
        javafx.scene.layout.GridPane grid = new javafx.scene.layout.GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20));

        javafx.scene.control.TextField maxStatsField = new javafx.scene.control.TextField(
                String.valueOf(model.getSettings().getMaxStatPoints())
        );
        javafx.scene.control.TextField minStatField = new javafx.scene.control.TextField(
                String.valueOf(model.getSettings().getMinStatValue())
        );
        javafx.scene.control.TextField maxStatField = new javafx.scene.control.TextField(
                String.valueOf(model.getSettings().getMaxStatValue())
        );

        grid.add(new javafx.scene.control.Label("Maximum de points total:"), 0, 0);
        grid.add(maxStatsField, 1, 0);
        grid.add(new javafx.scene.control.Label("Minimum par stat:"), 0, 1);
        grid.add(minStatField, 1, 1);
        grid.add(new javafx.scene.control.Label("Maximum par stat:"), 0, 2);
        grid.add(maxStatField, 1, 2);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(
                javafx.scene.control.ButtonType.OK,
                javafx.scene.control.ButtonType.CANCEL
        );

        java.util.Optional<javafx.scene.control.ButtonType> result = dialog.showAndWait();

        if (result.isPresent() && result.get() == javafx.scene.control.ButtonType.OK) {
            try {
                model.getSettings().setMaxStatPoints(Integer.parseInt(maxStatsField.getText()));
                model.getSettings().setMinStatValue(Integer.parseInt(minStatField.getText()));
                model.getSettings().setMaxStatValue(Integer.parseInt(maxStatField.getText()));
                view.showInfo("Paramètres", "Paramètres mis à jour avec succès !");
                view.setStatus("Paramètres mis à jour");
            } catch (Exception e) {
                view.showError("Erreur", "Valeurs invalides: " + e.getMessage());
            }
        }
    }

    private void showHelp() {
        String helpText = """
            ╔═══════════════════════════════════════════════════════════════╗
            ║              AIDE - GÉNÉRATEUR DE PERSONNAGES RPG             ║
            ╚═══════════════════════════════════════════════════════════════╝
            
             LISTE DES PERSONNAGES
            - Visualisez tous vos personnages créés
            - Triez par nom, puissance, statistiques
            - Recherchez un personnage spécifique
            - Supprimez ou modifiez des personnages
            
             CRÉER UN PERSONNAGE
            - Définissez un nom unique
            - Ajustez les points de vie et statistiques
            - Ajoutez des capacités spéciales
            - Générez des valeurs aléatoires
            
             COMBAT
            - Sélectionnez deux combattants
            - Utilisez différentes actions (attaque, défense, capacités)
            - Consultez le journal de combat
            - Rejouez ou annulez des actions
            
             HIÉRARCHIE
            - Créez une armée complète
            - Organisez en divisions et escouades
            - Ajoutez des personnages aux escouades
            - Visualisez la structure complète
            
             PARAMÈTRES
            - Configurez les limites de statistiques
            - Changez le mode de validation
            - Personnalisez les règles du jeu
            """;

        view.showInfo("Aide", helpText);
    }

    private void showAbout() {
        String aboutText = """
            ╔═══════════════════════════════════════════════════════════════╗
            ║        GÉNÉRATEUR DE PERSONNAGES - JEU DE RÔLE               ║
            ╚═══════════════════════════════════════════════════════════════╝
            
            Version: 1.0
            
            Application JavaFX utilisant le pattern MVC avec:
            ✓ Builder Pattern - Création de personnages
            ✓ Decorator Pattern - Capacités spéciales
            ✓ Singleton Pattern - Configuration globale
            ✓ DAO Pattern - Persistance des données
            ✓ Command Pattern - Actions de combat
            ✓ Composite Pattern - Hiérarchie d'unités
            ✓ Chain of Responsibility - Validation
            
            """;

        view.showInfo("À propos", aboutText);
    }

    public GameModel getModel() {
        return model;
    }

    public MainView getView() {
        return view;
    }

    public CharacterController getCharacterController() {
        return characterController;
    }

    public CombatController getCombatController() {
        return combatController;
    }

    public HierarchyController getHierarchyController() {
        return hierarchyController;
    }
}