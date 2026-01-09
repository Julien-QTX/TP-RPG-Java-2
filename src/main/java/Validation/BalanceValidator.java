package main.java.Validation;

import main.java.Core.Character;

public class BalanceValidator extends main.java.Validation.ValidationHandler {
    private double maxImbalanceRatio;

    public BalanceValidator() {
        this(5.0); // Une stat ne doit pas être 5x plus grande qu'une autre
    }

    public BalanceValidator(double maxImbalanceRatio) {
        super("Validation de l'équilibre");
        this.maxImbalanceRatio = maxImbalanceRatio;
    }

    @Override
    protected void doValidate(Character character, ValidationResult result) {
        int[] stats = {
                character.getStrength(),
                character.getAgility(),
                character.getIntelligence(),
                character.getLuck(),
                character.getCharisma()
        };

        String[] statNames = {"Force", "Agilité", "Intelligence", "Chance", "Charisme"};

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        String minStatName = "";
        String maxStatName = "";

        for (int i = 0; i < stats.length; i++) {
            if (stats[i] > 0 && stats[i] < min) {
                min = stats[i];
                minStatName = statNames[i];
            }
            if (stats[i] > max) {
                max = stats[i];
                maxStatName = statNames[i];
            }
        }

        if (min > 0) {
            double ratio = (double) max / min;

            if (ratio > maxImbalanceRatio) {
                result.addWarning("Personnage très déséquilibré: " + maxStatName + " (" + max + ") est " +
                        String.format("%.1f", ratio) + "x plus élevé que " + minStatName + " (" + min + ")");
            } else if (ratio > 3.0) {
                result.addInfo("Personnage spécialisé: " + maxStatName + " domine avec " + max + " points");
            }
        }

        boolean allEqual = true;
        for (int i = 1; i < stats.length; i++) {
            if (stats[i] != stats[0]) {
                allEqual = false;
                break;
            }
        }

        if (allEqual && stats[0] > 0) {
            result.addInfo("Personnage parfaitement équilibré (toutes stats = " + stats[0] + ")");
        }

        double standardDeviation = calculateStandardDeviation(stats);
        if (standardDeviation < 10) {
            result.addInfo("Personnage généraliste (faible variation entre les stats)");
        } else if (standardDeviation > 30) {
            result.addInfo("Personnage très spécialisé (grande variation entre les stats)");
        }
    }

    private double calculateStandardDeviation(int[] values) {
        double sum = 0;
        for (int value : values) {
            sum += value;
        }
        double mean = sum / values.length;

        double varianceSum = 0;
        for (int value : values) {
            varianceSum += Math.pow(value - mean, 2);
        }
        double variance = varianceSum / values.length;
        return Math.sqrt(variance);
    }

    public void setMaxImbalanceRatio(double maxImbalanceRatio) {
        this.maxImbalanceRatio = maxImbalanceRatio;
    }
}