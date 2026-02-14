package com.narxoz.rpg.equipment.armor;

public class EnchantedRobes implements Armor {

    public int getDefense() { return 20; }

    public String getArmorInfo() {
        return "Enchanted Robes (Magic)";
    }

    public void displayInfo() {
        System.out.println(getArmorInfo() + " Defense: " + getDefense());
    }
}
