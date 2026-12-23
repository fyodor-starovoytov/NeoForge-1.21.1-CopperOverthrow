package net.star.copperoverthrow.item.custom.curio;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.ModBlocks;
import net.star.copperoverthrow.component.ModComponent;

import java.util.ArrayList;
import java.util.List;

public class StepLadderItem extends Item {
    private static Block targetBlock = ModBlocks.STEP_LADDER_BLOCK.get();

    public StepLadderItem(Properties properties) {
        super(properties);
    }
    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (level.isClientSide || !(entity instanceof Player player)) return;
        if (CopperOverthrow.CURIOS_LOADED) return;
        buildBlocks(player, stack, level);
    }

    public static void buildBlocks(Player player, ItemStack stack, Level level){

        if (player.onGround()) {
            List<BlockPos> existing = stack.get(ModComponent.TEMPORAL_BLOCKPOS_LIST);
            if (existing == null || existing.isEmpty()) return;

            if (!level.getBlockState(player.getOnPos()).is(ModBlocks.STEP_LADDER_BLOCK.get())) {
                for (BlockPos blockPos : existing) {
                    level.destroyBlock(blockPos, false);
                }
                stack.remove(ModComponent.TEMPORAL_BLOCKPOS_LIST);
            }
            return;
        }

        Vec3 motion = player.getDeltaMovement();
        if (motion.y < 0 || motion.x != 0 || motion.z != 0) return;

        BlockPos targetPos = player.getOnPos().below();
        if (!level.getBlockState(targetPos).isAir()) return;
        if (level.getBlockState(targetPos.below()).isAir()) return;

        List<BlockPos> existing = stack.get(ModComponent.TEMPORAL_BLOCKPOS_LIST);
        if ((existing != null && existing.contains(targetPos)) || (!level.getBlockState(targetPos.below()).is(ModBlocks.STEP_LADDER_BLOCK) && existing != null && !existing.isEmpty())) return;

        List<BlockPos> updatedList = existing != null ? new ArrayList<>(existing) : new ArrayList<>();
        level.setBlockAndUpdate(targetPos, ModBlocks.STEP_LADDER_BLOCK.get().defaultBlockState());
        updatedList.add(targetPos);

        stack.set(ModComponent.TEMPORAL_BLOCKPOS_LIST, updatedList);
    }
}
