package com.narxoz.rpg.character;

import com.narxoz.rpg.equipment.armor.Armor;
import com.narxoz.rpg.equipment.weapon.Weapon;

public class Warrior implements Character {

    private String name;
    private int health = 180;
    private int mana = 20;
    private int strength = 90;
    private int intelligence = 25;

    private Weapon weapon;
    private Armor armor;

    public Warrior(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMana() { return mana; }
    public int getStrength() { return strength; }
    public int getIntelligence() { return intelligence; }

    public void displayStats() {
        System.out.println(name + " is Warrior");
        System.out.println("Health: " + health);
        System.out.println("Mana: " + mana);
        System.out.println("Strength: " + strength);
        System.out.println("Intelligence: " + intelligence);
    }

    public void useSpecialAbility() {
        System.out.println(name + " uses POWER STRIKE! Deals massive physical damage!");
    }

    public void equipWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void equipArmor(Armor armor) {
        this.armor = armor;
    }

    public void displayEquipment() {
        System.out.println("--- Equipment ---");
        if (weapon != null) weapon.displayInfo();
        if (armor != null) armor.displayInfo();
    }
}
