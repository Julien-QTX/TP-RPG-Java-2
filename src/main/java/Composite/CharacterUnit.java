package main.java.Composite;

import main.java.Core.Character;

import java.util.Collections;
import java.util.List;

public class CharacterUnit extends Unit {
    private Character character;

    public CharacterUnit(Character character) {
        super(character.getName());
        this.character = character;
    }

    @Override
    public int getTotalPower() {
        return character.getPowerLevel();
    }

    @Override
    public int getMemberCount() {
        return 1;
    }

    @Override
    public void display(int depth) {
        String indent = getIndent(depth);
        System.out.println(indent + getSymbol() + " " + name +
                " [Puissance: " + getTotalPower() + "]");
    }

    @Override
    public List<Character> getAllCharacters() {
        return Collections.singletonList(character);
    }

    @Override
    public String getSymbol() {
        return "👤";
    }

    public Character getCharacter() {
        return character;
    }

    @Override
    public String toString() {
        return name + " (Personnage)";
    }
}