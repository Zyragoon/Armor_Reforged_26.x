package com.zyra.armor_reforged.item.custom;

import com.zyra.armor_reforged.component.ModComponents;
import com.zyra.armor_reforged.tags.ModTags;
import net.minecraft.world.item.ItemStack;

public class GemstoneUpgradeHelper {

    public static final int MAX_SLOTS = 3;

    public static int getSlots(ItemStack stack) {
        return stack.getOrDefault(ModComponents.GEMSTONE_SLOTS, 0);
    }

    public static void setSlots(ItemStack stack, int slots) {
        stack.set(
                ModComponents.GEMSTONE_SLOTS,
                Math.clamp(slots, 0, MAX_SLOTS)
        );
    }

    public static boolean canAddSlot(ItemStack stack) {
        return isApplicable(stack) && getSlots(stack) < MAX_SLOTS;
    }

    public static boolean addSlot(ItemStack stack) {
        if (!canAddSlot(stack)) {
            return false;
        }

        setSlots(stack, getSlots(stack) + 1);
        return true;
    }

    public static boolean isApplicable(ItemStack stack) {
        return stack.is(ModTags.Items.GEMSTONE_CHAMBER_ELIGIBLE);
    }
}