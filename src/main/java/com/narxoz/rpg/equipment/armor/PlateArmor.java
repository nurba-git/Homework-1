package com.narxoz.rpg.equipment.armor;

public class PlateArmor implements Armor {

    public int getDefense() { return 40; }

    public String getArmorInfo() {
        return "Plate Armor (Medieval)";
    }

    public void displayInfo() {
        System.out.println(getArmorInfo() + " Defense: " + getDefense());
    }
}
