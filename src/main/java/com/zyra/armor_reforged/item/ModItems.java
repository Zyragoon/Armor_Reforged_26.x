package com.zyra.armor_reforged.item;

import com.zyra.armor_reforged.ArmorReforged;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.function.Function;

public class ModItems {

    public static final Item STEEL_INGOT = registerItem("steel_ingot", Item::new);
    public static final Item JADE_CHUNK = registerItem("jade_chunk", Item::new);
    public static final Item RHODONITE_CHUNK = registerItem("rhodonite_chunk", Item::new);
    public static final Item STEEL_NUGGET = registerItem("steel_nugget", Item::new);
    public static final Item IRON_PLATE = registerItem("iron_plate", Item::new);
    public static final Item OCEANIC_ESSENCE = registerItem("oceanic_essence", Item::new);
    public static final Item OCEANIC_INGOT = registerItem("oceanic_ingot", Item::new);
    public static final Item OCEANIC_SMITHING_TEMPLATE = registerItem("oceanic_smithing_template", Item::new);
    public static final Item GEMSTONE_CHAMBER = registerItem("gemstone_chamber", Item::new);

    public static final Item FLAWED_RHODONITE = registerItem("flawed_rhodonite", Item::new);
    public static final Item FINE_RHODONITE = registerItem("fine_rhodonite", Item::new);
    public static final Item FLAWLESS_RHODONITE = registerItem("flawless_rhodonite", Item::new);
    public static final Item PERFECT_RHODONITE = registerItem("perfect_rhodonite", Item::new);

    public static final Item FLAWED_JADE = registerItem("flawed_jade", Item::new);
    public static final Item FINE_JADE = registerItem("fine_jade", Item::new);
    public static final Item FLAWLESS_JADE = registerItem("flawless_jade", Item::new);
    public static final Item PERFECT_JADE = registerItem("perfect_jade", Item::new);


    public static final Item STEEL_SWORD = registerItem("steel_sword",
            properties -> new Item(properties.sword(ModToolMaterials.STEEL, 3f,-2.4f)));
    public static final Item STEEL_PICKAXE = registerItem("steel_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolMaterials.STEEL,1f,-2.8f)));
    public static final Item STEEL_AXE = registerItem("steel_axe",
            properties -> new AxeItem(ModToolMaterials.STEEL,6f,-3.1f,properties));
    public static final Item STEEL_HOE = registerItem("steel_hoe",
            properties -> new HoeItem(ModToolMaterials.STEEL,-2.0f,-0.5f, properties));
    public static final Item STEEL_SHOVEL = registerItem("steel_shovel",
            properties -> new ShovelItem(ModToolMaterials.STEEL,1.5f,-3.0f,properties));
    public static final Item STEEL_SPEAR = registerItem("steel_spear",
            properties -> new Item(properties.spear(ModToolMaterials.STEEL,1.0f,1.05f,0.55f,3.0f,10.5f,6.5f,5.1f,10.5f,4.6f)));



    public static final Item STEEL_HELMET = registerItem("steel_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.STEEL_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final Item STEEL_CHESTPLATE = registerItem("steel_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.STEEL_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item STEEL_LEGGINGS = registerItem("steel_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.STEEL_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item STEEL_BOOTS = registerItem("steel_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.STEEL_ARMOR_MATERIAL, ArmorType.BOOTS)));

    public static final Item OCEANIC_HELMET = registerItem("oceanic_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.OCEANIC_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final Item OCEANIC_CHESTPLATE = registerItem("oceanic_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.OCEANIC_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item OCEANIC_LEGGINGS = registerItem("oceanic_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.OCEANIC_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item OCEANIC_BOOTS = registerItem("oceanic_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.OCEANIC_ARMOR_MATERIAL, ArmorType.BOOTS)));









    private static Item registerItem(String name, Function<Item.Properties, Item> function){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(ArmorReforged.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ArmorReforged.MOD_ID, name)))));
    }


    public static void registerModItems() {
        ArmorReforged.LOGGER.info("Registering Mod Items for "+ ArmorReforged.MOD_ID);


    }
}
