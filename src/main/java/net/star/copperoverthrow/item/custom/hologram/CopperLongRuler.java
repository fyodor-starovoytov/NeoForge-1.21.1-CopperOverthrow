package net.star.copperoverthrow.item.custom.hologram;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.star.copperoverthrow.CommonConfig;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.component.ModDataComponents;

import java.util.ArrayList;
import java.util.List;

public class CopperLongRuler extends AbstractHologramBuilderTool {

    public CopperLongRuler(Properties properties, HologramBlock block) {
        super(properties, block);
    }

    public static List<BlockPos> getVector(BlockPos initial, BlockPos secondary) {
        List<BlockPos> vectorBlocks = new ArrayList<>();

        if (initial.distSqr(secondary) > CommonConfig.MEASURE_MAX_DISTANCE.get() * CommonConfig.MEASURE_MAX_DISTANCE.get()) {
            return vectorBlocks;
        }

        int x1 = initial.getX();
        int y1 = initial.getY();
        int z1 = initial.getZ();

        int x2 = secondary.getX();
        int y2 = secondary.getY();
        int z2 = secondary.getZ();

        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);
        int dz = Math.abs(z2 - z1);

        int xs = (x2 > x1) ? 1 : -1;
        int ys = (y2 > y1) ? 1 : -1;
        int zs = (z2 > z1) ? 1 : -1;

        if (dx >= dy && dx >= dz) {
            int p1 = 2 * dy - dx;
            int p2 = 2 * dz - dx;
            while (x1 != x2) {
                vectorBlocks.add(new BlockPos(x1, y1, z1));
                if (p1 >= 0) {
                    y1 += ys;
                    p1 -= 2 * dx;
                }
                if (p2 >= 0) {
                    z1 += zs;
                    p2 -= 2 * dx;
                }
                p1 += 2 * dy;
                p2 += 2 * dz;
                x1 += xs;
            }
        } else if (dy >= dx && dy >= dz) {
            int p1 = 2 * dx - dy;
            int p2 = 2 * dz - dy;
            while (y1 != y2) {
                vectorBlocks.add(new BlockPos(x1, y1, z1));
                if (p1 >= 0) {
                    x1 += xs;
                    p1 -= 2 * dy;
                }
                if (p2 >= 0) {
                    z1 += zs;
                    p2 -= 2 * dy;
                }
                p1 += 2 * dx;
                p2 += 2 * dz;
                y1 += ys;
            }
        } else {
            int p1 = 2 * dy - dz;
            int p2 = 2 * dx - dz;
            while (z1 != z2) {
                vectorBlocks.add(new BlockPos(x1, y1, z1));
                if (p1 >= 0) {
                    y1 += ys;
                    p1 -= 2 * dz;
                }
                if (p2 >= 0) {
                    x1 += xs;
                    p2 -= 2 * dz;
                }
                p1 += 2 * dy;
                p2 += 2 * dx;
                z1 += zs;
            }
        }
        vectorBlocks.add(new BlockPos(x2, y2, z2));

        return vectorBlocks;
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
            List<BlockPos> previewPositions = getVector(initialPos, secondaryPos);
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
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.copper_long_ruler.tooltip"));
        } else {
            BlockPos initialPos = stack.get(ModDataComponents.TEMPORAL_INITIAL_BLOCKPOS);
            if (initialPos != null) {
                tooltipComponents.add(Component.literal("§7" + initialPos.toShortString()));
                tooltipComponents.add(Component.empty());
            }
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.press_shift.tooltip"));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
