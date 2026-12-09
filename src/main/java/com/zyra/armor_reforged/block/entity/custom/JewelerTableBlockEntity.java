
package com.zyra.armor_reforged.block.entity.custom;

import com.zyra.armor_reforged.block.entity.ImplementedInventory;
import com.zyra.armor_reforged.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import com.zyra.armor_reforged.menu.JewelerTableMenu;
import com.zyra.armor_reforged.item.custom.GemstoneUpgradeOperation;


public class JewelerTableBlockEntity extends BlockEntity
        implements ImplementedInventory, MenuProvider {

    public static final int EQUIPMENT_SLOT = 0;
    public static final int GEMSTONE_SLOT = 1;
    public static final int OUTPUT_SLOT = 2;
    public static final int SLOT_COUNT = 3;

    private final NonNullList<ItemStack> items =
            NonNullList.withSize(SLOT_COUNT, ItemStack.EMPTY);

    public JewelerTableBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.JEWELER_TABLE_BE, pos, state);
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return items;
    }



    @Override
    public void setItem(int slot, ItemStack stack) {
        items.set(slot, stack);
        updateResult();
        setChanged();
    }




    @Override
    public void setChanged() {
        super.setChanged();
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return slot != OUTPUT_SLOT;
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        loadItems(input);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        saveItems(output);
        super.saveAdditional(output);
    }

    private void loadItems(ValueInput input) {
        net.minecraft.world.ContainerHelper.loadAllItems(input, items);
    }

    private void saveItems(ValueOutput output) {
        net.minecraft.world.ContainerHelper.saveAllItems(output, items);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.armor_reforged.jeweler_table");
    }

    @Override
    public AbstractContainerMenu createMenu(
            int containerId,
            Inventory playerInventory,
            Player player
    ) {
        return new JewelerTableMenu(
                containerId,
                playerInventory,
                this,
                level != null
                        ? net.minecraft.world.inventory.ContainerLevelAccess.create(level, worldPosition)
                        : net.minecraft.world.inventory.ContainerLevelAccess.NULL,
                this
        );
    }

    private void updateResult() {
        ItemStack equipment = items.get(EQUIPMENT_SLOT);
        ItemStack chamber = items.get(GEMSTONE_SLOT);

        items.set(
                OUTPUT_SLOT,
                GemstoneUpgradeOperation.createResult(equipment, chamber)
        );
    }

}
