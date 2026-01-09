package main.java.Command;

import main.java.Core.Character;

public class AttackCommand implements GameCommand {
    private Character attacker;
    private Character target;
    private int damageDealt;
    private boolean executed;
    private String resultMessage;

    public AttackCommand (Character attacker, Character target) {
        this.attacker = attacker;
        this.target = target;
        this.executed = false;
    }

    @Override
    public void execute() {
        if (executed) {
            System.out.println(" Cette commande a déjà été exécutée !");
            return;
        }

        int baseDamage = attacker.getStrength() / 2;
        int agilityBonus = attacker.getAgility() / 10;
        int luckFactor =  (int) (Math.random() * attacker.getLuck() / 5);

        damageDealt = baseDamage + agilityBonus + luckFactor;

        boolean isCritical = Math.random() * 100 < (attacker.getLuck() / 2.0);
        if (isCritical) {
            damageDealt *= 2;
            resultMessage = String.format(" COUP CRITIQUE ! %s inflige %d dégâts à %s !",
            attacker.getName(), damageDealt, target.getName());
        } else {
            resultMessage = String.format(" %s attaque %s et inflige %d dégâts",
                    attacker.getName(), target.getName(), damageDealt);
        }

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
        damageDealt = 0;
    }

    @Override
    public String getDescription() {
        if (!executed) {
            return String.format("[ATTAQUE] %s → %s (%d dégâts)",
                    attacker.getName(), target.getName(), damageDealt);
        }
        return String.format("[ATTAQUE] %s → %s (non exécutée)",
                attacker.getName(), target.getName());
    }

    @Override
    public boolean wasSuccessful() {
        return executed && damageDealt > 0;
    }

    public int getDamageDealt() {
        return damageDealt;
    }

    public Character getAttacker() {
        return attacker;
    }

    public Character getTarget() {
        return target;
    }

}
