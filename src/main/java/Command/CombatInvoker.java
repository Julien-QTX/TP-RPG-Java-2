package main.java.Command;

import main.java.Core.Character;

import java.util.ArrayList;
import java.util.List;

public class CombatInvoker {
    private CommandHistory history;
    private List<Character> participants;
    private int currentTurn;

    public CombatInvoker() {
        this.history = new CommandHistory();
        this.participants = new ArrayList<>();
        this.currentTurn = 0;
    }

    public void addParticipant(Character character) {
        participants.add(character);
        System.out.println("✓ " + character.getName() + " rejoint le combat");
    }

    public void startCombat() {
        if (participants.size() < 2) {
            System.out.println(" Il faut au moins 2 participants pour démarrer un combat");
            return;
        }

        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    DÉBUT DU COMBAT                            ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        System.out.println("Participants:");
        for (int i = 0; i < participants.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + participants.get(i).getName() +
                    " (Puissance: " + participants.get(i).getPowerLevel() + ")");
        }
        System.out.println();
    }

    public void executeAction(GameCommand command) {
        currentTurn++;
        System.out.println("\n─── Tour " + currentTurn + " ───");
        history.executeCommand(command);
    }

    public void endCombat() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                     FIN DU COMBAT                             ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        System.out.println("Total de tours: " + currentTurn);
        System.out.println("Actions effectuées: " + history.getCommandCount());
    }

    public void replayCombat() {
        history.replayAll();
    }

    public void showHistory() {
        history.displayHistory();
    }

    public void undoLastAction() {
        if (history.undo()) {
            currentTurn--;
        }
    }

    public void clearHistory() {
        history.clear();
        currentTurn = 0;
    }

    public String saveHistory() {
        return history.saveToString();
    }

    public CommandHistory getHistory() {
        return history;
    }

    public int getCurrentTurn() {
        return currentTurn;
    }
}