package com.zyra.armor_reforged.component;

import com.mojang.serialization.Codec;
import com.zyra.armor_reforged.ArmorReforged;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import com.mojang.serialization.Codec;
import java.util.List;

public class ModComponents {

    public static final DataComponentType<Integer> GEMSTONE_SLOTS =
            Registry.register(
                    BuiltInRegistries.DATA_COMPONENT_TYPE,
                    Identifier.fromNamespaceAndPath(
                            ArmorReforged.MOD_ID,
                            "gemstone_slots"
                    ),
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.intRange(0, 3))
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );


    public static final DataComponentType<List<String>> INSERTED_GEMSTONES =
            Registry.register(
                    BuiltInRegistries.DATA_COMPONENT_TYPE,
                    Identifier.fromNamespaceAndPath(
                            ArmorReforged.MOD_ID,
                            "inserted_gemstones"
                    ),
                    DataComponentType.<List<String>>builder()
                            .persistent(Codec.list(Codec.STRING))
                            .networkSynchronized(
                                    ByteBufCodecs.STRING_UTF8.apply(
                                            ByteBufCodecs.list()
                                    )
                            )
                            .build()
            );




    public static void initialize() {
    }
}
