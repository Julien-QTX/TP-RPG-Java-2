package main.java.Builder;

import main.java.Core.Character;

public class CharacterBuilder {
    public String name;
    public int health;
    public int strength;
    public int agility;
    public int intelligence;
    public int luck;
    public int charisma;

    public CharacterBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public CharacterBuilder setHealth(int health) {
        this.health = health;
        return this;
    }
    public CharacterBuilder setStrength(int strength) {
        this.strength = strength;
        return this;
    }
    public CharacterBuilder setAgility(int agility) {
        this.agility = agility;
        return this;
    }

    public CharacterBuilder setIntelligence(int intelligence) {
        this.intelligence = intelligence;
        return this;
    }

    public CharacterBuilder setLuck(int luck) {
        this.luck = luck;
        return this;
    }

    public CharacterBuilder setCharisma(int charisma) {
        this.charisma = charisma;
        return this;
    }

    public Character build() {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalStateException("Le nom du personnage est obligatoire");
        }

        if (health < 0 || strength < 0 || agility < 0 ||
                intelligence < 0 || luck < 0 || charisma < 0) {
            throw new IllegalStateException("Les statistiques ne peuvent pas être négatives");
        }

        return new Character(this);
    }

    public CharacterBuilder reset() {
        this.name = null;
        this.health = 0;
        this.strength = 0;
        this.agility = 0;
        this.intelligence = 0;
        this.luck = 0;
        this.charisma = 0;
        return this;
    }
}
