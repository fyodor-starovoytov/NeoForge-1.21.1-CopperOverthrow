package net.star.copperoverthrow.item.custom.hologram;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.star.copperoverthrow.component.ModDataComponents;
import net.star.copperoverthrow.item.custom.AbstractRepairableCopperItem;
import net.star.copperoverthrow.util.ModTags;

import java.util.ArrayList;
import java.util.List;

public class AbstractHologramBuilderTool extends AbstractRepairableCopperItem {
    public AbstractHologramBuilderTool(Properties properties) {
        super(properties);
    }


    protected BlockPos getBlockLookedAt(Player player) {
        BlockHitResult traceResult = player.level().clip(new ClipContext(player.getEyePosition(1f),
                (player.getEyePosition(1f).add(player.getViewVector(1f).scale(3f))),
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        BlockPos secondaryPos = traceResult.getBlockPos();
        return secondaryPos;
    }
    protected boolean isNotSelecting(ItemStack stack){
        return stack.get(ModDataComponents.TEMPORAL_DIRECTION) == null
                && stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS) == null
                && stack.get(ModDataComponents.IS_USED) == null;
    }
    protected boolean isSelecting(ItemStack stack){
        return stack.get(ModDataComponents.TEMPORAL_DIRECTION) != null
                && stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS) != null
                && stack.get(ModDataComponents.IS_USED) != null;
    }
    protected boolean isValidToClearSelection(ItemStack stack, Player player){
        return stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS) != null && player.isShiftKeyDown() && stack.is(ModTags.Items.C_TOOLS_HOLOGRAM_TOOL);
    }

    protected void selectFirst(ItemStack stack, Direction dir, BlockPos pos){
        stack.set(ModDataComponents.TEMPORAL_DIRECTION, dir);
        stack.set(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS, pos);
        stack.set(ModDataComponents.IS_USED, 1);
    }
    protected void selectSecond(ItemStack stack){
        stack.set(ModDataComponents.IS_USED, null);
    }

    protected InteractionResult cancelSelection(ItemStack stack, Level level, Block hologramBlock){
        stack.set(ModDataComponents.IS_USED, null);
        stack.set(ModDataComponents.TEMPORAL_DIRECTION, null);
        stack.set(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS, null);

        if (stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST) != null) {
            List<BlockPos> toDelete = new ArrayList<>(stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST));
            for (var position : toDelete) {
                if (level.getBlockState(position).is(hologramBlock)) {
                    level.destroyBlock(position, false);
                }
            }
            stack.set(ModDataComponents.TEMPORAL_BLOCKPOS_LIST, null);
        }
        return InteractionResult.SUCCESS;
    }
}
