package Prac5;

import java.util.ArrayList;
import java.util.List;

class Weapon implements Cloneable {
    String name;
    int damage;
    public Weapon(String n, int d) { this.name = n; this.damage = d; }
    @Override
    public Object clone() throws CloneNotSupportedException { return super.clone(); }
}

class Character implements Cloneable {
    public String name;
    public int health, strength;
    public Weapon weapon;
    public List<String> skills = new ArrayList<>();

    @Override
    public Character clone() {
        try {
            Character copy = (Character) super.clone();
            copy.weapon = (Weapon) this.weapon.clone();
            copy.skills = new ArrayList<>(this.skills);
            return copy;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}