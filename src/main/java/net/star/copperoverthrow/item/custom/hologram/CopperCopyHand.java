package net.star.copperoverthrow.item.custom.hologram;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.star.copperoverthrow.CommonConfig;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.component.ModDataComponents;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CopperCopyHand extends AbstractHologramBuilderTool {

    public CopperCopyHand(Properties properties, Block block) {
        super(properties, block);
    }

    @Override
    protected boolean canDestroyHologramsOnClear() {
        return false;
    }

    @Override
    protected boolean handleFirstSelection(UseOnContext context, ItemStack stack, Direction dir, BlockPos targetPos) {
        Level level = context.getLevel();
        BlockPos clickedPos = context.getClickedPos();

        if (!(level.getBlockState(clickedPos).getBlock() instanceof HologramBlock clickedHologram)) {
            return false;
        }

        selectFirst(stack, dir, targetPos);
        List<BlockPos> previewPositions = getAdjacentHologramBlocks(clickedPos, level, clickedHologram);
        stack.set(ModDataComponents.TEMPORAL_BLOCKPOS_LIST, previewPositions);
        stack.set(ModDataComponents.TARGET_BLOCK, level.getBlockState(clickedPos).getBlock());

        List<BlockPos> relativeOffsets = new ArrayList<>(previewPositions.size());
        for (BlockPos worldPos : previewPositions) {
            relativeOffsets.add(worldPos.subtract(targetPos));
        }
        stack.set(ModDataComponents.TEMPORAL_BLOCKPOS_OFFSET_LIST, relativeOffsets);

        return true;
    }

    public static List<BlockPos> getAdjacentHologramBlocks(BlockPos initialPos, Level level, Block targetBlock) {
        Set<BlockPos> visited = new HashSet<>();
        List<BlockPos> toCopy = new ArrayList<>();
        List<BlockPos> toCheck = new ArrayList<>();

        visited.add(initialPos);
        toCopy.addFirst(initialPos);
        toCheck.addFirst(initialPos);

        while (!toCheck.isEmpty() && toCopy.size() < CommonConfig.MEASURE_MAX_DISTANCE.get() * Mth.PI) {
            int r = 1;
            BlockPos comparable = toCheck.removeLast();

            for (BlockPos pos : BlockPos.betweenClosed(comparable.offset(-r, -r, -r), comparable.offset(r, r, r))) {
                BlockState state = level.getBlockState(pos);
                BlockPos immutablePos = pos.immutable();

                if (state.is(targetBlock) && !visited.contains(immutablePos)) {
                    toCheck.add(immutablePos);
                    toCopy.add(immutablePos);
                    visited.add(immutablePos);
                }
            }
        }
        return toCopy;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (!(entity instanceof Player player) || level.isClientSide) return;
        if (stack.get(ModDataComponents.IS_USED) == null || !isSelected) return;

        BlockPos initialPos = stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS);
        BlockPos secondaryPos = getBlockLookedAt(player);

        if (initialPos == null || secondaryPos == null) return;

        BlockPos lastLookedAtPos = stack.get(ModDataComponents.TEMPORARY_LAST_REGISTERED_BLOCK);

        if (!secondaryPos.equals(lastLookedAtPos)) {
            List<BlockPos> relativeOffsets = stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_OFFSET_LIST);
            if (relativeOffsets == null || relativeOffsets.isEmpty()) return;

            List<BlockPos> newPreviewPositions = new ArrayList<>(relativeOffsets.size());
            for (BlockPos offset : relativeOffsets) {
                newPreviewPositions.add(secondaryPos.offset(offset));
            }

            stack.set(ModDataComponents.TEMPORAL_BLOCKPOS_LIST, newPreviewPositions);
            stack.set(ModDataComponents.TEMPORARY_LAST_REGISTERED_BLOCK, secondaryPos);
        }
    }

    @Override
    protected void selectSecond(ItemStack stack) {
    }
}
