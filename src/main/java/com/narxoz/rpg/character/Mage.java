package com.narxoz.rpg.character;

import com.narxoz.rpg.equipment.armor.Armor;
import com.narxoz.rpg.equipment.weapon.Weapon;

public class Mage implements Character {

    private String name;
    private int health = 70;
    private int mana = 250;
    private int strength = 15;
    private int intelligence = 100;

    private Weapon weapon;
    private Armor armor;

    public Mage(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMana() { return mana; }
    public int getStrength() { return strength; }
    public int getIntelligence() { return intelligence; }

    public void displayStats() {
        System.out.println(name + " is Mage");
        System.out.println("Health: " + health);
        System.out.println("Mana: " + mana);
        System.out.println("Strength: " + strength);
        System.out.println("Intelligence: " + intelligence);
    }

    public void useSpecialAbility() {
        System.out.println(name + " casts ARCANE BLAST! Deals huge magic damage!");
    }

    public void equipWeapon(Weapon weapon) { this.weapon = weapon; }
    public void equipArmor(Armor armor) { this.armor = armor; }

    public void displayEquipment() {
        System.out.println("--- Equipment ---");
        if (weapon != null) weapon.displayInfo();
        if (armor != null) armor.displayInfo();
    }
}
