package main.java.MVC.Model;

import javafx.beans.property.*;

public class CharacterModel {
    private final StringProperty name;
    private final IntegerProperty health;
    private final IntegerProperty strength;
    private final IntegerProperty agility;
    private final IntegerProperty intelligence;
    private final IntegerProperty luck;
    private final IntegerProperty charisma;
    private final IntegerProperty powerLevel;

    public CharacterModel() {
        this.name = new SimpleStringProperty("");
        this.health = new SimpleIntegerProperty(100);
        this.strength = new SimpleIntegerProperty(50);
        this.agility = new SimpleIntegerProperty(50);
        this.intelligence = new SimpleIntegerProperty(50);
        this.luck = new SimpleIntegerProperty(50);
        this.charisma = new SimpleIntegerProperty(50);
        this.powerLevel = new SimpleIntegerProperty(0);

        setupPowerLevelBinding();
    }

    private void setupPowerLevelBinding() {
        powerLevel.bind(
                health.add(strength).add(agility)
                        .add(intelligence).add(luck).add(charisma)
        );
    }

    public int getTotalStats() {
        return strength.get() + agility.get() + intelligence.get() +
                luck.get() + charisma.get();
    }

    public StringProperty nameProperty() { return name; }
    public IntegerProperty healthProperty() { return health; }
    public IntegerProperty strengthProperty() { return strength; }
    public IntegerProperty agilityProperty() { return agility; }
    public IntegerProperty intelligenceProperty() { return intelligence; }
    public IntegerProperty luckProperty() { return luck; }
    public IntegerProperty charismaProperty() { return charisma; }
    public IntegerProperty powerLevelProperty() { return powerLevel; }

    public String getName() { return name.get(); }
    public int getHealth() { return health.get(); }
    public int getStrength() { return strength.get(); }
    public int getAgility() { return agility.get(); }
    public int getIntelligence() { return intelligence.get(); }
    public int getLuck() { return luck.get(); }
    public int getCharisma() { return charisma.get(); }
    public int getPowerLevel() { return powerLevel.get(); }

    public void setName(String value) { name.set(value); }
    public void setHealth(int value) { health.set(value); }
    public void setStrength(int value) { strength.set(value); }
    public void setAgility(int value) { agility.set(value); }
    public void setIntelligence(int value) { intelligence.set(value); }
    public void setLuck(int value) { luck.set(value); }
    public void setCharisma(int value) { charisma.set(value); }

    public void reset() {
        name.set("");
        health.set(100);
        strength.set(50);
        agility.set(50);
        intelligence.set(50);
        luck.set(50);
        charisma.set(50);
    }
}