package com.zyra.armor_reforged.creativemodetab;

import com.zyra.armor_reforged.ArmorReforged;
import com.zyra.armor_reforged.block.ModBlocks;
import com.zyra.armor_reforged.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final CreativeModeTab ARMOR_REFORGED = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(ArmorReforged.MOD_ID, "armor_reforged"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.STEEL_INGOT))
                    .title(Component.translatable("creativemodetab.armorreforged.armorreforged"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.STEEL_INGOT);
                        output.accept(ModItems.STEEL_NUGGET);


                        output.accept(ModItems.IRON_PLATE);
                        output.accept(ModItems.OCEANIC_ESSENCE);
                        output.accept(ModItems.OCEANIC_INGOT);
                        output.accept(ModItems.OCEANIC_SMITHING_TEMPLATE);
                        output.accept(ModItems.GEMSTONE_CHAMBER);

                        output.accept(ModItems.JADE_CHUNK);
                        output.accept(ModItems.FLAWED_JADE);
                        output.accept(ModItems.FINE_JADE);
                        output.accept(ModItems.FLAWLESS_JADE);
                        output.accept(ModItems.PERFECT_JADE);
                        
                        output.accept(ModItems.RHODONITE_CHUNK);
                        output.accept(ModItems.FLAWED_RHODONITE);
                        output.accept(ModItems.FINE_RHODONITE);
                        output.accept(ModItems.FLAWLESS_RHODONITE);
                        output.accept(ModItems.PERFECT_RHODONITE);

                        output.accept(ModBlocks.STEEL_BLOCK);
                        output.accept(ModBlocks.OCEANIC_BLOCK);
                        output.accept(ModBlocks.RHODONITE_CRYSTAL_BLOCK);
                        output.accept(ModBlocks.JADE_CRYSTAL_BLOCK);
                        output.accept(ModBlocks.ALLOY_SMELTER);
                        output.accept(ModBlocks.JEWELER_TABLE);
                        output.accept(ModBlocks.GEMSTONE_REFINERY);
                        output.accept(ModBlocks.BUDDING_JADE);
                        output.accept(ModBlocks.SMALL_JADE_BUD);
                        output.accept(ModBlocks.MEDIUM_JADE_BUD);
                        output.accept(ModBlocks.LARGE_JADE_BUD);
                        output.accept(ModBlocks.JADE_CLUSTER);
                        output.accept(ModBlocks.BUDDING_RHODONITE);
                        output.accept(ModBlocks.SMALL_RHODONITE_BUD);
                        output.accept(ModBlocks.MEDIUM_RHODONITE_BUD);
                        output.accept(ModBlocks.LARGE_RHODONITE_BUD);
                        output.accept(ModBlocks.RHODONITE_CLUSTER);

                        output.accept(ModItems.STEEL_HELMET);
                        output.accept(ModItems.STEEL_CHESTPLATE);
                        output.accept(ModItems.STEEL_LEGGINGS);
                        output.accept(ModItems.STEEL_BOOTS);

                        output.accept(ModItems.OCEANIC_HELMET);
                        output.accept(ModItems.OCEANIC_CHESTPLATE);
                        output.accept(ModItems.OCEANIC_LEGGINGS);
                        output.accept(ModItems.OCEANIC_BOOTS);

                        output.accept(ModItems.STEEL_SWORD);
                        output.accept(ModItems.STEEL_AXE);
                        output.accept(ModItems.STEEL_PICKAXE);
                        output.accept(ModItems.STEEL_HOE);
                        output.accept(ModItems.STEEL_SHOVEL);
                        output.accept(ModItems.STEEL_SPEAR);



                    })

                    .build());



    public static void registerModCreativeModeTabs() {
        ArmorReforged.LOGGER.info("Registering creative mode tabs for " + ArmorReforged.MOD_ID);

    }
}
