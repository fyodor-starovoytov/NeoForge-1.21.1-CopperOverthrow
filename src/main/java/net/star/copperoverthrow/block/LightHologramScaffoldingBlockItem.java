package net.star.copperoverthrow.block;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class LightHologramScaffoldingBlockItem extends HologramScaffoldingBlockItem {
    public LightHologramScaffoldingBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        BlockHitResult blockHitResult = getPosLookedAt(level, player);

        if (blockHitResult.getType() == HitResult.Type.BLOCK && level.getFluidState(blockHitResult.getBlockPos()).isEmpty()) {
            return InteractionResultHolder.pass(stack);
        }

        BlockPlaceContext placeContext = new BlockPlaceContext(
                level,
                player,
                usedHand,
                stack,
                blockHitResult
        );

        InteractionResult result = this.place(placeContext);
        return new InteractionResultHolder<>(result, stack);
    }

    protected BlockHitResult getPosLookedAt(Level level, Player player) {
        return level.clip(new ClipContext(
                player.getEyePosition(1f),
                player.getEyePosition(1f).add(player.getViewVector(1f).scale(player.blockInteractionRange())),
                ClipContext.Block.OUTLINE,
                ClipContext.Fluid.ANY,
                player
        ));
    }
}