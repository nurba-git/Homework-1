package com.narxoz.rpg.equipment.factory;

import com.narxoz.rpg.equipment.weapon.Longbow;
import com.narxoz.rpg.equipment.weapon.Weapon;
import com.narxoz.rpg.equipment.armor.Armor;
import com.narxoz.rpg.equipment.armor.LeatherArmor;

public class RangerFactory implements EquipmentFactory {

    public Weapon createWeapon() {
        return new Longbow();
    }

    public Armor createArmor() {
        return new LeatherArmor();
    }
}
