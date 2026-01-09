package main.java.Settings;

import main.java.Core.Character;

public class GameSettings {
    private static GameSettings instance;
    private int maxStatPoints;
    private int minStatValue;
    private int maxStatValue;

    private GameSettings() {
        this.maxStatPoints = 500;
        this.minStatValue = 0;
        this.maxStatValue = 100;
    }

    public static GameSettings getInstance() {
        if (instance == null) {
            synchronized (GameSettings.class) {
                if (instance == null) {
                    instance = new GameSettings();
                }
            }
        }
        return instance;
    }

    public boolean isValid(Character character) {
        if (character == null) {
            System.out.println(" Validation échouée: personnage null");
            return false;
        }

        if (character.getName() == null || character.getName().trim().isEmpty()) {
            System.out.println(" Validation échouée: le nom est vide");
            return false;
        }

        if (character.getHealth() < 0) {
            System.out.println(" Validation échouée: les points de vie sont négatifs (" + character.getHealth() + ")");
            return false;
        }

        if (!isStatValid("Force", character.getStrength())) return false;
        if (!isStatValid("Agilité", character.getAgility())) return false;
        if (!isStatValid("Intelligence", character.getIntelligence())) return false;
        if (!isStatValid("Chance", character.getLuck())) return false;
        if (!isStatValid("Charisme", character.getCharisma())) return false;

        int totalStats = character.getStrength() +
                character.getAgility() +
                character.getIntelligence() +
                character.getLuck() +
                character.getCharisma();

        if (totalStats > maxStatValue) {
            System.out.println(" Validation échouée: total des stats (" + totalStats +
                    ") dépasse le maximum autorisé (" + maxStatPoints + ")");
            return false;
        }

        System.out.println(" Personnage '" + character.getName() +
                "' valide (PV: " + character.getHealth() +
                ", Stats: " + totalStats + "/" + maxStatPoints + ")");
        return true;
    }

    private boolean isStatValid(String statName, int value) {
        if (value < minStatValue) {
            System.out.println(" Validation échouée: " + statName +
                    " est inférieur au minimum (" + value + " < " + minStatValue + ")");
            return false;
        }
        if (value > maxStatValue) {
            System.out.println(" Validation échouée: " + statName +
                    " dépasse le maximum (" + value + " > " + maxStatValue + ")");
            return false;
        }
        return true;
    }

    public int getMaxStatPoints() {
        return maxStatPoints;
    }

    public void setMaxStatPoints(int maxStatPoints) {
        if (maxStatPoints > 0) {
            this.maxStatPoints = maxStatPoints;
            System.out.println("✓ Maximum de points de stats défini à: " + maxStatPoints);
        } else {
            throw new IllegalArgumentException("Le maximum de points doit être positif");
        }
    }

    public int getMinStatValue() {
        return minStatValue;
    }

    public void setMinStatValue(int minStatValue) {
        if (minStatValue >= 0) {
            this.minStatValue = minStatValue;
            System.out.println("Minimum par stat défini à: " + minStatValue);
        } else {
            throw new IllegalArgumentException("Le minimum doit être positif ou zéro");
        }
    }

    public int getMaxStatValue() {
        return maxStatValue;
    }

    public void setMaxStatValue(int maxStatValue) {
        if (maxStatValue > minStatValue) {
            this.maxStatValue = maxStatValue;
            System.out.println("✓ Maximum par stat défini à: " + maxStatValue);
        } else {
            throw new IllegalArgumentException("Le maximum doit être supérieur au minimum");
        }
    }

    public void displayRules() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    RÈGLES DU JEU                              ║");
        System.out.println("╠═══════════════════════════════════════════════════════════════╣");
        System.out.println("║  Maximum de points total : " + String.format("%-32d", maxStatPoints) + "║");
        System.out.println("║  Valeur minimum par stat : " + String.format("%-32d", minStatValue) + "║");
        System.out.println("║  Valeur maximum par stat : " + String.format("%-32d", maxStatValue) + "║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
    }
}