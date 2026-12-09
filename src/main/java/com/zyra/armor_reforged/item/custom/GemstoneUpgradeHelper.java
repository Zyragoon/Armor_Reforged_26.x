package com.zyra.armor_reforged.item.custom;

import com.zyra.armor_reforged.component.ModComponents;
import com.zyra.armor_reforged.tags.ModTags;
import net.minecraft.world.item.ItemStack;
import java.util.ArrayList;
import java.util.List;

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

    public static List<String> getInsertedGemstones(ItemStack stack) {
        return stack.getOrDefault(
                ModComponents.INSERTED_GEMSTONES,
                List.of()
        );
    }

    public static String getInsertedGemstone(ItemStack stack, int slot) {
        if (slot < 0 || slot >= getSlots(stack)) {
            return "";
        }

        List<String> gemstones = getInsertedGemstones(stack);

        if (slot >= gemstones.size()) {
            return "";
        }

        return gemstones.get(slot);
    }

    public static void setInsertedGemstone(
            ItemStack stack,
            int slot,
            String gemstoneId
    ) {
        if (slot < 0 || slot >= getSlots(stack)) {
            return;
        }

        List<String> gemstones = new ArrayList<>(getInsertedGemstones(stack));

        while (gemstones.size() < getSlots(stack)) {
            gemstones.add("");
        }

        gemstones.set(slot, gemstoneId == null ? "" : gemstoneId);

        stack.set(
                ModComponents.INSERTED_GEMSTONES,
                List.copyOf(gemstones)
        );
    }

    public static boolean hasGemstone(ItemStack stack, int slot) {
        return !getInsertedGemstone(stack, slot).isEmpty();
    }


}