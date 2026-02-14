package com.narxoz.rpg.character;

import com.narxoz.rpg.equipment.armor.Armor;
import com.narxoz.rpg.equipment.weapon.Weapon;

public class Archer implements Character {

    private String name;
    private int health = 110;
    private int mana = 60;
    private int strength = 70;
    private int intelligence = 40;

    private Weapon weapon;
    private Armor armor;

    public Archer(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMana() { return mana; }
    public int getStrength() { return strength; }
    public int getIntelligence() { return intelligence; }

    public void displayStats() {
        System.out.println(name + " is Archer");
        System.out.println("Health: " + health);
        System.out.println("Mana: " + mana);
        System.out.println("Strength: " + strength);
        System.out.println("Intelligence: " + intelligence);
    }

    public void useSpecialAbility() {
        System.out.println(name + " uses MULTI SHOT! Hits multiple enemies from distance!");
    }

    public void equipWeapon(Weapon weapon) { this.weapon = weapon; }
    public void equipArmor(Armor armor) { this.armor = armor; }

    public void displayEquipment() {
        System.out.println("--- Equipment ---");
        if (weapon != null) weapon.displayInfo();
        if (armor != null) armor.displayInfo();
    }
}
