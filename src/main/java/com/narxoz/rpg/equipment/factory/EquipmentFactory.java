package com.narxoz.rpg.equipment.factory;

import com.narxoz.rpg.equipment.weapon.Weapon;
import com.narxoz.rpg.equipment.armor.Armor;

public interface EquipmentFactory {
    Weapon createWeapon();
    Armor createArmor();
}
