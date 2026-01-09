package main.java.Command;

import main.java.Core.Character;

public class HealCommand implements GameCommand {
    private Character healer;
    private Character target;
    private int healAmount;
    private boolean executed;
    private String resultMessage;

    public HealCommand(Character healer, Character target) {
        this.healer = healer;
        this.target = target;
        this.executed = false;
    }

    @Override
    public void execute() {
        if (executed) {
            System.out.println(" Cette commande a déjà été exécutée !");
            return;
        }

        healAmount = (healer.getIntelligence() / 2) + (healer.getCharisma() / 3);

        resultMessage = String.format(" %s soigne %s et restaure %d PV",
                healer.getName(), target.getName(), healAmount);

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
        healAmount = 0;
    }

    @Override
    public String getDescription() {
        if (executed) {
            return String.format("[SOIN] %s → %s (+%d PV)",
                    healer.getName(), target.getName(), healAmount);
        }
        return String.format("[SOIN] %s → %s (non exécutée)",
                healer.getName(), target.getName());
    }

    @Override
    public boolean wasSuccessful() {
        return executed && healAmount > 0;
    }

    public int getHealAmount() {
        return healAmount;
    }
}