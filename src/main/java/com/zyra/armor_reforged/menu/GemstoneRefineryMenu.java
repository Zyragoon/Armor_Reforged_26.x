
package com.zyra.armor_reforged.menu;

import com.zyra.armor_reforged.block.ModBlocks;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;

public class GemstoneRefineryMenu extends CraftingMenu {

    private final ContainerLevelAccess access;

    public GemstoneRefineryMenu(
            int containerId,
            Inventory inventory,
            ContainerLevelAccess access
    ) {
        super(containerId, inventory, access);
        this.access = access;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, ModBlocks.GEMSTONE_REFINERY);
    }
}
