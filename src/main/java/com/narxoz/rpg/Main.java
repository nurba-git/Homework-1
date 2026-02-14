package com.narxoz.rpg;

import com.narxoz.rpg.character.Character;
import com.narxoz.rpg.equipment.factory.*;
import com.narxoz.rpg.factory.*;

public class Main {

    public static void main(String[] args) {

        CharacterCreator warriorCreator = new WarriorCreator();
        Character warrior = warriorCreator.createCharacter("Guts");

        EquipmentFactory medieval = new MedievalFactory();
        warrior.equipWeapon(medieval.createWeapon());
        warrior.equipArmor(medieval.createArmor());

        warrior.displayStats();
        warrior.displayEquipment();
        warrior.useSpecialAbility();

        System.out.println();

        CharacterCreator mageCreator = new MageCreator();
        Character mage = mageCreator.createCharacter("Gojo");

        EquipmentFactory magic = new MagicFactory();
        mage.equipWeapon(magic.createWeapon());
        mage.equipArmor(magic.createArmor());

        mage.displayStats();
        mage.displayEquipment();
        mage.useSpecialAbility();

        System.out.println();

        CharacterCreator archerCreator = new ArcherCreator();
        Character archer = archerCreator.createCharacter("Robin");

        EquipmentFactory ranger = new RangerFactory();
        archer.equipWeapon(ranger.createWeapon());
        archer.equipArmor(ranger.createArmor());

        archer.displayStats();
        archer.displayEquipment();
        archer.useSpecialAbility();
    }
}
