package net.star.copperoverthrow.item.custom.curio;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.item.ModItems;

import java.util.List;
import java.util.Map;

//TODO Copper arrow instead of literel CTRZ texture, fix bug with holograms not fully deleting and add compatability for fill brush AND MOST IMPORTANTLY MAKE IT MUST TO HAVE A BLOCK TO CANCEL THE BREAKING EVENT OR ONE IN ITEM NEARBY
public class CtrlZItem extends Item {
    public CtrlZItem(Properties properties) {
        super(properties);
    }
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        Map<BlockPos, BlockState> toCancel = stack.get(ModComponent.BLOCKSTATE_MAP);

        if (toCancel == null) return InteractionResultHolder.pass(stack);

        toCancel.forEach((pos, blockState) -> {
            if (!blockState.isAir()) {
                level.setBlockAndUpdate(pos, blockState);
            } else {
                BlockState currentState = level.getBlockState(pos);
                boolean placedByRuler = currentState.hasProperty(HologramBlock.PLACED_BY_RULER)
                        && currentState.getValue(HologramBlock.PLACED_BY_RULER);

                if (!placedByRuler) {
                    player.addItem(new ItemStack(currentState.getBlock().asItem()));
                }

                level.destroyBlock(pos, false);
            }
        });
        stack.remove(ModComponent.BLOCKSTATE_MAP);

        return InteractionResultHolder.success(stack);
    }

    public static ItemStack getCtrlZ(Inventory inv) {
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (stack.is(ModItems.CTRL_Z.get())) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }
}
