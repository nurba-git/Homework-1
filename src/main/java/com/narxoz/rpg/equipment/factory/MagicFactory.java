package com.narxoz.rpg.equipment.factory;

import com.narxoz.rpg.equipment.weapon.Weapon;
import com.narxoz.rpg.equipment.weapon.WizardStaff;
import com.narxoz.rpg.equipment.armor.Armor;
import com.narxoz.rpg.equipment.armor.EnchantedRobes;

public class MagicFactory implements EquipmentFactory {

    public Weapon createWeapon() {
        return new WizardStaff();
    }

    public Armor createArmor() {
        return new EnchantedRobes();
    }
}
