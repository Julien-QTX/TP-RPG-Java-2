package main.java.Composite;

import main.java.Core.Character;

import java.util.ArrayList;
import java.util.List;

public class Division extends Unit {
    private List<Unit> squads;
    private int maxSquads;

    public Division(String name) {
        this(name, 5); // Par défaut, max 5 escouades
    }

    public Division(String name, int maxSquads) {
        super(name);
        this.squads = new ArrayList<>();
        this.maxSquads = maxSquads;
    }

    @Override
    public void add(Unit unit) {
        if (squads.size() >= maxSquads) {
            System.out.println("✗ La division " + name + " est pleine (max: " + maxSquads + " escouades)");
            return;
        }

        if (unit.getParent() != null) {
            System.out.println("✗ " + unit.getName() + " appartient déjà à " +
                    unit.getParent().getName());
            return;
        }

        // Les divisions ne contiennent que des escouades
        if (!(unit instanceof Squad)) {
            System.out.println("✗ Une division ne peut contenir que des escouades");
            return;
        }

        squads.add(unit);
        unit.setParent(this);
        System.out.println("✓ L'escouade '" + unit.getName() + "' a rejoint la division '" + name + "'");
    }

    @Override
    public void remove(Unit unit) {
        if (squads.remove(unit)) {
            unit.setParent(null);
            System.out.println("✓ L'escouade '" + unit.getName() + "' a quitté la division '" + name + "'");
        } else {
            System.out.println("✗ L'escouade '" + unit.getName() + "' n'est pas dans la division '" + name + "'");
        }
    }

    @Override
    public List<Unit> getChildren() {
        return new ArrayList<>(squads);
    }

    @Override
    public boolean isComposite() {
        return true;
    }

    @Override
    public int getTotalPower() {
        return squads.stream()
                .mapToInt(Unit::getTotalPower)
                .sum();
    }

    @Override
    public int getMemberCount() {
        return squads.stream()
                .mapToInt(Unit::getMemberCount)
                .sum();
    }

    @Override
    public void display(int depth) {
        String indent = getIndent(depth);
        System.out.println(indent + getSymbol() + " " + name +
                " [Escouades: " + squads.size() + "/" + maxSquads +
                ", Membres: " + getMemberCount() +
                ", Puissance: " + getTotalPower() + "]");

        for (Unit squad : squads) {
            squad.display(depth + 1);
        }
    }

    @Override
    public List<Character> getAllCharacters() {
        List<Character> allCharacters = new ArrayList<>();
        for (Unit squad : squads) {
            allCharacters.addAll(squad.getAllCharacters());
        }
        return allCharacters;
    }

    @Override
    public String getSymbol() {
        return "🛡️";
    }

    public int getMaxSquads() {
        return maxSquads;
    }

    public void setMaxSquads(int maxSquads) {
        if (maxSquads >= squads.size()) {
            this.maxSquads = maxSquads;
        } else {
            System.out.println("✗ La nouvelle limite doit être >= au nombre actuel d'escouades");
        }
    }

    public boolean isFull() {
        return squads.size() >= maxSquads;
    }

    @Override
    public String toString() {
        return name + " (Division: " + squads.size() + "/" + maxSquads + " escouades)";
    }
}