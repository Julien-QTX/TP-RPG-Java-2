package main.java.MVC.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class CharacterFormView {
    private VBox root;

    private TextField nameField;
    private Spinner<Integer> healthSpinner;
    private Slider strengthSlider;
    private Slider agilitySlider;
    private Slider intelligenceSlider;
    private Slider luckSlider;
    private Slider charismaSlider;

    private Label strengthValueLabel;
    private Label agilityValueLabel;
    private Label intelligenceValueLabel;
    private Label luckValueLabel;
    private Label charismaValueLabel;
    private Label totalStatsLabel;
    private Label powerLevelLabel;

    private Button createButton;
    private Button resetButton;
    private Button randomButton;

    private CheckBox fireResistanceCheckBox;
    private CheckBox invisibilityCheckBox;
    private CheckBox telepathyCheckBox;

    private ProgressBar statsProgressBar;

    public CharacterFormView() {
        initializeComponents();
        layoutComponents();
        styleComponents();
        setupListeners();
    }

    private void initializeComponents() {
        root = new VBox(15);
        root.setPadding(new Insets(20));

        // Nom
        nameField = new TextField();
        nameField.setPromptText("Entrez le nom du personnage...");
        nameField.setPrefWidth(400);

        // Points de vie
        healthSpinner = new Spinner<>(1, 1000, 100, 10);
        healthSpinner.setEditable(true);
        healthSpinner.setPrefWidth(150);

        // Sliders pour les stats (0-100)
        strengthSlider = createStatSlider();
        agilitySlider = createStatSlider();
        intelligenceSlider = createStatSlider();
        luckSlider = createStatSlider();
        charismaSlider = createStatSlider();

        // Labels de valeurs
        strengthValueLabel = new Label("50");
        agilityValueLabel = new Label("50");
        intelligenceValueLabel = new Label("50");
        luckValueLabel = new Label("50");
        charismaValueLabel = new Label("50");

        styleValueLabel(strengthValueLabel);
        styleValueLabel(agilityValueLabel);
        styleValueLabel(intelligenceValueLabel);
        styleValueLabel(luckValueLabel);
        styleValueLabel(charismaValueLabel);

        // Labels de résumé
        totalStatsLabel = new Label("Total: 250 / 500");
        totalStatsLabel.setFont(Font.font("System", FontWeight.BOLD, 14));

        powerLevelLabel = new Label("Puissance: 350");
        powerLevelLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        powerLevelLabel.setStyle("-fx-text-fill: #4CAF50;");

        // Barre de progression
        statsProgressBar = new ProgressBar(0.5);
        statsProgressBar.setPrefWidth(400);
        statsProgressBar.setStyle("-fx-accent: #4CAF50;");

        // Capacités spéciales
        fireResistanceCheckBox = new CheckBox(" Résistance au Feu (+10 Force, +25 Puissance)");
        invisibilityCheckBox = new CheckBox(" Invisibilité (+15 Agilité, +20 Puissance)");
        telepathyCheckBox = new CheckBox(" Télépathie (+20 Intelligence, +30 Puissance)");

        // Boutons
        createButton = new Button(" Créer le personnage");
        createButton.setPrefWidth(200);
        createButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14; -fx-font-weight: bold;");

        resetButton = new Button(" Réinitialiser");
        resetButton.setPrefWidth(150);

        randomButton = new Button(" Aléatoire");
        randomButton.setPrefWidth(150);
    }

    private Slider createStatSlider() {
        Slider slider = new Slider(0, 100, 50);
        slider.setShowTickLabels(true);
        slider.setShowTickMarks(true);
        slider.setMajorTickUnit(25);
        slider.setMinorTickCount(5);
        slider.setBlockIncrement(5);
        slider.setPrefWidth(300);
        return slider;
    }

    private void styleValueLabel(Label label) {
        label.setFont(Font.font("System", FontWeight.BOLD, 14));
        label.setStyle("-fx-text-fill: #2196F3;");
        label.setPrefWidth(50);
        label.setAlignment(Pos.CENTER);
    }

    private void layoutComponents() {
        Label titleLabel = new Label("Créer un Nouveau Personnage");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 24));

        VBox basicInfoSection = createSection(" Informations de base",
                createFormRow("Nom:", nameField),
                createFormRow("Points de vie:", healthSpinner)
        );

        VBox statsSection = createSection(" Statistiques",
                createStatRow(" Force:", strengthSlider, strengthValueLabel),
                createStatRow(" Agilité:", agilitySlider, agilityValueLabel),
                createStatRow(" Intelligence:", intelligenceSlider, intelligenceValueLabel),
                createStatRow(" Chance:", luckSlider, luckValueLabel),
                createStatRow(" Charisme:", charismaSlider, charismaValueLabel),
                new Separator(),
                createProgressRow()
        );

        VBox abilitiesSection = createSection("✨ Capacités spéciales",
                fireResistanceCheckBox,
                invisibilityCheckBox,
                telepathyCheckBox
        );

        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(createButton, resetButton, randomButton);

        VBox content = new VBox(20);
        content.getChildren().addAll(
                titleLabel,
                basicInfoSection,
                statsSection,
                abilitiesSection,
                buttonBox
        );

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        root.getChildren().add(scrollPane);
    }

    private VBox createSection(String title, javafx.scene.Node... children) {
        VBox section = new VBox(10);
        section.setPadding(new Insets(15));
        section.setStyle("-fx-background-color: white; -fx-border-color: #e0e0e0; -fx-border-radius: 5; -fx-background-radius: 5;");

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));

        section.getChildren().add(titleLabel);
        section.getChildren().add(new Separator());
        section.getChildren().addAll(children);

        return section;
    }

    private HBox createFormRow(String labelText, javafx.scene.Node control) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);

        Label label = new Label(labelText);
        label.setPrefWidth(150);
        label.setFont(Font.font("System", FontWeight.NORMAL, 14));

        row.getChildren().addAll(label, control);
        return row;
    }

    private HBox createStatRow(String labelText, Slider slider, Label valueLabel) {
        HBox row = new HBox(15);
        row.setAlignment(Pos.CENTER_LEFT);

        Label label = new Label(labelText);
        label.setPrefWidth(120);
        label.setFont(Font.font("System", FontWeight.NORMAL, 14));

        row.getChildren().addAll(label, slider, valueLabel);
        return row;
    }

    private VBox createProgressRow() {
        VBox progressBox = new VBox(5);

        HBox labelsBox = new HBox(20);
        labelsBox.setAlignment(Pos.CENTER);
        labelsBox.getChildren().addAll(totalStatsLabel, powerLevelLabel);

        progressBox.getChildren().addAll(labelsBox, statsProgressBar);
        progressBox.setAlignment(Pos.CENTER);

        return progressBox;
    }

    private void styleComponents() {
        root.setStyle("-fx-background-color: #f5f5f5;");
    }

    private void setupListeners() {
        strengthSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            strengthValueLabel.setText(String.valueOf(newVal.intValue()));
            updateTotals();
        });

        agilitySlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            agilityValueLabel.setText(String.valueOf(newVal.intValue()));
            updateTotals();
        });

        intelligenceSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            intelligenceValueLabel.setText(String.valueOf(newVal.intValue()));
            updateTotals();
        });

        luckSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            luckValueLabel.setText(String.valueOf(newVal.intValue()));
            updateTotals();
        });

        charismaSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            charismaValueLabel.setText(String.valueOf(newVal.intValue()));
            updateTotals();
        });

        healthSpinner.valueProperty().addListener((obs, oldVal, newVal) -> {
            updateTotals();
        });
    }

    private void updateTotals() {
        int total = getTotalStats();
        int power = getPowerLevel();

        totalStatsLabel.setText("Total: " + total + " / 500");
        powerLevelLabel.setText("Puissance: " + power);
        statsProgressBar.setProgress(total / 500.0);

        if (total > 500) {
            totalStatsLabel.setStyle("-fx-text-fill: #f44336; -fx-font-weight: bold;");
            statsProgressBar.setStyle("-fx-accent: #f44336;");
        } else if (total > 400) {
            totalStatsLabel.setStyle("-fx-text-fill: #FF9800; -fx-font-weight: bold;");
            statsProgressBar.setStyle("-fx-accent: #FF9800;");
        } else {
            totalStatsLabel.setStyle("-fx-text-fill: #4CAF50; -fx-font-weight: bold;");
            statsProgressBar.setStyle("-fx-accent: #4CAF50;");
        }
    }

    public VBox getRoot() { return root; }
    public TextField getNameField() { return nameField; }
    public Spinner<Integer> getHealthSpinner() { return healthSpinner; }
    public Slider getStrengthSlider() { return strengthSlider; }
    public Slider getAgilitySlider() { return agilitySlider; }
    public Slider getIntelligenceSlider() { return intelligenceSlider; }
    public Slider getLuckSlider() { return luckSlider; }
    public Slider getCharismaSlider() { return charismaSlider; }
    public Button getCreateButton() { return createButton; }
    public Button getResetButton() { return resetButton; }
    public Button getRandomButton() { return randomButton; }
    public CheckBox getFireResistanceCheckBox() { return fireResistanceCheckBox; }
    public CheckBox getInvisibilityCheckBox() { return invisibilityCheckBox; }
    public CheckBox getTelepathyCheckBox() { return telepathyCheckBox; }

    public int getTotalStats() {
        return (int) (strengthSlider.getValue() + agilitySlider.getValue() +
                intelligenceSlider.getValue() + luckSlider.getValue() +
                charismaSlider.getValue());
    }

    public int getPowerLevel() {
        return healthSpinner.getValue() + getTotalStats();
    }

    public void reset() {
        nameField.clear();
        healthSpinner.getValueFactory().setValue(100);
        strengthSlider.setValue(50);
        agilitySlider.setValue(50);
        intelligenceSlider.setValue(50);
        luckSlider.setValue(50);
        charismaSlider.setValue(50);
        fireResistanceCheckBox.setSelected(false);
        invisibilityCheckBox.setSelected(false);
        telepathyCheckBox.setSelected(false);
    }

    public void randomize() {
        strengthSlider.setValue(Math.random() * 100);
        agilitySlider.setValue(Math.random() * 100);
        intelligenceSlider.setValue(Math.random() * 100);
        luckSlider.setValue(Math.random() * 100);
        charismaSlider.setValue(Math.random() * 100);
        healthSpinner.getValueFactory().setValue((int)(Math.random() * 200) + 50);
    }
}