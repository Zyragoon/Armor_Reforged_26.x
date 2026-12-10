package com.zyra.armor_reforged.datagen;

import com.zyra.armor_reforged.block.ModBlocks;
import com.zyra.armor_reforged.item.ModArmorMaterials;
import com.zyra.armor_reforged.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.STEEL_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.RHODONITE_CRYSTAL_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.JADE_CRYSTAL_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.OCEANIC_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_JADE);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_RHODONITE);
        blockModelGenerators.createAmethystCluster(ModBlocks.JADE_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.RHODONITE_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_JADE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_RHODONITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_JADE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_RHODONITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_JADE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_RHODONITE_BUD);
        blockModelGenerators.createTrivialCube(ModBlocks.GEMSTONE_REFINERY);
        blockModelGenerators.createTrivialCube(ModBlocks.JEWELER_TABLE);

        blockModelGenerators.createFurnace(ModBlocks.ALLOY_SMELTER, TexturedModel.ORIENTABLE);


    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.STEEL_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STEEL_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.JADE_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RHODONITE_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_PLATE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.OCEANIC_ESSENCE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.OCEANIC_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.OCEANIC_SMITHING_TEMPLATE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GEMSTONE_CHAMBER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FLAWED_JADE,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FLAWED_RHODONITE,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FINE_JADE,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FINE_RHODONITE,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FLAWLESS_JADE,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FLAWLESS_RHODONITE,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PERFECT_JADE,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PERFECT_RHODONITE,ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.STEEL_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STEEL_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STEEL_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STEEL_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STEEL_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateSpear(ModItems.STEEL_SPEAR);


        itemModelGenerators.generateTrimmableItem(ModItems.STEEL_HELMET, ModArmorMaterials.STEEL_KEY,
                ItemModelGenerators.TRIM_PREFIX_HELMET,false);
        itemModelGenerators.generateTrimmableItem(ModItems.STEEL_CHESTPLATE, ModArmorMaterials.STEEL_KEY,
                ItemModelGenerators.TRIM_PREFIX_CHESTPLATE,false);
        itemModelGenerators.generateTrimmableItem(ModItems.STEEL_LEGGINGS, ModArmorMaterials.STEEL_KEY,
                ItemModelGenerators.TRIM_PREFIX_LEGGINGS,false);
        itemModelGenerators.generateTrimmableItem(ModItems.STEEL_BOOTS, ModArmorMaterials.STEEL_KEY,
                ItemModelGenerators.TRIM_PREFIX_BOOTS,false);


        itemModelGenerators.generateTrimmableItem(ModItems.OCEANIC_HELMET, ModArmorMaterials.OCEANIC_KEY,
                ItemModelGenerators.TRIM_PREFIX_HELMET,false);
        itemModelGenerators.generateTrimmableItem(ModItems.OCEANIC_CHESTPLATE, ModArmorMaterials.OCEANIC_KEY,
                ItemModelGenerators.TRIM_PREFIX_CHESTPLATE,false);
        itemModelGenerators.generateTrimmableItem(ModItems.OCEANIC_LEGGINGS, ModArmorMaterials.OCEANIC_KEY,
                ItemModelGenerators.TRIM_PREFIX_LEGGINGS,false);
        itemModelGenerators.generateTrimmableItem(ModItems.OCEANIC_BOOTS, ModArmorMaterials.OCEANIC_KEY,
                ItemModelGenerators.TRIM_PREFIX_BOOTS,false);

        itemModelGenerators.generateFlatItem(
                ModBlocks.SMALL_JADE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(
                ModBlocks.MEDIUM_JADE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(
                ModBlocks.LARGE_JADE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(
                ModBlocks.JADE_CLUSTER.asItem(),
                ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(
                ModBlocks.SMALL_RHODONITE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(
                ModBlocks.MEDIUM_RHODONITE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(
                ModBlocks.LARGE_RHODONITE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(
                ModBlocks.RHODONITE_CLUSTER.asItem(),
                ModelTemplates.FLAT_ITEM);





    }
}
