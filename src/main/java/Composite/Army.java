package main.java.Composite;

import main.java.Core.Character;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Army extends Unit {
    private List<Unit> divisions;
    private int maxDivisions;
    private String faction;

    public Army(String name) {
        this(name, 3); // Par défaut, max 3 divisions
    }

    public Army(String name, int maxDivisions) {
        super(name);
        this.divisions = new ArrayList<>();
        this.maxDivisions = maxDivisions;
        this.faction = "Neutre";
    }

    @Override
    public void add(Unit unit) {
        if (divisions.size() >= maxDivisions) {
            System.out.println(" L'armée " + name + " est pleine (max: " + maxDivisions + " divisions)");
            return;
        }

        if (unit.getParent() != null) {
            System.out.println(unit.getName() + " appartient déjà à " +
                    unit.getParent().getName());
            return;
        }

        // Les armées ne contiennent que des divisions
        if (!(unit instanceof Division)) {
            System.out.println(" Une armée ne peut contenir que des divisions");
            return;
        }

        divisions.add(unit);
        unit.setParent(this);
        System.out.println(" La division '" + unit.getName() + "' a rejoint l'armée '" + name + "'");
    }

    @Override
    public void remove(Unit unit) {
        if (divisions.remove(unit)) {
            unit.setParent(null);
            System.out.println(" La division '" + unit.getName() + "' a quitté l'armée '" + name + "'");
        } else {
            System.out.println(" La division '" + unit.getName() + "' n'est pas dans l'armée '" + name + "'");
        }
    }

    @Override
    public List<Unit> getChildren() {
        return new ArrayList<>(divisions);
    }

    @Override
    public boolean isComposite() {
        return true;
    }

    @Override
    public int getTotalPower() {
        return divisions.stream()
                .mapToInt(Unit::getTotalPower)
                .sum();
    }

    @Override
    public int getMemberCount() {
        return divisions.stream()
                .mapToInt(Unit::getMemberCount)
                .sum();
    }

    @Override
    public void display(int depth) {
        String indent = getIndent(depth);
        System.out.println("\n" + indent + "╔═══════════════════════════════════════════════════════════════╗");
        System.out.println(indent + "║  " + getSymbol() + " ARMÉE: " + name + " [" + faction + "]");
        System.out.println(indent + "╠═══════════════════════════════════════════════════════════════╣");
        System.out.println(indent + "║  Divisions: " + divisions.size() + "/" + maxDivisions);
        System.out.println(indent + "║  Membres totaux: " + getMemberCount());
        System.out.println(indent + "║  Puissance totale: " + getTotalPower());
        System.out.println(indent + "╚═══════════════════════════════════════════════════════════════╝\n");

        for (Unit division : divisions) {
            division.display(depth + 1);
        }
    }

    @Override
    public List<Character> getAllCharacters() {
        List<Character> allCharacters = new ArrayList<>();
        for (Unit division : divisions) {
            allCharacters.addAll(division.getAllCharacters());
        }
        return allCharacters;
    }

    public void displayStatistics() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║              STATISTIQUES DE L'ARMÉE: " + name);
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
        System.out.println();

        System.out.println(" Composition:");
        System.out.println("   • Divisions: " + divisions.size() + "/" + maxDivisions);
        System.out.println("   • Membres totaux: " + getMemberCount());
        System.out.println("   • Puissance totale: " + getTotalPower());

        if (getMemberCount() > 0) {
            System.out.println("   • Puissance moyenne/membre: " + (getTotalPower() / getMemberCount()));
        }

        System.out.println();
        System.out.println(" Top 3 des unités les plus puissantes:");

        List<Character> allChars = getAllCharacters();
        allChars.stream()
                .sorted(Comparator.comparingInt(Character::getPowerLevel).reversed())
                .limit(3)
                .forEach(c -> System.out.println("   • " + c.getName() + " - " + c.getPowerLevel()));

        System.out.println();
        System.out.println(" Répartition par division:");
        for (Unit division : divisions) {
            System.out.println("   • " + division.getName() + ": " +
                    division.getMemberCount() + " membres, " +
                    division.getTotalPower() + " puissance");
        }

        System.out.println("\n═══════════════════════════════════════════════════════════════");
    }

    public Character findCharacter(String characterName) {
        return getAllCharacters().stream()
                .filter(c -> c.getName().equalsIgnoreCase(characterName))
                .findFirst()
                .orElse(null);
    }

    public Unit getStrongestDivision() {
        return divisions.stream()
                .max(Comparator.comparingInt(Unit::getTotalPower))
                .orElse(null);
    }

    @Override
    public String getSymbol() {
        return "🏰";
    }

    public String getFaction() {
        return faction;
    }

    public void setFaction(String faction) {
        this.faction = faction;
        System.out.println("✓ Faction de l'armée '" + name + "' définie à: " + faction);
    }

    public int getMaxDivisions() {
        return maxDivisions;
    }

    public void setMaxDivisions(int maxDivisions) {
        if (maxDivisions >= divisions.size()) {
            this.maxDivisions = maxDivisions;
        } else {
            System.out.println("✗ La nouvelle limite doit être >= au nombre actuel de divisions");
        }
    }

    public boolean isFull() {
        return divisions.size() >= maxDivisions;
    }

    @Override
    public String toString() {
        return name + " (Armée: " + divisions.size() + "/" + maxDivisions + " divisions)";
    }
}