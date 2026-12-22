package net.star.copperoverthrow.item.custom.curio;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.star.copperoverthrow.CommonConfig;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.compat.CuriosCompat;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.item.ModItems;

import java.util.List;
import java.util.Map;

public class CtrlZItem extends Item {
    public CtrlZItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        if (!level.isClientSide) cancelAction(stack, level, player);
        return InteractionResultHolder.success(stack);
    }

    public static ItemStack getCtrlZ(Inventory inv) {
        if (CopperOverthrow.CURIOS_LOADED){
            return CuriosCompat.findFirstCurio(inv.player, ModItems.CTRL_Z_ARROW.get());
        }
        else {
            for (int i = 0; i < inv.getContainerSize(); i++) {
                ItemStack stack = inv.getItem(i);
                if (stack.is(ModItems.CTRL_Z_ARROW.get())) {
                    return stack;
                }
            }
        }
        return ItemStack.EMPTY;
    }

    public static boolean cancelAction(ItemStack stack, Level level, Player player) {
        // Only execute logic on the server
        if (level.isClientSide || !(level instanceof ServerLevel serverLevel)) {
            return false;
        }

        Map<BlockPos, BlockState> toCancel = stack.get(ModComponent.BLOCKSTATE_MAP);
        if (toCancel == null) return false;

        toCancel.forEach((pos, blockState) -> {
            //Cancel destroying a block
            if (!blockState.isAir()) {
                boolean placed = false;

                if (player.getAbilities().instabuild) {
                    level.setBlockAndUpdate(pos, blockState);
                    placed = true;
                } else {
                    Item requiredItem = blockState.getBlock().asItem();
                    Inventory inv = player.getInventory();
                    int slot = inv.findSlotMatchingItem(new ItemStack(requiredItem));

                    if (slot != -1) {
                        inv.removeItem(slot, 1);
                        level.setBlockAndUpdate(pos, blockState);
                        placed = true;
                    }
                }

                if (placed) {
                    spawnBlockParticles(serverLevel, pos, ParticleTypes.WAX_ON);
                }
            }
            //Cancel building a block
            else {
                BlockState currentState = level.getBlockState(pos);
                boolean placedByRuler = currentState.hasProperty(HologramBlock.PLACED_BY_RULER)
                        && currentState.getValue(HologramBlock.PLACED_BY_RULER);

                if (!placedByRuler) {
                    player.addItem(new ItemStack(currentState.getBlock().asItem()));
                }

                level.destroyBlock(pos, false);
                spawnBlockParticles(serverLevel, pos, ParticleTypes.WAX_OFF);
            }
        });

        playSound(level, player);
        stack.remove(ModComponent.BLOCKSTATE_MAP);
        return true;
    }

    private static void spawnBlockParticles(ServerLevel level, BlockPos pos, SimpleParticleType particle) {
        level.sendParticles(
                particle,
                pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                4,
                0.5, 0.5, 0.5,
                0.01
        );
    }

    public static void playSound(Level level, Player player){
        level.playSound(null, player.getOnPos().above(), SoundEvents.LAVA_POP, SoundSource.PLAYERS, 1f, 1);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (CommonConfig.CTRL_Z_SHOULD_CANCEL_PLACED_BLOCKS_BY_HOLOGRAM_TOOLS.isFalse()
                && CommonConfig.CTRL_Z_SHOULD_CANCEL_BROKEN_BLOCKS.isFalse()
                && CommonConfig.CTRL_Z_SHOULD_CANCEL_PLACED_BLOCKS.isFalse()) {
            tooltipComponents.add(Component.literal("Item is deactivated by the config").withColor(0xFF1111));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
