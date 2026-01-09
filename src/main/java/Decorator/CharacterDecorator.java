package main.java.Decorator;

import main.java.Core.Character;

public abstract class CharacterDecorator extends Character {
    protected Character decoratedCharacter;

    public CharacterDecorator(Character character) {
        super(character.getName(),
                character.getHealth(),
                character.getStrength(),
                character.getAgility(),
                character.getIntelligence(),
                character.getLuck(),
                character.getCharisma());
        this.decoratedCharacter = character;
    }

    @Override
    public abstract String getDescription();

    @Override
    public abstract int getPowerLevel();
}
