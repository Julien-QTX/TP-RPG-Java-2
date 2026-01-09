package main.java.Validation;

import main.java.Core.Character;

public class StatsValidator extends ValidationHandler {
    private int minStatValue;
    private int maxStatValue;

    public StatsValidator() {
        this(0, 100);
    }

    public StatsValidator(int minStatValue, int maxStatValue) {
        super("Validation des statistiques");
        this.minStatValue = minStatValue;
        this.maxStatValue = maxStatValue;
    }

    @Override
    protected void doValidate(Character character, ValidationResult result) {
        validateStat("Force", character.getStrength(), result);
        validateStat("Agilité", character.getAgility(), result);
        validateStat("Intelligence", character.getIntelligence(), result);
        validateStat("Chance", character.getLuck(), result);
        validateStat("Charisme", character.getCharisma(), result);

        if (character.getStrength() == 0 &&
                character.getAgility() == 0 &&
                character.getIntelligence() == 0 &&
                character.getLuck() == 0 &&
                character.getCharisma() == 0) {
            result.addError("Au moins une statistique doit être supérieure à 0");
        }

        String dominantStat = getDominantStat(character);
        if (dominantStat != null) {
            result.addInfo("Statistique dominante: " + dominantStat);
        }
    }

    private void validateStat(String statName, int value, ValidationResult result) {
        if (value < minStatValue) {
            result.addError(statName + " est inférieur au minimum (" + value + " < " + minStatValue + ")");
        }

        if (value > maxStatValue) {
            result.addError(statName + " dépasse le maximum (" + value + " > " + maxStatValue + ")");
        }

        if (value >= minStatValue && value < 10) {
            result.addWarning(statName + " est très faible (" + value + ")");
        }

        if (value > 80 && value <= maxStatValue) {
            result.addInfo(statName + " est exceptionnelle (" + value + ")");
        }
    }

    private String getDominantStat(Character character) {
        int max = Math.max(character.getStrength(),
                Math.max(character.getAgility(),
                        Math.max(character.getIntelligence(),
                                Math.max(character.getLuck(), character.getCharisma()))));

        if (max == 0) return null;

        if (character.getStrength() == max) return "Force (" + max + ")";
        if (character.getAgility() == max) return "Agilité (" + max + ")";
        if (character.getIntelligence() == max) return "Intelligence (" + max + ")";
        if (character.getLuck() == max) return "Chance (" + max + ")";
        if (character.getCharisma() == max) return "Charisme (" + max + ")";

        return null;
    }

    public void setMinStatValue(int minStatValue) {
        this.minStatValue = minStatValue;
    }

    public void setMaxStatValue(int maxStatValue) {
        this.maxStatValue = maxStatValue;
    }
}