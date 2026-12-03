package com.zyra.armor_reforged.block.custom;

import com.zyra.armor_reforged.block.entity.custom.JewelerTableBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class JewelerTableBlock extends Block implements EntityBlock {

    public JewelerTableBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new JewelerTableBlockEntity(pos, state);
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
            if (level.getBlockEntity(pos) instanceof JewelerTableBlockEntity blockEntity) {
                player.openMenu(blockEntity);
            }
        }

        return InteractionResult.SUCCESS;
    }
}