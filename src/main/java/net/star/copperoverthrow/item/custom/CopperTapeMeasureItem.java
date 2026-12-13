package net.star.copperoverthrow.item.custom;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec2;
import net.star.copperoverthrow.ServerConfig;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.component.ModDataComponents;
import net.star.copperoverthrow.item.ModItems;

import java.util.ArrayList;
import java.util.List;

public class CopperTapeMeasureItem extends AbstractHologramBuilderTool {
    private final Block hologramBlock;

    public CopperTapeMeasureItem(Properties properties, HologramBlock block) {
        super(properties);
        this.hologramBlock = block;
    }
    public static List<BlockPos> getFlatCircleBlocks(BlockPos initial, BlockPos secondary, Direction.Axis axis) {
        List<BlockPos> circleBlocks = new ArrayList<>();

        int u1 = axis == Direction.Axis.X ? initial.getY() : initial.getX();
        int v1 = axis == Direction.Axis.Z ? initial.getY() : initial.getZ();

        int u2 = axis == Direction.Axis.X ? secondary.getY() : secondary.getX();
        int v2 = axis == Direction.Axis.Z ? secondary.getY() : secondary.getZ();

        double dist = Math.hypot(u2 - u1, v2 - v1);
        int r = Math.min((int) Math.round(dist), ServerConfig.MEASURE_MAX_DISTANCE.get());

        double minSq = Math.pow(r - 0.5, 2);
        double maxSq = Math.pow(r + 0.5, 2);

        for (int du = -r; du <= r; du++) {
            for (int dv = -r; dv <= r; dv++) {
                int distanceSq = (du * du) + (dv * dv);

                if (distanceSq >= minSq && distanceSq <= maxSq) {
                    BlockPos pos = switch (axis) {
                        case X -> new BlockPos(initial.getX(), u1 + du, v1 + dv);
                        case Y -> new BlockPos(u1 + du, initial.getY(), v1 + dv);
                        case Z -> new BlockPos(u1 + du, v1 + dv, initial.getZ());
                    };
                    circleBlocks.add(pos);
                }
            }
        }

        return circleBlocks;
    }

    //TODO: Add here the coordination saving and air click too instead on blcok for confirming pos. Also translucent client render
    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Direction dir = context.getClickedFace();
        BlockPos pos = context.getClickedPos().relative(dir);
        ItemStack stack = context.getItemInHand();

        Player player = context.getPlayer();

        if (player != null) return InteractionResult.PASS;

        if (!level.isClientSide) {
            if (    stack.get(ModDataComponents.TEMPORAL_DIRECTION) == null
                    && stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS) == null
                    && stack.get(ModDataComponents.IS_USED) == null) {

                stack.set(ModDataComponents.TEMPORAL_DIRECTION, dir);
                stack.set(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS, pos);
                stack.set(ModDataComponents.TEMPORAL_SECONDARY_BLOCKPOS, null);
                stack.set(ModDataComponents.IS_USED, 1);

                return InteractionResult.SUCCESS;

            } else if (
                    stack.get(ModDataComponents.TEMPORAL_DIRECTION) != null
                    && stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS) != null
                    && stack.get(ModDataComponents.TEMPORAL_SECONDARY_BLOCKPOS) == null
                    && stack.get(ModDataComponents.IS_USED) != null) {

                List<BlockPos> posList = stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST);

                if (posList == null)  return InteractionResult.PASS;

                for (BlockPos blockPos : posList){

                }

                stack.set(ModDataComponents.IS_USED, null);
                stack.set(ModDataComponents.TEMPORAL_SECONDARY_BLOCKPOS, pos);


                EquipmentSlot equipmentslot = stack.equals(player.getItemBySlot(EquipmentSlot.OFFHAND))
                        ? EquipmentSlot.OFFHAND
                        : EquipmentSlot.MAINHAND;
                stack.hurtAndBreak(1, player, equipmentslot);

                return InteractionResult.SUCCESS;

            } else if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown() && stack.is(ModItems.COPPER_SEXTANT)) {
                stack.set(ModDataComponents.IS_USED, null);
                stack.set(ModDataComponents.TEMPORAL_DIRECTION, null);
                stack.set(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS, null);
                stack.set(ModDataComponents.TEMPORAL_SECONDARY_BLOCKPOS, null);

                if (stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST) != null) {
                    List<BlockPos> toDelete = new ArrayList<>(stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST));

                    for (var position : toDelete) {
                        if (level.getBlockState(position).is(hologramBlock)) {
                            level.destroyBlock(position, false);
                        }
                    }
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.FAIL;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        if (player.isShiftKeyDown()) {
            if (!level.isClientSide && stack.is(ModItems.COPPER_SEXTANT)) {
                stack.set(ModDataComponents.IS_USED, null);
                stack.set(ModDataComponents.TEMPORAL_DIRECTION, null);
                stack.set(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS, null);
                stack.set(ModDataComponents.TEMPORAL_SECONDARY_BLOCKPOS, null);

                if (stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST) != null) {
                    List<BlockPos> toDelete = new ArrayList<>(stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST));

                    for (var position : toDelete) {
                        if (level.getBlockState(position).is(hologramBlock)) {
                            level.destroyBlock(position, false);
                        }
                    }

                    stack.set(ModDataComponents.TEMPORAL_BLOCKPOS_LIST, null);
                }
                return InteractionResultHolder.success(stack);
            }
        }
        return InteractionResultHolder.pass(stack);
    }
    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (!(entity instanceof Player player) || level.isClientSide) return;
        if (stack.get(ModDataComponents.IS_USED) == null || !isSelected) return;

        BlockPos initialPos = stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS);
        Direction direction = stack.get(ModDataComponents.TEMPORAL_DIRECTION);
        BlockPos secondaryPos = getBlockLookedAt(player);

        if (initialPos == null || direction == null || secondaryPos == null) return;

        BlockPos lastLookedAtPos = stack.get(ModDataComponents.TEMPORARY_LAST_REGISTERED_BLOCK);

        if (!secondaryPos.equals(lastLookedAtPos)) {
            List<BlockPos> previewPositions = getFlatCircleBlocks(initialPos, secondaryPos, direction.getAxis());

            stack.set(ModDataComponents.TEMPORAL_BLOCKPOS_LIST, previewPositions);
            stack.set(ModDataComponents.TEMPORARY_LAST_REGISTERED_BLOCK, secondaryPos);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.press_shift.tooltip"));
            tooltipComponents.add(Component.empty());
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.when_used_on_block.tooltip"));
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.copper_sextant.tooltip"));
        } else {
            if (stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS) != null) {
                tooltipComponents.add(Component.literal("§7" + (stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS).toShortString())));
            }

            if (stack.get(ModDataComponents.TEMPORAL_SECONDARY_BLOCKPOS) != null) {
                tooltipComponents.add(Component.literal("§7" + (stack.get(ModDataComponents.TEMPORAL_SECONDARY_BLOCKPOS).toShortString())));
            }

            if (stack.get(ModDataComponents.TEMPORAL_SECONDARY_BLOCKPOS) != null || stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS) != null) {
                tooltipComponents.add(Component.empty());
            }

            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.press_shift.tooltip"));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
