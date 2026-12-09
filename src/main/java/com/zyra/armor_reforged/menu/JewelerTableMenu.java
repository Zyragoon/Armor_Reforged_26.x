package com.zyra.armor_reforged.menu;

import com.zyra.armor_reforged.block.ModBlocks;
import com.zyra.armor_reforged.block.entity.custom.JewelerTableBlockEntity;
import com.zyra.armor_reforged.item.custom.GemstoneUpgradeOperation;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;


public class JewelerTableMenu extends AbstractContainerMenu {

    private final Container container;
    private final ContainerLevelAccess access;
    private final JewelerTableBlockEntity blockEntity;

    // Client-side constructor
    public JewelerTableMenu(int containerId, Inventory playerInventory) {
        this(
                containerId,
                playerInventory,
                new SimpleContainer(JewelerTableBlockEntity.SLOT_COUNT),
                ContainerLevelAccess.NULL,
                null
        );
    }

    // Server-side constructor
    public JewelerTableMenu(
            int containerId,
            Inventory playerInventory,
            Container container,
            ContainerLevelAccess access,
            JewelerTableBlockEntity blockEntity
    ) {
        super(ModMenuTypes.JEWELER_TABLE, containerId);

        this.container = container;
        this.access = access;
        this.blockEntity = blockEntity;

        // Equipment input
        addSlot(new Slot(container, 0, 44, 35));

        // Gemstone Chamber input
        addSlot(new Slot(container, 1, 80, 35));

        // Output
        addSlot(new Slot(container, 2, 134, 35) {

            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                return !getItem().isEmpty()
                        && player.experienceLevel >= GemstoneUpgradeOperation.EXPERIENCE_COST;
            }

            @Override
            public void onTake(Player player, ItemStack stack) {
                if (!player.level().isClientSide()) {

                    // Consume the equipment and Gemstone Chamber
                    container.removeItem(JewelerTableBlockEntity.EQUIPMENT_SLOT, 1);
                    container.removeItem(JewelerTableBlockEntity.GEMSTONE_SLOT, 1);

                    // Deduct experience levels
                    player.giveExperienceLevels(
                            -GemstoneUpgradeOperation.EXPERIENCE_COST
                    );

                    // Recalculate the output
                    container.setItem(
                            JewelerTableBlockEntity.OUTPUT_SLOT,
                            ItemStack.EMPTY
                    );
                }
            }
        });

        // Gemstone slots
        addSlot(new GemstoneInventorySlot(container, 0, 8, 17));
        addSlot(new GemstoneInventorySlot(container, 1, 8, 35));
        addSlot(new GemstoneInventorySlot(container, 2, 8, 53));

        // Player inventory
        addStandardInventorySlots(playerInventory, 8, 84);
    }


    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, ModBlocks.JEWELER_TABLE);
    }
}