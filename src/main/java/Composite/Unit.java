package main.java.Composite;

import main.java.Core.Character;

import java.util.List;

public abstract class Unit {
    protected String name;
    protected Unit parent;

    public Unit(String name) {
        this.name = name;
        this.parent = null;
    }

    public abstract int getTotalPower();
    public abstract int getMemberCount();
    public abstract void display(int depth);
    public abstract List<Character> getAllCharacters();

    public void add(Unit unit) {
        throw new UnsupportedOperationException("Cette unité ne peut pas contenir d'autres unités");
    }

    public void remove(Unit unit) {
        throw new UnsupportedOperationException("Cette unité ne peut pas contenir d'autres unités");
    }

    public List<Unit> getChildren() {
        throw new UnsupportedOperationException("Cette unité n'a pas d'enfants");
    }

    public boolean isComposite() {
        return false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Unit getParent() {
        return parent;
    }

    public void setParent(Unit parent) {
        this.parent = parent;
    }

    public String getHierarchyPath() {
        if (parent == null) {
            return name;
        }
        return parent.getHierarchyPath() + " → " + name;
    }

    public int getDepth() {
        if (parent == null) {
            return 0;
        }
        return parent.getDepth() + 1;
    }

    protected String getIndent(int depth) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }

    public abstract String getSymbol();
}