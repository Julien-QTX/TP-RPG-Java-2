package main.java.DAO;

import main.java.Core.Character;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CharacterDAO implements DAO<Character> {
    private Map<String, Character> storage;

    public CharacterDAO() {
        this.storage = new HashMap<>();
    }

    @Override
    public void save(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Le personnage ne peut pas être null");
        }
        if (character.getName() == null || character.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du personnage ne peut pas être vide");
        }
        storage.put(character.getName(), character);
        System.out.println(" Personnage '" + character.getName() + "' sauvegardé");
    }

    @Override
    public Character findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        return storage.get(name);
    }

    @Override
    public List<Character> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public boolean delete(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        Character removed = storage.remove(name);
        if (removed != null) {
            System.out.println(" Personnage '" + name + "' supprimé");
            return true;
        }
        return false;
    }

    @Override
    public int count() {
        return storage.size();
    }

    public void clear() {
        storage.clear();
        System.out.println(" Tous les personnages ont été supprimés");
    }
}