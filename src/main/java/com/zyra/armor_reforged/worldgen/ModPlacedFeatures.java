package com.zyra.armor_reforged.worldgen;

import com.zyra.armor_reforged.ArmorReforged;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> RHODONITE_GEODE =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(
                            ArmorReforged.MOD_ID,
                            "rhodonite_geode"
                    )
            );

    public static final ResourceKey<PlacedFeature> JADE_GEODE =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(
                            ArmorReforged.MOD_ID,
                            "jade_geode"
                    )
            );

    public static void configure(BootstrapContext<PlacedFeature> context) {

        registerPlacedGeode(
                context,
                RHODONITE_GEODE,
                ModConfiguredFeatures.RHODONITE_GEODE
        );

        registerPlacedGeode(
                context,
                JADE_GEODE,
                ModConfiguredFeatures.JADE_GEODE
        );
    }

    private static void registerPlacedGeode(
            BootstrapContext<PlacedFeature> context,
            ResourceKey<PlacedFeature> placedKey,
            ResourceKey<ConfiguredFeature<?, ?>> configuredKey
    ) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures =
                context.lookup(Registries.CONFIGURED_FEATURE);

        Holder<ConfiguredFeature<?, ?>> geode =
                configuredFeatures.getOrThrow(configuredKey);

        List<PlacementModifier> modifiers = List.of(
                RarityFilter.onAverageOnceEvery(256),
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(
                        VerticalAnchor.absolute(-58),
                        VerticalAnchor.absolute(30)
                ),
                BiomeFilter.biome()
        );

        context.register(
                placedKey,
                new PlacedFeature(geode, modifiers)
        );
    }

}