package com.narxoz.rpg.equipment.weapon;

public class IronSword implements Weapon {

    public int getDamage() { return 25; }

    public String getWeaponInfo() {
        return "Iron Sword (Medieval)";
    }

    public void displayInfo() {
        System.out.println(getWeaponInfo() + " Damage: " + getDamage());
    }
}
