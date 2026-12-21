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
import net.neoforged.neoforge.common.NeoForge;
import net.star.copperoverthrow.block.ModBlocks;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.event.custom.HologramPlaceEvent;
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
        stack.set(ModComponent.TARGET_BLOCK, ModBlocks.HOLOGRAM_BLOCK.get());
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
        List<BlockPos> posList = stack.get(ModComponent.TEMPORAL_BLOCKPOS_LIST);
        if (posList == null) {
            selectSecond(stack);
            return false;
        }

        EquipmentSlot equipmentSlot = hand == InteractionHand.OFF_HAND
                ? EquipmentSlot.OFFHAND
                : EquipmentSlot.MAINHAND;

        Block targetBlock = stack.getOrDefault(ModComponent.TARGET_BLOCK, ModBlocks.HOLOGRAM_BLOCK.get());
        List<BlockPos> actuallyPlaced = new ArrayList<>();

        for (BlockPos blockPos : posList) {
            if (hologramPlaceCondition(level, blockPos)) {
                level.setBlockAndUpdate(blockPos, targetBlock.defaultBlockState().setValue(HologramBlock.PLACED_BY_RULER, true));
                stack.hurtAndBreak(1, player, equipmentSlot);
                actuallyPlaced.add(blockPos);
            }
        }

        HologramPlaceEvent event = new HologramPlaceEvent(player, actuallyPlaced);
        NeoForge.EVENT_BUS.post(event);

        if (event.isCanceled()) {
            return false;
        }

        selectSecond(stack, actuallyPlaced);
        return true;
    }

    protected InteractionResult cancelSelection(ItemStack stack, Level level) {
        Block targetBlock = stack.getOrDefault(ModComponent.TARGET_BLOCK, ModBlocks.HOLOGRAM_BLOCK.get());

        List<BlockPos> currentList = stack.get(ModComponent.BLOCKPOS_LIST_TO_CANCEL);
        if (currentList != null) {
            if (canDestroyHologramsOnClear()) {
                List<BlockPos> toDelete = new ArrayList<>(currentList);
                for (BlockPos position : toDelete) {
                    if (level.getBlockState(position).is(targetBlock)) {
                        level.destroyBlock(position, false);
                    }
                }
            }
            stack.remove(ModComponent.BLOCKPOS_LIST_TO_CANCEL);
        }

        stack.remove(ModComponent.TEMPORAL_BLOCKPOS_LIST);
        stack.remove(ModComponent.IS_USED);
        stack.remove(ModComponent.TEMPORAL_DIRECTION);
        stack.remove(ModComponent.TEMPORAL_INITIAL_BLOCKPOS);
        stack.remove(ModComponent.TEMPORARY_LAST_REGISTERED_BLOCK);
        stack.remove(ModComponent.TEMPORAL_BLOCKPOS_OFFSET_LIST);
        stack.remove(ModComponent.TARGET_BLOCK);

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
        return stack.get(ModComponent.IS_USED) == null;
    }

    protected boolean isSelecting(ItemStack stack) {
        return stack.get(ModComponent.TEMPORAL_DIRECTION) != null
                && stack.get(ModComponent.TEMPORAL_INITIAL_BLOCKPOS) != null
                && stack.get(ModComponent.IS_USED) != null;
    }

    protected boolean isValidToClearSelection(ItemStack stack, Player player) {
        return stack.get(ModComponent.TEMPORAL_INITIAL_BLOCKPOS) != null
                && player.isShiftKeyDown()
                && stack.is(ModTags.Items.C_TOOLS_HOLOGRAM_TOOL);
    }

    protected void selectFirst(ItemStack stack, Direction dir, BlockPos pos) {
        stack.set(ModComponent.TEMPORAL_DIRECTION, dir);
        stack.set(ModComponent.TEMPORAL_INITIAL_BLOCKPOS, pos);
        stack.set(ModComponent.IS_USED, 1);
    }

    protected void selectSecond(ItemStack stack) {
        selectSecond(stack, stack.get(ModComponent.TEMPORAL_BLOCKPOS_LIST));
    }

    protected void selectSecond(ItemStack stack, List<BlockPos> newlyPlaced) {
        stack.remove(ModComponent.IS_USED);
        stack.remove(ModComponent.TEMPORAL_BLOCKPOS_LIST);

        if (newlyPlaced == null || newlyPlaced.isEmpty()) return;

        List<BlockPos> pOld = stack.get(ModComponent.BLOCKPOS_LIST_TO_CANCEL);
        List<BlockPos> merged = pOld != null ? new ArrayList<>(pOld) : new ArrayList<>();
        merged.addAll(newlyPlaced);

        stack.set(ModComponent.BLOCKPOS_LIST_TO_CANCEL, merged);
    }

    protected boolean hologramPlaceCondition(Level level, BlockPos pos){
        return level.getBlockState(pos).isAir();
    }
}
