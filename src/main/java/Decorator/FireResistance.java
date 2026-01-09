package main.java.Decorator;

import main.java.Core.Character;

public class FireResistance extends CharacterDecorator {
    private static final int STRENGTH_BONUS = 10;
    private static final int POWER_BONUS = 25;

    public FireResistance(Character character) {
        super(character);
    }

    @Override
    public String getDescription() {
        return decoratedCharacter.getDescription() + " + [Résistance au Feu: +10 Force]";
    }

    @Override
    public int getPowerLevel() {
        return decoratedCharacter.getPowerLevel() + POWER_BONUS;
    }

    @Override
    public int getStrength() {
        return decoratedCharacter.getStrength() + STRENGTH_BONUS;
    }
}