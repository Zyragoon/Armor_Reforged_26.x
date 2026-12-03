package com.zyra.armor_reforged.menu;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class JewelerTableScreen extends AbstractContainerScreen<JewelerTableMenu> {

    public JewelerTableScreen(
            JewelerTableMenu menu,
            Inventory playerInventory,
            Component title
    ) {
        super(menu, playerInventory, title, 176, 166);
    }
}