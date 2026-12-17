package net.star.copperoverthrow.item.custom.hologram;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.star.copperoverthrow.CommonConfig;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.item.custom.AbstractRepairableCopperItem;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CopperEraser extends AbstractRepairableCopperItem {
    public CopperEraser(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos initialPos = context.getClickedPos();
        Block targetBlock = level.getBlockState(initialPos).getBlock();
        Player player = context.getPlayer();

        if (player == null) return InteractionResult.PASS;
        ItemStack stack = player.getMainHandItem();

        if (!level.isClientSide && targetBlock instanceof HologramBlock) {
            List<BlockPos> toDelete = blocksToDestroy(targetBlock, initialPos, level);

            for (BlockPos pos : toDelete) {
                if (!level.getBlockState(pos).getValue(HologramBlock.PLACED_BY_RULER)){
                    player.addItem(new ItemStack(level.getBlockState(pos).getBlock().asItem()));
                }

                level.destroyBlock(pos, false, player);
                EquipmentSlot equipmentslot = context.getHand() == InteractionHand.OFF_HAND
                        ? EquipmentSlot.OFFHAND
                        : EquipmentSlot.MAINHAND;
                stack.hurtAndBreak(1, player, equipmentslot);
            }
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    private List<BlockPos> blocksToDestroy(Block targetBlock, BlockPos initialPos, Level level) {
        Set<BlockPos> visited = new HashSet<>();
        List<BlockPos> toDelete = new ArrayList<>();
        List<BlockPos> toCheck = new ArrayList<>();

        visited.add(initialPos);
        toDelete.addFirst(initialPos);
        toCheck.addFirst(initialPos);

        while (!toCheck.isEmpty() && toDelete.size() < CommonConfig.MEASURE_MAX_DISTANCE.get() * Mth.PI) {
            int r = 1;
            BlockPos comparable = toCheck.removeLast();

            for (BlockPos pos : BlockPos.betweenClosed(comparable.offset(-r, -r, -r), comparable.offset(r, r, r))) {
                BlockState state = level.getBlockState(pos);
                BlockPos immutablePos = pos.immutable();

                if (state.is(targetBlock) && !visited.contains(immutablePos)) {
                    toCheck.add(immutablePos);
                    toDelete.add(immutablePos);
                    visited.add(immutablePos);
                }
            }
        }
        return toDelete;
    }
}
