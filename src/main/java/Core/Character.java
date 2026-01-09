package main.java.Core;

import main.java.Builder.CharacterBuilder;

public class Character {
    private String name;
    private int health;
    private int strength;
    private int agility;
    private int intelligence;
    private int luck;
    private int charisma;


    public Character(CharacterBuilder constructor) {
        this.name = constructor.name;
        this.health = constructor.health;
        this.strength = constructor.strength;
        this.agility = constructor.agility;
        this.intelligence = constructor.intelligence;
        this.luck = constructor.luck;
        this.charisma = constructor.charisma;
    }

    public Character(String name, int health, int strength, int agility, int intelligence, int luck, int charisma) {
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.agility = agility;
        this.intelligence = intelligence;
        this.luck = luck;
        this.charisma = charisma;
    }

    public int getPowerLevel() {
        return health + strength + agility + intelligence + luck + charisma;
    }

    public String getDescription() {
        return String.format("%s [PV: %d,Force: %d, Agilité: %d, Intelligence: %d, Chance: %d, Charisme: %d] - Puissance: %d",
                name, health, strength, agility, intelligence, luck, charisma, getPowerLevel());
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getStrength() {
        return strength;
    }

    public int getAgility() {
        return agility;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getLuck() {
        return luck;
    }

    public int getCharisma() {
        return charisma;
    }

    @Override
    public String toString() {
        return getDescription();
    }
}
