package main.java.Decorator;

import main.java.Core.Character;

public class Invisibility extends CharacterDecorator {
    private static final int AGILITY_BONUS = 15;
    private static final int POWER_BONUS = 20;

    public Invisibility(Character character) {
        super(character);
    }

    @Override
    public String getDescription() {
        return decoratedCharacter.getDescription() + " + [Invisibilité: +15 Agilité]";
    }

    @Override
    public int getPowerLevel() {
        return decoratedCharacter.getPowerLevel() + POWER_BONUS;
    }

    @Override
    public int getAgility() {
        return decoratedCharacter.getAgility() + AGILITY_BONUS;
    }
}
