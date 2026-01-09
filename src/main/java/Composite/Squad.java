package main.java.Composite;

import main.java.Core.Character;

import java.util.ArrayList;
import java.util.List;

public class Squad extends Unit {
    private List<Unit> members;
    private int maxMembers;

    public Squad(String name) {
        this(name, 10); // Par défaut, max 10 membres
    }

    public Squad(String name, int maxMembers) {
        super(name);
        this.members = new ArrayList<>();
        this.maxMembers = maxMembers;
    }

    @Override
    public void add(Unit unit) {
        if (members.size() >= maxMembers) {
            System.out.println("✗ L'escouade " + name + " est pleine (max: " + maxMembers + ")");
            return;
        }

        if (unit.getParent() != null) {
            System.out.println("✗ " + unit.getName() + " appartient déjà à " +
                    unit.getParent().getName());
            return;
        }

        if (!(unit instanceof CharacterUnit)) {
            System.out.println("✗ Une escouade ne peut contenir que des personnages individuels");
            return;
        }

        members.add(unit);
        unit.setParent(this);
        System.out.println("✓ " + unit.getName() + " a rejoint l'escouade '" + name + "'");
    }

    @Override
    public void remove(Unit unit) {
        if (members.remove(unit)) {
            unit.setParent(null);
            System.out.println("✓ " + unit.getName() + " a quitté l'escouade '" + name + "'");
        } else {
            System.out.println("✗ " + unit.getName() + " n'est pas dans l'escouade '" + name + "'");
        }
    }

    @Override
    public List<Unit> getChildren() {
        return new ArrayList<>(members);
    }

    @Override
    public boolean isComposite() {
        return true;
    }

    @Override
    public int getTotalPower() {
        return members.stream()
                .mapToInt(Unit::getTotalPower)
                .sum();
    }

    @Override
    public int getMemberCount() {
        return members.stream()
                .mapToInt(Unit::getMemberCount)
                .sum();
    }

    @Override
    public void display(int depth) {
        String indent = getIndent(depth);
        System.out.println(indent + getSymbol() + " " + name +
                " [Membres: " + getMemberCount() + "/" + maxMembers +
                ", Puissance: " + getTotalPower() + "]");

        for (Unit member : members) {
            member.display(depth + 1);
        }
    }

    @Override
    public List<Character> getAllCharacters() {
        List<Character> allCharacters = new ArrayList<>();
        for (Unit member : members) {
            allCharacters.addAll(member.getAllCharacters());
        }
        return allCharacters;
    }

    @Override
    public String getSymbol() {
        return "⚔️";
    }

    public int getMaxMembers() {
        return maxMembers;
    }

    public void setMaxMembers(int maxMembers) {
        if (maxMembers >= members.size()) {
            this.maxMembers = maxMembers;
        } else {
            System.out.println("✗ La nouvelle limite doit être >= au nombre actuel de membres");
        }
    }

    public boolean isFull() {
        return members.size() >= maxMembers;
    }

    @Override
    public String toString() {
        return name + " (Escouade: " + members.size() + "/" + maxMembers + ")";
    }
}