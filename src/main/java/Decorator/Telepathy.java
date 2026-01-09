package main.java.Decorator;

import main.java.Core.Character;

public class Telepathy extends CharacterDecorator {
    private static final int INTELLIGENCE_BONUS = 20;
    private static final int POWER_BONUS = 30;

    public Telepathy(Character character) {
        super(character);
    }

    @Override
    public String getDescription() {
        return decoratedCharacter.getDescription() + " + [Télépathie: +20 Intelligence]";
    }

    @Override
    public int getPowerLevel() {
        return decoratedCharacter.getPowerLevel() + POWER_BONUS;
    }

    @Override
    public int getIntelligence() {
        return decoratedCharacter.getIntelligence() + INTELLIGENCE_BONUS;
    }
}
