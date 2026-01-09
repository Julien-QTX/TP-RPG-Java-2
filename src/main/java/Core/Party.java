package main.java.Core;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Party {
    private String name;
    private List<Character> members;

    public Party(String name) {
        this.name = name;
        this.members = new ArrayList<>();
    }

    public boolean addMember(Character character) {
        if (character == null) {
            System.out.println("✗ Impossible d'ajouter un personnage null");
            return false;
        }
        if (members.contains(character)) {
            System.out.println("✗ " + character.getName() + " fait déjà partie de l'équipe");
            return false;
        }
        members.add(character);
        System.out.println("✓ " + character.getName() + " a rejoint l'équipe '" + name + "'");
        return true;
    }

    public boolean removeMember(Character character) {
        if (members.remove(character)) {
            System.out.println("✓ " + character.getName() + " a quitté l'équipe '" + name + "'");
            return true;
        }
        System.out.println("✗ " + character.getName() + " n'est pas dans l'équipe");
        return false;
    }

    public boolean removeMemberByName(String name) {
        Character toRemove = members.stream()
                .filter(c -> c.getName().equals(name))
                .findFirst()
                .orElse(null);

        if (toRemove != null) {
            return removeMember(toRemove);
        }
        return false;
    }

    public int getTotalPower() {
        return members.stream()
                .mapToInt(Character::getPowerLevel)
                .sum();
    }

    public int getMemberCount() {
        return members.size();
    }

    public List<Character> sortByPower() {
        return members.stream()
                .sorted(Comparator.comparingInt(Character::getPowerLevel).reversed())
                .collect(Collectors.toList());
    }

    public List<Character> sortByName() {
        return members.stream()
                .sorted(Comparator.comparing(Character::getName))
                .collect(Collectors.toList());
    }

    public void displayTeam() {
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("  Équipe: " + name);
        System.out.println("═══════════════════════════════════════");
        System.out.println("  Membres: " + getMemberCount());
        System.out.println("  Puissance totale: " + getTotalPower());
        System.out.println("───────────────────────────────────────");

        if (members.isEmpty()) {
            System.out.println("  (Aucun membre)");
        } else {
            for (int i = 0; i < members.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + members.get(i).getDescription());
            }
        }
        System.out.println("═══════════════════════════════════════\n");
    }

    public String getName() {
        return name;
    }

    public List<Character> getMembers() {
        return new ArrayList<>(members);
    }
}