package com.narxoz.rpg.equipment.armor;

public class LeatherArmor implements Armor {

    public int getDefense() { return 25; }

    public String getArmorInfo() {
        return "Leather Armor (Ranger)";
    }

    public void displayInfo() {
        System.out.println(getArmorInfo() + " Defense: " + getDefense());
    }
}

