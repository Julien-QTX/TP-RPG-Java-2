package main.java.Validation;

import main.java.Core.Character;

public class TotalPointsValidator extends ValidationHandler {
    private int maxTotalPoints;
    private int minTotalPoints;
    private int recommendedTotal;

    public TotalPointsValidator() {
        this(500, 50, 250);
    }

    public TotalPointsValidator(int maxTotalPoints, int minTotalPoints, int recommendedTotal) {
        super("Validation du total de points");
        this.maxTotalPoints = maxTotalPoints;
        this.minTotalPoints = minTotalPoints;
        this.recommendedTotal = recommendedTotal;
    }

    @Override
    protected void doValidate(Character character, ValidationResult result) {
        int totalStats = character.getStrength() +
                character.getAgility() +
                character.getIntelligence() +
                character.getLuck() +
                character.getCharisma();

        if (totalStats < minTotalPoints) {
            result.addError("Total des statistiques trop faible (" + totalStats + " < " + minTotalPoints + ")");
        }

        if (totalStats > maxTotalPoints) {
            result.addError("Total des statistiques trop élevé (" + totalStats + " > " + maxTotalPoints + ")");
        }

        if (totalStats < recommendedTotal - 50) {
            result.addWarning("Total faible (" + totalStats + "). Recommandé: ~" + recommendedTotal);
        }

        if (totalStats > recommendedTotal + 100) {
            result.addWarning("Total très élevé (" + totalStats + "). Personnage potentiellement déséquilibré.");
        }

        String powerLevel = getPowerLevel(totalStats);
        result.addInfo("Total des stats: " + totalStats + "/" + maxTotalPoints + " - " + powerLevel);
    }

    private String getPowerLevel(int total) {
        if (total < 100) return "Novice";
        if (total < 200) return "Apprenti";
        if (total < 300) return "Compétent";
        if (total < 400) return "Expert";
        return "Maître";
    }

    public void setMaxTotalPoints(int maxTotalPoints) {
        this.maxTotalPoints = maxTotalPoints;
    }

    public void setMinTotalPoints(int minTotalPoints) {
        this.minTotalPoints = minTotalPoints;
    }

    public void setRecommendedTotal(int recommendedTotal) {
        this.recommendedTotal = recommendedTotal;
    }
}