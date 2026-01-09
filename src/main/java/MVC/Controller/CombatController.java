package main.java.MVC.Controller;

import main.java.Command.*;
import main.java.Core.Character;
import main.java.MVC.Model.GameModel;
import main.java.MVC.View.CombatView;
import javafx.scene.control.TextInputDialog;

import java.util.Optional;

public class CombatController {
    private GameModel model;
    private CombatView view;
    private CombatInvoker combatInvoker;

    private Character fighter1;
    private Character fighter2;
    private boolean combatInProgress;

    public CombatController(GameModel model, CombatView view) {
        this.model = model;
        this.view = view;
        this.combatInvoker = new CombatInvoker();
        this.combatInProgress = false;

        setupListeners();
        refreshCombatants();
    }

    private void setupListeners() {
        view.getFighter1ComboBox().setOnAction(e -> {
            fighter1 = view.getFighter1ComboBox().getValue();
            view.updateFighterInfo(1, fighter1);
            updateStartButtonState();
        });

        view.getFighter2ComboBox().setOnAction(e -> {
            fighter2 = view.getFighter2ComboBox().getValue();
            view.updateFighterInfo(2, fighter2);
            updateStartButtonState();
        });

        view.getStartCombatButton().setOnAction(e -> startCombat());

        view.getFighter1AttackButton().setOnAction(e -> executeAttack(fighter1, fighter2));

        view.getFighter2AttackButton().setOnAction(e -> executeAttack(fighter2, fighter1));

        view.getFighter1DefendButton().setOnAction(e -> executeDefend(fighter1));

        view.getFighter2DefendButton().setOnAction(e -> executeDefend(fighter2));

        view.getUseAbilityButton().setOnAction(e -> executeSpecialAbility());

        view.getHealButton().setOnAction(e -> executeHeal());

        view.getUndoButton().setOnAction(e -> undoLastAction());

        view.getReplayButton().setOnAction(e -> replayCombat());

        view.getEndCombatButton().setOnAction(e -> endCombat());
    }

    public void refreshCombatants() {
        view.getFighter1ComboBox().getItems().clear();
        view.getFighter2ComboBox().getItems().clear();

        view.getFighter1ComboBox().getItems().addAll(model.getCharacters());
        view.getFighter2ComboBox().getItems().addAll(model.getCharacters());

        view.getFighter1ComboBox().setCellFactory(lv -> new javafx.scene.control.ListCell<Character>() {
            @Override
            protected void updateItem(Character character, boolean empty) {
                super.updateItem(character, empty);
                setText(empty || character == null ? null :
                        character.getName() + " (⚡ " + character.getPowerLevel() + ")");
            }
        });

        view.getFighter1ComboBox().setButtonCell(new javafx.scene.control.ListCell<Character>() {
            @Override
            protected void updateItem(Character character, boolean empty) {
                super.updateItem(character, empty);
                setText(empty || character == null ? null :
                        character.getName() + " (⚡ " + character.getPowerLevel() + ")");
            }
        });

        view.getFighter2ComboBox().setCellFactory(lv -> new javafx.scene.control.ListCell<Character>() {
            @Override
            protected void updateItem(Character character, boolean empty) {
                super.updateItem(character, empty);
                setText(empty || character == null ? null :
                        character.getName() + " (⚡ " + character.getPowerLevel() + ")");
            }
        });

        view.getFighter2ComboBox().setButtonCell(new javafx.scene.control.ListCell<Character>() {
            @Override
            protected void updateItem(Character character, boolean empty) {
                super.updateItem(character, empty);
                setText(empty || character == null ? null :
                        character.getName() + " (⚡ " + character.getPowerLevel() + ")");
            }
        });
    }

    private void updateStartButtonState() {
        boolean canStart = fighter1 != null && fighter2 != null &&
                !fighter1.getName().equals(fighter2.getName()) &&
                !combatInProgress;
        view.getStartCombatButton().setDisable(!canStart);
    }

    private void startCombat() {
        if (fighter1 == null || fighter2 == null) {
            showError("Erreur", "Veuillez sélectionner deux combattants !");
            return;
        }

        if (fighter1.getName().equals(fighter2.getName())) {
            showError("Erreur", "Un personnage ne peut pas combattre contre lui-même !");
            return;
        }

        combatInvoker = new CombatInvoker();
        view.clearLog();

        combatInvoker.addParticipant(fighter1);
        combatInvoker.addParticipant(fighter2);

        combatInProgress = true;
        view.disableActionButtons(false);
        view.getStartCombatButton().setDisable(true);
        view.getFighter1ComboBox().setDisable(true);
        view.getFighter2ComboBox().setDisable(true);

        view.addToLog("╔═══════════════════════════════════════════════════════════════╗");
        view.addToLog("║                    DÉBUT DU COMBAT                            ║");
        view.addToLog("╚═══════════════════════════════════════════════════════════════╝");
        view.addToLog("");
        view.addToLog("   " + fighter1.getName() + " VS " + fighter2.getName());
        view.addToLog("   " + fighter1.getName() + " : " + fighter1.getPowerLevel() + " de puissance");
        view.addToLog("   " + fighter2.getName() + " : " + fighter2.getPowerLevel() + " de puissance");
        view.addToLog("");
        view.addToLog("═══════════════════════════════════════════════════════════════");
        view.addToLog("");

        updateStats();
    }

    private void executeAttack(Character attacker, Character target) {
        if (!combatInProgress) return;

        AttackCommand command = new AttackCommand(attacker, target);
        combatInvoker.executeAction(command);

        view.addToLog("⚔️ " + command.getDescription());
        updateStats();
    }

