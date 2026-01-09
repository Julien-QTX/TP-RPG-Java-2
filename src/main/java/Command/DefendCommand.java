package main.java.Command;

import main.java.Core.Character;

public class DefendCommand implements GameCommand {
    private Character defender;
    private int defenseBonus;
    private boolean executed;
    private String resultMessage;

    public DefendCommand(Character defender) {
        this.defender = defender;
        this.executed = false;
    }

    @Override
    public void execute() {
        if (executed) {
            System.out.println(" Cette commande a déjà été exécutée !");
            return;
        }

        defenseBonus = (defender.getStrength() / 3) + (defender.getAgility() / 4);

        resultMessage = String.format(" %s prend une position défensive (Bonus: +%d défense)",
                defender.getName(), defenseBonus);

        executed = true;
        System.out.println(resultMessage);
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println(" Impossible d'annuler une commande non exécutée");
            return;
        }

        System.out.println(" Annulation : " + resultMessage);
        executed = false;
        defenseBonus = 0;
    }

    @Override
    public String getDescription() {
        if (executed) {
            return String.format("[DÉFENSE] %s (+%d défense)",
                    defender.getName(), defenseBonus);
        }
        return String.format("[DÉFENSE] %s (non exécutée)", defender.getName());
    }

    @Override
    public boolean wasSuccessful() {
        return executed;
    }

    public int getDefenseBonus() {
        return defenseBonus;
    }

    public Character getDefender() {
        return defender;
    }
}