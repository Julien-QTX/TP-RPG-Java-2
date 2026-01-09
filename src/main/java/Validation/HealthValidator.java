package main.java.Validation;

import main.java.Core.Character;

public class HealthValidator extends ValidationHandler {
    private int minHealth;
    private int maxHealth;
    private int warningThreshold;

    public HealthValidator() {
        this(1, 1000, 50);
    }

    public HealthValidator(int minHealth, int maxHealth, int warningThreshold) {
        super("Validation des points de vie");
        this.minHealth = minHealth;
        this.maxHealth = maxHealth;
        this.warningThreshold = warningThreshold;
    }

    @Override
    protected void doValidate(Character character, ValidationResult result) {
        int health = character.getHealth();

        if (health < minHealth) {
            result.addError("Les points de vie doivent être au moins de " + minHealth + " (actuel: " + health + ")");
        }

        if (health > maxHealth) {
            result.addError("Les points de vie ne peuvent pas dépasser " + maxHealth + " (actuel: " + health + ")");
        }

        if (health > 0 && health < warningThreshold) {
            result.addWarning("Points de vie faibles (" + health + "). Le personnage sera vulnérable.");
        }

        if (health == 0) {
            result.addWarning("Le personnage a 0 PV. Il est techniquement mort/inconscient.");
        }

        if (!result.hasErrors() && health >= warningThreshold) {
            result.addInfo("Points de vie corrects: " + health + " PV");
        }
    }

    public void setMinHealth(int minHealth) {
        this.minHealth = minHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public void setWarningThreshold(int warningThreshold) {
        this.warningThreshold = warningThreshold;
    }
}