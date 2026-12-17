package net.star.copperoverthrow.item.custom.hologram;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.star.copperoverthrow.block.ModBlocks;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.component.ModDataComponents;
import net.star.copperoverthrow.item.custom.AbstractRepairableCopperItem;
import net.star.copperoverthrow.util.ModTags;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractHologramBuilderTool extends AbstractRepairableCopperItem {

    public AbstractHologramBuilderTool(Properties properties) {
        super(properties);
    }

    /**
     * Hook for choosing the initial position on block click.
     */
    protected boolean handleFirstSelection(UseOnContext context, ItemStack stack, Direction dir, BlockPos targetPos) {
        selectFirst(stack, dir, targetPos);
        return true;
    }

    /**
     * Hook determining whether clearing a selection destroys placed hologram blocks in the world.
     */
    protected boolean canDestroyHologramsOnClear() {
        return true;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Direction dir = context.getClickedFace();
        BlockPos pos = context.getClickedPos().relative(dir);
        ItemStack stack = context.getItemInHand();
        Player player = context.getPlayer();

        if (player == null) return InteractionResult.PASS;

        if (isValidToClearSelection(stack, player)) {
            if (!level.isClientSide) {
                cancelSelection(stack, level);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        if (!level.isClientSide) {
            if (isNotSelecting(stack)) {
                return handleFirstSelection(context, stack, dir, pos)
                        ? InteractionResult.SUCCESS
                        : InteractionResult.PASS;
            } else if (isSelecting(stack)) {
                return lockAndPlacePreview(level, player, stack, context.getHand())
                        ? InteractionResult.SUCCESS
                        : InteractionResult.PASS;
            }
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);

        if (isValidToClearSelection(stack, player)) {
            if (!level.isClientSide) {
                cancelSelection(stack, level);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }

        if (!level.isClientSide && isSelecting(stack)) {
            return lockAndPlacePreview(level, player, stack, usedHand)
                    ? InteractionResultHolder.success(stack)
                    : InteractionResultHolder.pass(stack);
        }

        return InteractionResultHolder.pass(stack);
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return false;
    }

    protected boolean lockAndPlacePreview(Level level, Player player, ItemStack stack, InteractionHand hand) {
        List<BlockPos> posList = stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST);
        selectSecond(stack);

        if (posList == null) return false;

        EquipmentSlot equipmentSlot = hand == InteractionHand.OFF_HAND
                ? EquipmentSlot.OFFHAND
                : EquipmentSlot.MAINHAND;

        Block targetBlock = ModBlocks.HOLOGRAM_BLOCK.get();
        Block b = stack.get(ModDataComponents.TARGET_BLOCK);
        if (b != null) targetBlock = b;

        for (BlockPos blockPos : posList) {
            if (level.getBlockState(blockPos).isAir()) {
                level.setBlockAndUpdate(blockPos, targetBlock.defaultBlockState().setValue(HologramBlock.PLACED_BY_RULER, true));
                stack.hurtAndBreak(1, player, equipmentSlot);
            }
        }
        return true;
    }

    protected InteractionResult cancelSelection(ItemStack stack, Level level) {
        stack.set(ModDataComponents.IS_USED, null);
        stack.set(ModDataComponents.TEMPORAL_DIRECTION, null);
        stack.set(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS, null);
        stack.set(ModDataComponents.TEMPORARY_LAST_REGISTERED_BLOCK, null);
        stack.set(ModDataComponents.TEMPORAL_BLOCKPOS_OFFSET_LIST, null);

        List<BlockPos> currentList = stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST);
        if (currentList != null) {
            if (canDestroyHologramsOnClear()) {
                Block targetBlock = ModBlocks.HOLOGRAM_BLOCK.get();
                Block b = stack.get(ModDataComponents.TARGET_BLOCK);
                if (b != null) targetBlock = b;
                List<BlockPos> toDelete = new ArrayList<>(currentList);
                for (BlockPos position : toDelete) {
                    if (level.getBlockState(position).is(targetBlock)) {
                        level.destroyBlock(position, false);
                    }
                }
            }
            stack.set(ModDataComponents.TEMPORAL_BLOCKPOS_LIST, null);
        }
        return InteractionResult.SUCCESS;
    }

    protected BlockPos getBlockLookedAt(Player player) {
        BlockHitResult traceResult = player.level().clip(new ClipContext(
                player.getEyePosition(1f),
                player.getEyePosition(1f).add(player.getViewVector(1f).scale(3f)),
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        return traceResult.getBlockPos();
    }

    protected boolean isNotSelecting(ItemStack stack) {
        return stack.get(ModDataComponents.TEMPORAL_DIRECTION) == null
                && stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS) == null
                && stack.get(ModDataComponents.IS_USED) == null;
    }

    protected boolean isSelecting(ItemStack stack) {
        return stack.get(ModDataComponents.TEMPORAL_DIRECTION) != null
                && stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS) != null
                && stack.get(ModDataComponents.IS_USED) != null;
    }

    protected boolean isValidToClearSelection(ItemStack stack, Player player) {
        return stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS) != null
                && player.isShiftKeyDown()
                && stack.is(ModTags.Items.C_TOOLS_HOLOGRAM_TOOL);
    }

    protected void selectFirst(ItemStack stack, Direction dir, BlockPos pos) {
        stack.set(ModDataComponents.TEMPORAL_DIRECTION, dir);
        stack.set(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS, pos);
        stack.set(ModDataComponents.IS_USED, 1);
    }

    protected void selectSecond(ItemStack stack) {
        stack.set(ModDataComponents.IS_USED, null);
    }
}
