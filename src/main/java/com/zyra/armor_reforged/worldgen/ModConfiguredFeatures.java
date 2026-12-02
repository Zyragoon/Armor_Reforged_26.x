
package com.zyra.armor_reforged.worldgen;

import com.zyra.armor_reforged.ArmorReforged;
import com.zyra.armor_reforged.block.ModBlocks;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.GeodeBlockSettings;
import net.minecraft.world.level.levelgen.GeodeCrackSettings;
import net.minecraft.world.level.levelgen.GeodeLayerSettings;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.GeodeConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.block.Block;

import java.util.List;

public class ModConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> RHODONITE_GEODE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    Identifier.fromNamespaceAndPath(
                            ArmorReforged.MOD_ID,
                            "rhodonite_geode"
                    )
            );

    public static final ResourceKey<ConfiguredFeature<?, ?>> JADE_GEODE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    Identifier.fromNamespaceAndPath(
                            ArmorReforged.MOD_ID,
                            "jade_geode"
                    )
            );


    private static void registerGeode(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key,
            Block crystalBlock,
            Block buddingBlock,
            List<BlockState> innerPlacements
    ) {
        GeodeBlockSettings blockSettings = new GeodeBlockSettings(
                BlockStateProvider.simple(Blocks.AIR),
                BlockStateProvider.simple(crystalBlock),
                BlockStateProvider.simple(buddingBlock),
                BlockStateProvider.simple(Blocks.CALCITE),
                BlockStateProvider.simple(Blocks.SMOOTH_BASALT),
                innerPlacements,
                BlockTags.FEATURES_CANNOT_REPLACE,
                BlockTags.GEODE_INVALID_BLOCKS
        );

        GeodeLayerSettings layerSettings = new GeodeLayerSettings(
                1.7, 2.2, 3.2, 4.2
        );

        GeodeCrackSettings crackSettings = new GeodeCrackSettings(
                0.95, 2.0, 2
        );

        GeodeConfiguration geodeConfiguration = new GeodeConfiguration(
                blockSettings,
                layerSettings,
                crackSettings,
                0.35,
                0.083,
                true,
                UniformInt.of(4, 6),
                UniformInt.of(3, 4),
                UniformInt.of(1, 2),
                -16,
                16,
                0.05,
                1
        );

        context.register(
                key,
                new ConfiguredFeature<>(
                        Feature.GEODE,
                        geodeConfiguration
                )
        );
    }


    public static void configure(
            BootstrapContext<ConfiguredFeature<?, ?>> context
    ) {
        registerGeode(
                context,
                RHODONITE_GEODE,
                ModBlocks.RHODONITE_CRYSTAL_BLOCK,
                ModBlocks.BUDDING_RHODONITE,
                List.of(
                        ModBlocks.SMALL_RHODONITE_BUD.defaultBlockState(),
                        ModBlocks.MEDIUM_RHODONITE_BUD.defaultBlockState(),
                        ModBlocks.LARGE_RHODONITE_BUD.defaultBlockState(),
                        ModBlocks.RHODONITE_CLUSTER.defaultBlockState()
                )
        );

        registerGeode(
                context,
                JADE_GEODE,
                ModBlocks.JADE_CRYSTAL_BLOCK,
                ModBlocks.BUDDING_JADE,
                List.of(
                        ModBlocks.SMALL_JADE_BUD.defaultBlockState(),
                        ModBlocks.MEDIUM_JADE_BUD.defaultBlockState(),
                        ModBlocks.LARGE_JADE_BUD.defaultBlockState(),
                        ModBlocks.JADE_CLUSTER.defaultBlockState()
                )
        );
    }
}

