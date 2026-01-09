package main.java.Command;

import main.java.Core.Character;

public class SpecialAbilityCommand implements GameCommand {
    private Character caster;
    private Character target;
    private String abilityName;
    private int effectValue;
    private boolean executed;
    private String resultMessage;

    public SpecialAbilityCommand(Character caster, Character target, String abilityName) {
        this.caster = caster;
        this.target = target;
        this.abilityName = abilityName;
        this.executed = false;
    }

    @Override
    public void execute() {
        if (executed) {
            System.out.println("️ Cette commande a déjà été exécutée !");
            return;
        }

        effectValue = caster.getIntelligence() + (caster.getCharisma() / 2);

        resultMessage = String.format("✨ %s utilise '%s' sur %s (Effet: %d)",
                caster.getName(), abilityName,
                target != null ? target.getName() : "lui-même",
                effectValue);

        executed = true;
        System.out.println(resultMessage);
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println(" Impossible d'annuler une commande non exécutée");
            return;
        }

        System.out.println("️ Annulation : " + resultMessage);
        executed = false;
        effectValue = 0;
    }

    @Override
    public String getDescription() {
        if (executed) {
            return String.format("[CAPACITÉ] %s utilise '%s' → %s (Effet: %d)",
                    caster.getName(), abilityName,
                    target != null ? target.getName() : "soi-même",
                    effectValue);
        }
        return String.format("[CAPACITÉ] %s utilise '%s' (non exécutée)",
                caster.getName(), abilityName);
    }

    @Override
    public boolean wasSuccessful() {
        return executed && effectValue > 0;
    }

    public int getEffectValue() {
        return effectValue;
    }
}