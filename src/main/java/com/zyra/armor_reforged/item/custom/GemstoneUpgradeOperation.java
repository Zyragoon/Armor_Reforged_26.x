package com.zyra.armor_reforged.item.custom;

import com.zyra.armor_reforged.item.ModItems;
import net.minecraft.world.item.ItemStack;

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

    public static boolean isValid(ItemStack equipment, ItemStack chamber) {
        return !createResult(equipment, chamber).isEmpty();
    }
}