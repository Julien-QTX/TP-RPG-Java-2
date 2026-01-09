package main.java.MVC.View;

import main.java.Core.Character;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class CombatView {
    private BorderPane root;

    private ComboBox<Character> fighter1ComboBox;
    private ComboBox<Character> fighter2ComboBox;

    private VBox fighter1InfoBox;
    private VBox fighter2InfoBox;

    private TextArea combatLogArea;

    private Button startCombatButton;
    private Button fighter1AttackButton;
    private Button fighter2AttackButton;
    private Button fighter1DefendButton;
    private Button fighter2DefendButton;
    private Button useAbilityButton;
    private Button healButton;
    private Button undoButton;
    private Button replayButton;
    private Button endCombatButton;

    private Label turnCountLabel;
    private Label actionCountLabel;

    public CombatView() {
        initializeComponents();
        layoutComponents();
        styleComponents();
    }

    private void initializeComponents() {
        root = new BorderPane();
        root.setPadding(new Insets(15));

        fighter1ComboBox = new ComboBox<>();
        fighter1ComboBox.setPromptText("Choisir combattant 1...");
        fighter1ComboBox.setPrefWidth(250);

        fighter2ComboBox = new ComboBox<>();
        fighter2ComboBox.setPromptText("Choisir combattant 2...");
        fighter2ComboBox.setPrefWidth(250);

        fighter1InfoBox = createFighterInfoBox("Combattant 1");
        fighter2InfoBox = createFighterInfoBox("Combattant 2");

        combatLogArea = new TextArea();
        combatLogArea.setEditable(false);
        combatLogArea.setWrapText(true);
        combatLogArea.setFont(Font.font("Monospaced", 12));
        combatLogArea.setPrefHeight(300);

        startCombatButton = new Button("⚔️ Démarrer le combat");
        startCombatButton.setPrefWidth(200);
        startCombatButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14; -fx-font-weight: bold;");

        fighter1AttackButton = new Button("️ Attaquer");
        fighter2AttackButton = new Button(" Attaquer");
        fighter1DefendButton = new Button(" Défendre");
        fighter2DefendButton = new Button(" Défendre");
        useAbilityButton = new Button(" Capacité spéciale");
        healButton = new Button(" Soigner");
        undoButton = new Button(" Annuler");
        replayButton = new Button(" Rejouer");
        endCombatButton = new Button(" Terminer");

        disableActionButtons(true);

        turnCountLabel = new Label("Tour: 0");
        turnCountLabel.setFont(Font.font("System", FontWeight.BOLD, 14));

        actionCountLabel = new Label("Actions: 0");
        actionCountLabel.setFont(Font.font("System", FontWeight.BOLD, 14));
    }

    private VBox createFighterInfoBox(String title) {
        VBox box = new VBox(5);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: white; -fx-border-color: #2196F3; -fx-border-width: 2; -fx-border-radius: 5; -fx-background-radius: 5;");
        box.setPrefWidth(250);

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        titleLabel.setStyle("-fx-text-fill: #2196F3;");

        Label nameLabel = new Label("Nom: -");
        Label healthLabel = new Label("PV: -");
        Label powerLabel = new Label("Puissance: -");

        box.getChildren().addAll(titleLabel, new Separator(), nameLabel, healthLabel, powerLabel);

        return box;
    }

    private void layoutComponents() {
        Label titleLabel = new Label(" Système de Combat Avancé");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 24));

        HBox selectionBox = new HBox(20);
        selectionBox.setAlignment(Pos.CENTER);
        selectionBox.getChildren().addAll(
                fighter1ComboBox,
                new Label("VS"),
                fighter2ComboBox,
                startCombatButton
        );

        VBox headerBox = new VBox(15);
        headerBox.setAlignment(Pos.CENTER);
        headerBox.getChildren().addAll(titleLabel, selectionBox);

        HBox fightersBox = new HBox(30);
        fightersBox.setAlignment(Pos.CENTER);
        fightersBox.getChildren().addAll(fighter1InfoBox, fighter2InfoBox);

        VBox fighter1Actions = new VBox(5);
        fighter1Actions.setAlignment(Pos.CENTER);
        Label f1Label = new Label("Actions Combattant 1:");
        f1Label.setFont(Font.font("System", FontWeight.BOLD, 12));
        fighter1Actions.getChildren().addAll(f1Label, fighter1AttackButton, fighter1DefendButton);

        VBox fighter2Actions = new VBox(5);
        fighter2Actions.setAlignment(Pos.CENTER);
        Label f2Label = new Label("Actions Combattant 2:");
        f2Label.setFont(Font.font("System", FontWeight.BOLD, 12));
        fighter2Actions.getChildren().addAll(f2Label, fighter2AttackButton, fighter2DefendButton);

        VBox commonActions = new VBox(5);
        commonActions.setAlignment(Pos.CENTER);
        Label commonLabel = new Label("Actions communes:");
        commonLabel.setFont(Font.font("System", FontWeight.BOLD, 12));
        commonActions.getChildren().addAll(commonLabel, useAbilityButton, healButton);

        HBox actionsBox = new HBox(20);
        actionsBox.setAlignment(Pos.CENTER);
        actionsBox.setPadding(new Insets(10));
        actionsBox.getChildren().addAll(fighter1Actions, commonActions, fighter2Actions);

        VBox logBox = new VBox(5);
        Label logLabel = new Label("📜 Journal de combat:");
        logLabel.setFont(Font.font("System", FontWeight.BOLD, 14));
        logBox.getChildren().addAll(logLabel, combatLogArea);

        HBox statsBox = new HBox(30);
        statsBox.setAlignment(Pos.CENTER);
        statsBox.getChildren().addAll(turnCountLabel, actionCountLabel);

        HBox controlsBox = new HBox(10);
        controlsBox.setAlignment(Pos.CENTER);
        controlsBox.getChildren().addAll(undoButton, replayButton, endCombatButton);

        VBox bottomBox = new VBox(10);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.getChildren().addAll(statsBox, controlsBox);

        VBox centerContent = new VBox(15);
        centerContent.getChildren().addAll(fightersBox, actionsBox, logBox);

        root.setTop(headerBox);
        root.setCenter(centerContent);
        root.setBottom(bottomBox);

        BorderPane.setMargin(headerBox, new Insets(0, 0, 15, 0));
        BorderPane.setMargin(bottomBox, new Insets(15, 0, 0, 0));
    }

    private void styleComponents() {
        root.setStyle("-fx-background-color: #f5f5f5;");

        combatLogArea.setStyle("-fx-control-inner-background: #263238; -fx-text-fill: #00ff00; -fx-font-family: 'Courier New';");

        // Style des boutons d'action
        String actionButtonStyle = "-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 15;";
        fighter1AttackButton.setStyle(actionButtonStyle);
        fighter2AttackButton.setStyle(actionButtonStyle);
        fighter1DefendButton.setStyle(actionButtonStyle);
        fighter2DefendButton.setStyle(actionButtonStyle);
        useAbilityButton.setStyle(actionButtonStyle);
        healButton.setStyle(actionButtonStyle);

        undoButton.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white; -fx-font-weight: bold;");
        replayButton.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white; -fx-font-weight: bold;");
        endCombatButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold;");
    }

    public void disableActionButtons(boolean disable) {
        fighter1AttackButton.setDisable(disable);
        fighter2AttackButton.setDisable(disable);
        fighter1DefendButton.setDisable(disable);
        fighter2DefendButton.setDisable(disable);
        useAbilityButton.setDisable(disable);
        healButton.setDisable(disable);
        undoButton.setDisable(disable);
        replayButton.setDisable(disable);
        endCombatButton.setDisable(disable);
    }

    public void addToLog(String message) {
        combatLogArea.appendText(message + "\n");
    }

    public void clearLog() {
        combatLogArea.clear();
    }

    public void updateFighterInfo(int fighterNumber, Character character) {
        VBox infoBox = (fighterNumber == 1) ? fighter1InfoBox : fighter2InfoBox;

        if (character == null) {
            ((Label) infoBox.getChildren().get(2)).setText("Nom: -");
            ((Label) infoBox.getChildren().get(3)).setText("PV: -");
            ((Label) infoBox.getChildren().get(4)).setText("Puissance: -");
        } else {
            ((Label) infoBox.getChildren().get(2)).setText("Nom: " + character.getName());
            ((Label) infoBox.getChildren().get(3)).setText("PV: " + character.getHealth());
            ((Label) infoBox.getChildren().get(4)).setText("Puissance: " + character.getPowerLevel());
        }
    }

    public void updateStats(int turn, int actions) {
        turnCountLabel.setText("Tour: " + turn);
        actionCountLabel.setText("Actions: " + actions);
    }

    public BorderPane getRoot() { return root; }
    public ComboBox<Character> getFighter1ComboBox() { return fighter1ComboBox; }
    public ComboBox<Character> getFighter2ComboBox() { return fighter2ComboBox; }
    public Button getStartCombatButton() { return startCombatButton; }
    public Button getFighter1AttackButton() { return fighter1AttackButton; }
    public Button getFighter2AttackButton() { return fighter2AttackButton; }
    public Button getFighter1DefendButton() { return fighter1DefendButton; }
    public Button getFighter2DefendButton() { return fighter2DefendButton; }
    public Button getUseAbilityButton() { return useAbilityButton; }
    public Button getHealButton() { return healButton; }
    public Button getUndoButton() { return undoButton; }
    public Button getReplayButton() { return replayButton; }
    public Button getEndCombatButton() { return endCombatButton; }
}