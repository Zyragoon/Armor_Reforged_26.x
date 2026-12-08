
package com.zyra.armor_reforged.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import com.zyra.armor_reforged.menu.GemstoneRefineryMenu;
import org.jspecify.annotations.Nullable;

public class GemstoneRefineryBlock extends Block {

    private static final Component CONTAINER_TITLE =
            Component.translatable("container.armor_reforged.gemstone_refinery");

    public GemstoneRefineryBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult
    ) {
        if (!level.isClientSide()) {
            player.openMenu(state.getMenuProvider(level, pos));
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    protected @Nullable MenuProvider getMenuProvider(
            BlockState state,
            Level level,
            BlockPos pos
    ) {
        return new SimpleMenuProvider(
                (containerId, inventory, player) ->
                        new GemstoneRefineryMenu(
                                containerId,
                                inventory,
                                ContainerLevelAccess.create(level, pos)
                        ),
                CONTAINER_TITLE
        );
    }
}
