package com.zyra.armor_reforged;

import com.zyra.armor_reforged.menu.AlloySmelterScreen;
import com.zyra.armor_reforged.menu.JewelerTableScreen;
import com.zyra.armor_reforged.menu.ModMenuTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import com.zyra.armor_reforged.component.ModComponents;
import com.zyra.armor_reforged.item.custom.GemstoneUpgradeHelper;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;

public class ArmorReforgedClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        MenuScreens.register(
                ModMenuTypes.ALLOY_SMELTER,
                AlloySmelterScreen::new

        );
        MenuScreens.register(
                ModMenuTypes.JEWELER_TABLE,
                JewelerTableScreen::new
        );

        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {
            int slots = GemstoneUpgradeHelper.getSlots(stack);

            // Don't display anything if the equipment has no unlocked slots.
            if (slots <= 0) {
                return;
            }

            // Tooltip heading
            lines.add(
                    Component.translatable("tooltip.armor_reforged.gemstone_slots")
                            .withStyle(ChatFormatting.GRAY)
            );

            // Build the gemstone slot display.
            Component slotLine = Component.empty();

            for (int i = 0; i < slots; i++) {
                if (i > 0) {
                    slotLine = slotLine.copy().append(Component.literal(" "));
                }

                String gemstone =
                        GemstoneUpgradeHelper.getInsertedGemstone(stack, i);

                int color = switch (gemstone) {
                    // Rhodonite
                    case "armor_reforged:flawed_rhodonite" -> 0x963D48;
                    case "armor_reforged:fine_rhodonite" -> 0xD85B65;
                    case "armor_reforged:flawless_rhodonite" -> 0xF08091;
                    case "armor_reforged:perfect_rhodonite" -> 0xFFB3C1;

                    // Jade
                    case "armor_reforged:flawed_jade" -> 0x34744C;
                    case "armor_reforged:fine_jade" -> 0x58B878;
                    case "armor_reforged:flawless_jade" -> 0x83D69C;
                    case "armor_reforged:perfect_jade" -> 0xB5F0C5;

                    // Empty or unrecognized gemstone
                    default -> 0xB0B0B0;
                };

                slotLine = slotLine.copy().append(
                        Component.literal("[ ]")
                                .withStyle(style -> style.withColor(color))
                );
            }

            lines.add(slotLine);
        });



    }
}