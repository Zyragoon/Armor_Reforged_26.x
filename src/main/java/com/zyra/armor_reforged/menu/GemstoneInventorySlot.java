
package com.zyra.armor_reforged.menu;

import com.zyra.armor_reforged.item.custom.GemstoneUpgradeHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class GemstoneInventorySlot extends Slot {

    private final Container container;
    private final int gemstoneSlot;

    public GemstoneInventorySlot(
            Container container,
            int gemstoneSlot,
            int x,
            int y
    ) {
        super(container, 0, x, y);

        this.container = container;
        this.gemstoneSlot = gemstoneSlot;
    }

    public int getGemstoneSlot() {
        return gemstoneSlot;
    }

    public ItemStack getEquipment() {
        return container.getItem(0);
    }

    @Override
    public ItemStack getItem() {
        ItemStack equipment = getEquipment();

        if (equipment.isEmpty()) {
            return ItemStack.EMPTY;
        }

        if (gemstoneSlot >= GemstoneUpgradeHelper.getSlots(equipment)) {
            return ItemStack.EMPTY;
        }

        String gemstoneId =
                GemstoneUpgradeHelper.getInsertedGemstone(
                        equipment,
                        gemstoneSlot
                );

        if (gemstoneId.isEmpty()) {
            return ItemStack.EMPTY;
        }

        Identifier identifier = Identifier.parse(gemstoneId);

        var item = BuiltInRegistries.ITEM.getValue(identifier);

        if (item == Items.AIR) {
            return ItemStack.EMPTY;
        }

        return new ItemStack(item);
    }

    @Override
    public boolean hasItem() {
        return !getItem().isEmpty();
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        ItemStack equipment = getEquipment();

        if (equipment.isEmpty() || stack.isEmpty()) {
            return false;
        }

        if (gemstoneSlot >= GemstoneUpgradeHelper.getSlots(equipment)) {
            return false;
        }

        if (hasItem()) {
            return false;
        }

        return isGemstone(stack);
    }

    @Override
    public boolean mayPickup(
            net.minecraft.world.entity.player.Player player
    ) {
        ItemStack equipment = getEquipment();

        return !equipment.isEmpty()
                && gemstoneSlot < GemstoneUpgradeHelper.getSlots(equipment)
                && hasItem();
    }

    @Override
    public void set(ItemStack stack) {
        ItemStack equipment = getEquipment();

        if (equipment.isEmpty()) {
            return;
        }

        if (stack.isEmpty()) {
            GemstoneUpgradeHelper.setInsertedGemstone(
                    equipment,
                    gemstoneSlot,
                    ""
            );
        } else if (mayPlace(stack)) {
            String gemstoneId = BuiltInRegistries.ITEM
                    .getKey(stack.getItem())
                    .toString();

            GemstoneUpgradeHelper.setInsertedGemstone(
                    equipment,
                    gemstoneSlot,
                    gemstoneId
            );
        }

        container.setChanged();
    }

    @Override
    public ItemStack remove(int amount) {
        ItemStack gemstone = getItem();

        if (gemstone.isEmpty()) {
            return ItemStack.EMPTY;
        }

        GemstoneUpgradeHelper.setInsertedGemstone(
                getEquipment(),
                gemstoneSlot,
                ""
        );

        container.setChanged();

        return gemstone;
    }

    private boolean isGemstone(ItemStack stack) {
        return stack.is(com.zyra.armor_reforged.item.ModItems.FLAWED_RHODONITE)
                || stack.is(com.zyra.armor_reforged.item.ModItems.FINE_RHODONITE)
                || stack.is(com.zyra.armor_reforged.item.ModItems.FLAWLESS_RHODONITE)
                || stack.is(com.zyra.armor_reforged.item.ModItems.PERFECT_RHODONITE)
                || stack.is(com.zyra.armor_reforged.item.ModItems.FLAWED_JADE)
                || stack.is(com.zyra.armor_reforged.item.ModItems.FINE_JADE)
                || stack.is(com.zyra.armor_reforged.item.ModItems.FLAWLESS_JADE)
                || stack.is(com.zyra.armor_reforged.item.ModItems.PERFECT_JADE);
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return 1;
    }

}
