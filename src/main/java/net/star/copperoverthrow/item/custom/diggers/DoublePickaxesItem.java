package net.star.copperoverthrow.item.custom.diggers;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.item.ModItems;

public class DoublePickaxesItem extends DiggerItem {

    public DoublePickaxesItem(Tier tier, Properties properties) {
        super(tier, BlockTags.MINEABLE_WITH_PICKAXE, properties);
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        int miningScore = stack.getOrDefault(ModComponent.LEVEL, 1);

        if (stack.get(ModComponent.IS_USED) != null && miningScore > 1 && stack.isCorrectToolForDrops(state)) {
            return super.getDestroySpeed(stack, state) * miningScore;
        }
        return super.getDestroySpeed(stack, state) / 2;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (level.isClientSide || !(entity instanceof Player player)) {
            return;
        }

        if (!isSelected){
            stack.set(ModComponent.LEVEL, 1);
        }

        ItemStack mainHandStack = player.getMainHandItem();
        ItemStack offhandStack = player.getOffhandItem();
        boolean isHeldInMainHand = isSelected && mainHandStack == stack;

        if (!isHeldInMainHand) {
            if (stack.has(ModComponent.IS_USED.get())) {
                stack.remove(ModComponent.IS_USED.get());
            }
            return;
        }

        if (!stack.has(ModComponent.IS_USED.get()) && offhandStack.is(ModItems.COPPER_DOUBLE_PICKAXES_LEFT.get())) {
            stack.set(ModComponent.IS_USED.get(), 1);
        }

        if (offhandStack.isEmpty()) {
            player.setItemInHand(InteractionHand.OFF_HAND, new ItemStack(ModItems.COPPER_DOUBLE_PICKAXES_LEFT.get()));
        }
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miningEntity) {
        int miningScore = Mth.clamp(stack.getOrDefault(ModComponent.LEVEL, 1), 0, 50);
        Block targetBlock = stack.getOrDefault(ModComponent.TARGET_BLOCK, Blocks.AIR);
        Block brokenBlock = state.getBlock();

        if (miningScore <= 1 && !targetBlock.equals(brokenBlock)){
            stack.set(ModComponent.TARGET_BLOCK, brokenBlock);
            stack.set(ModComponent.LEVEL, 1);
        }
        else if (targetBlock.equals(brokenBlock)){
            miningScore++;
            stack.set(ModComponent.LEVEL, miningScore);
        }
        else {
            miningScore -= 2;
            stack.set(ModComponent.LEVEL, miningScore);
        }

        return super.mineBlock(stack, level, state, pos, miningEntity);
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return false;
    }
}