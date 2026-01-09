package main.java.Command;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class CommandHistory {
    private List<GameCommand> history;
    private Stack<GameCommand> undoStack;
    private int currentPosition;

    public CommandHistory() {
        this.history = new ArrayList<>();
        this.undoStack = new Stack<>();
        this.currentPosition = 0;
    }

    public void executeCommand(GameCommand command) {
        command.execute();
        history.add(command);
        undoStack.push(command);
        currentPosition = history.size();
    }

    public boolean undo() {
        if (undoStack.isEmpty()) {
            System.out.println(" Aucune commande à annuler");
            return false;
        }

        GameCommand command = undoStack.pop();
        command.undo();
        currentPosition--;
        return true;
    }

    public void replayAll() {
        if (history.isEmpty()) {
            System.out.println(" Aucune commande dans l'historique");
            return;
        }

        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    REPLAY DU COMBAT                           ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        for (int i = 0; i < history.size(); i++) {
            System.out.println("Tour " + (i + 1) + " :");
            System.out.println("  " + history.get(i).getDescription());
        }

        System.out.println("\n═══════════════════════════════════════════════════════════════");
    }

    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println(" Historique vide");
            return;
        }

        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                  HISTORIQUE DES ACTIONS                       ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        for (int i = 0; i < history.size(); i++) {
            String marker = (i == currentPosition - 1) ? "→ " : "  ";
            System.out.println(marker + (i + 1) + ". " + history.get(i).getDescription());
        }

        System.out.println("\n═══════════════════════════════════════════════════════════════");
        System.out.println("Total: " + history.size() + " action(s)");
    }

    public void clear() {
        history.clear();
        undoStack.clear();
        currentPosition = 0;
        System.out.println(" Historique effacé");
    }

    public String saveToString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== HISTORIQUE DE COMBAT ===\n");
        sb.append("Nombre d'actions: ").append(history.size()).append("\n\n");

        for (int i = 0; i < history.size(); i++) {
            sb.append("Tour ").append(i + 1).append(": ");
            sb.append(history.get(i).getDescription()).append("\n");
        }

        return sb.toString();
    }

    public int getCommandCount() {
        return history.size();
    }

    public List<GameCommand> getHistory() {
        return new ArrayList<>(history);
    }
}