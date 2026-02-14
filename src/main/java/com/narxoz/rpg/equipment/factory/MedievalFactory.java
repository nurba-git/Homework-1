package com.narxoz.rpg.equipment.factory;

import com.narxoz.rpg.equipment.weapon.IronSword;
import com.narxoz.rpg.equipment.weapon.Weapon;
import com.narxoz.rpg.equipment.armor.Armor;
import com.narxoz.rpg.equipment.armor.PlateArmor;

public class MedievalFactory implements EquipmentFactory {

    public Weapon createWeapon() {
        return new IronSword();
    }

    public Armor createArmor() {
        return new PlateArmor();
    }
}
