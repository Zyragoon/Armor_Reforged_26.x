package com.zyra.armor_reforged;

import com.zyra.armor_reforged.block.ModBlocks;
import com.zyra.armor_reforged.block.entity.ModBlockEntities;

import com.zyra.armor_reforged.component.ModComponents;
import com.zyra.armor_reforged.creativemodetab.ModCreativeModeTabs;
import com.zyra.armor_reforged.item.ArmorSetBonuses;
import com.zyra.armor_reforged.item.ModArmorSets;
import com.zyra.armor_reforged.item.ModItems;

import com.zyra.armor_reforged.menu.ModMenuTypes;

import com.zyra.armor_reforged.recipe.ModRecipes;
import com.zyra.armor_reforged.worldgen.ModPlacedFeatures;
import net.fabricmc.api.ModInitializer;


import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.level.levelgen.GenerationStep;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArmorReforged implements ModInitializer {
	public static final String MOD_ID = "armor_reforged";



	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModBlockEntities.initialize();
		ModMenuTypes.initialize();
		ModRecipes.registerModRecipes();
		ModArmorSets.registerSets();
		ArmorSetBonuses.register();
		ModLootTableModifiers.modifyLootTables();
		ModComponents.initialize();



		BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.RHODONITE_GEODE);
		BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.JADE_GEODE);

	}
}