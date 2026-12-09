
package com.zyra.armor_reforged.item.custom;

import com.zyra.armor_reforged.item.ModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.BuiltInRegistries;

public class GemstoneUpgradeOperation {

    public static final int EXPERIENCE_COST = 5;


    public static ItemStack createResult(ItemStack equipment, ItemStack chamber) {
        if (equipment.isEmpty() || chamber.isEmpty()) {
            return ItemStack.EMPTY;
        }

        if (!chamber.is(ModItems.GEMSTONE_CHAMBER)) {
            return ItemStack.EMPTY;
        }

        if (!GemstoneUpgradeHelper.canAddSlot(equipment)) {
            return ItemStack.EMPTY;
        }

        ItemStack result = equipment.copy();

        if (!GemstoneUpgradeHelper.addSlot(result)) {
            return ItemStack.EMPTY;
        }

        return result;
    }


    public static ItemStack createResult(
            ItemStack equipment,
            ItemStack gemstone,
            int selectedSlot
    ) {
        if (equipment.isEmpty() || gemstone.isEmpty()) {
            return ItemStack.EMPTY;
        }

        // Make sure this is an actual gemstone
        if (!isGemstone(gemstone)) {
            return ItemStack.EMPTY;
        }

        // Make sure the selected slot is unlocked
        if (selectedSlot < 0 ||
                selectedSlot >= GemstoneUpgradeHelper.getSlots(equipment)) {
            return ItemStack.EMPTY;
        }

        // Make sure the selected slot is empty
        if (GemstoneUpgradeHelper.hasGemstone(equipment, selectedSlot)) {
            return ItemStack.EMPTY;
        }

        ItemStack result = equipment.copy();

        String gemstoneId =
                BuiltInRegistries.ITEM.getKey(gemstone.getItem()).toString();

        GemstoneUpgradeHelper.setInsertedGemstone(
                result,
                selectedSlot,
                gemstoneId
        );

        return result;
    }

    private static boolean isGemstone(ItemStack stack) {
        return stack.is(ModItems.FLAWED_RHODONITE)
                || stack.is(ModItems.FINE_RHODONITE)
                || stack.is(ModItems.FLAWLESS_RHODONITE)
                || stack.is(ModItems.PERFECT_RHODONITE)
                || stack.is(ModItems.FLAWED_JADE)
                || stack.is(ModItems.FINE_JADE)
                || stack.is(ModItems.FLAWLESS_JADE)
                || stack.is(ModItems.PERFECT_JADE);
    }

    public static boolean isValid(ItemStack equipment, ItemStack chamber) {
        return !createResult(equipment, chamber).isEmpty();
    }
}
