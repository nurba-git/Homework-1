package com.narxoz.rpg.equipment.weapon;

public class WizardStaff implements Weapon {

    public int getDamage() { return 35; }

    public String getWeaponInfo() {
        return "Wizard Staff (Magic)";
    }

    public void displayInfo() {
        System.out.println(getWeaponInfo() + " Damage: " + getDamage());
    }
}
