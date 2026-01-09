package main.java.Validation;

import main.java.Core.Character;

public class NameValidator extends ValidationHandler {
    private int minLength;
    private int maxLength;

    public NameValidator() {
        this(3, 30);
    }

    public NameValidator(int minLength, int maxLength) {
        super("Validation du nom");
        this.minLength = minLength;
        this.maxLength = maxLength;
    }

    @Override
    protected void doValidate(Character character, ValidationResult result) {
        String name = character.getName();

        if (name == null || name.trim().isEmpty()) {
            result.addError("Le nom du personnage est obligatoire");
            return;
        }

        if (name.length() < minLength) {
            result.addError("Le nom doit contenir au moins " + minLength + " caractères (actuel: " + name.length() + ")");
        }

        if (name.length() > maxLength) {
            result.addError("Le nom ne peut pas dépasser " + maxLength + " caractères (actuel: " + name.length() + ")");
        }

        if (!name.matches("^[a-zA-ZÀ-ÿ0-9 '-]+$")) {
            result.addWarning("Le nom contient des caractères inhabituels: " + name);
        }

        if (name.contains("  ")) {
            result.addWarning("Le nom contient des espaces multiples");
        }

        if (!result.hasErrors()) {
            result.addInfo("Nom valide: '" + name + "' (" + name.length() + " caractères)");
        }
    }

    @Override
    protected boolean shouldStopOnError() {
        return true; // Pas de nom = arrêt immédiat
    }
}