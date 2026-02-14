package com.narxoz.rpg.equipment.weapon;

public class Longbow implements Weapon {

    public int getDamage() { return 30; }

    public String getWeaponInfo() {
        return "Longbow (Ranger)";
    }

    public void displayInfo() {
        System.out.println(getWeaponInfo() + " Damage: " + getDamage());
    }
}