    private void executeDefend(Character defender) {
        if (!combatInProgress) return;

        DefendCommand command = new DefendCommand(defender);
        combatInvoker.executeAction(command);

        view.addToLog(command.getDescription());
        updateStats();
    }

    private void executeSpecialAbility() {
        if (!combatInProgress) return;

        javafx.scene.control.ChoiceDialog<String> casterDialog = new javafx.scene.control.ChoiceDialog<>(
                fighter1.getName(),
                fighter1.getName(),
                fighter2.getName()
        );
        casterDialog.setTitle("Capacité spéciale");
        casterDialog.setHeaderText("Qui lance la capacité ?");
        casterDialog.setContentText("Lanceur:");

        Optional<String> casterResult = casterDialog.showAndWait();
        if (casterResult.isEmpty()) return;

        Character caster = casterResult.get().equals(fighter1.getName()) ? fighter1 : fighter2;

        TextInputDialog abilityDialog = new TextInputDialog("Boule de feu");
        abilityDialog.setTitle("Capacité spéciale");
        abilityDialog.setHeaderText("Nom de la capacité");
        abilityDialog.setContentText("Capacité:");

        Optional<String> abilityResult = abilityDialog.showAndWait();
        if (abilityResult.isEmpty()) return;

        javafx.scene.control.ChoiceDialog<String> targetDialog = new javafx.scene.control.ChoiceDialog<>(
                caster.getName().equals(fighter1.getName()) ? fighter2.getName() : fighter1.getName(),
                fighter1.getName(),
                fighter2.getName()
        );
        targetDialog.setTitle("Capacité spéciale");
        targetDialog.setHeaderText("Sur qui ?");
        targetDialog.setContentText("Cible:");

        Optional<String> targetResult = targetDialog.showAndWait();
        if (targetResult.isEmpty()) return;

        Character target = targetResult.get().equals(fighter1.getName()) ? fighter1 : fighter2;

        SpecialAbilityCommand command = new SpecialAbilityCommand(caster, target, abilityResult.get());
        combatInvoker.executeAction(command);

        view.addToLog("✨ " + command.getDescription());
        updateStats();
    }

    private void executeHeal() {
        if (!combatInProgress) return;

        javafx.scene.control.ChoiceDialog<String> healerDialog = new javafx.scene.control.ChoiceDialog<>(
                fighter1.getName(),
                fighter1.getName(),
                fighter2.getName()
        );
        healerDialog.setTitle("Soin");
        healerDialog.setHeaderText("Qui soigne ?");
        healerDialog.setContentText("Soigneur:");

        Optional<String> healerResult = healerDialog.showAndWait();
        if (healerResult.isEmpty()) return;

        Character healer = healerResult.get().equals(fighter1.getName()) ? fighter1 : fighter2;

        javafx.scene.control.ChoiceDialog<String> targetDialog = new javafx.scene.control.ChoiceDialog<>(
                healer.getName(),
                fighter1.getName(),
                fighter2.getName()
        );
        targetDialog.setTitle("Soin");
        targetDialog.setHeaderText("Qui est soigné ?");
        targetDialog.setContentText("Cible:");

        Optional<String> targetResult = targetDialog.showAndWait();
        if (targetResult.isEmpty()) return;

        Character target = targetResult.get().equals(fighter1.getName()) ? fighter1 : fighter2;

        HealCommand command = new HealCommand(healer, target);
        combatInvoker.executeAction(command);

        view.addToLog(command.getDescription());
        updateStats();
    }

    private void undoLastAction() {
        if (!combatInProgress) return;

        combatInvoker.undoLastAction();
        view.addToLog(" Dernière action annulée");
        updateStats();
    }

    private void replayCombat() {
        if (combatInvoker.getHistory().getCommandCount() == 0) {
            showInfo("Information", "Aucune action à rejouer");
            return;
        }

        view.addToLog("");
        view.addToLog("═══════════════════════════════════════════════════════════════");
        view.addToLog("  REPLAY DU COMBAT");
        view.addToLog("═══════════════════════════════════════════════════════════════");

        for (GameCommand command : combatInvoker.getHistory().getHistory()) {
            view.addToLog("   • " + command.getDescription());
        }

        view.addToLog("═══════════════════════════════════════════════════════════════");
    }

    private void endCombat() {
        if (!combatInProgress) return;

        if (!showConfirmation("Terminer", "Voulez-vous terminer ce combat ?")) {
            return;
        }

        view.addToLog("");
        view.addToLog("╔═══════════════════════════════════════════════════════════════╗");
        view.addToLog("║                     FIN DU COMBAT                             ║");
        view.addToLog("╚═══════════════════════════════════════════════════════════════╝");
        view.addToLog("");
        view.addToLog(" Statistiques finales:");
        view.addToLog("   • Tours joués: " + combatInvoker.getCurrentTurn());
        view.addToLog("   • Actions effectuées: " + combatInvoker.getHistory().getCommandCount());
        view.addToLog("");
        view.addToLog("═══════════════════════════════════════════════════════════════");

        combatInProgress = false;
        view.disableActionButtons(true);
        view.getStartCombatButton().setDisable(false);
        view.getFighter1ComboBox().setDisable(false);
        view.getFighter2ComboBox().setDisable(false);

        if (showConfirmation("Sauvegarder", "Voulez-vous sauvegarder l'historique du combat ?")) {
            String history = combatInvoker.saveHistory();
            showInfo("Historique", history);
        }
    }

    private void updateStats() {
        view.updateStats(
                combatInvoker.getCurrentTurn(),
                combatInvoker.getHistory().getCommandCount()
        );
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