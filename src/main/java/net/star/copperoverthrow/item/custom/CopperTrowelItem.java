package net.star.copperoverthrow.item.custom;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class CopperTrowelItem extends AbstractRepairableCopperItem {

    public CopperTrowelItem(Properties properties) {
        super(properties);
    }

    public static List<ItemStack> getHotbarBlockItems(Player player) {
        List<ItemStack> list = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (!stack.isEmpty() && stack.getItem() instanceof BlockItem) {
                list.add(stack);
            }
        }
        return list;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();

        if (!level.isClientSide) {
            if (player == null) {
                return InteractionResult.PASS;
            }

            List<ItemStack> validBlocks = getHotbarBlockItems(player);
            if (validBlocks.isEmpty()) {
                return InteractionResult.PASS;
            }
            ItemStack placableStack = validBlocks.get(level.random.nextInt(validBlocks.size()));
            BlockItem blockItem = (BlockItem) placableStack.getItem();

            BlockHitResult hitResult = new BlockHitResult(
                    context.getClickLocation(),
                    context.getClickedFace(),
                    context.getClickedPos(),
                    context.isInside()
            );

            BlockPlaceContext placeContext = new BlockPlaceContext(
                    level,
                    player,
                    context.getHand(),
                    placableStack,
                    hitResult
            );

            if (!placeContext.canPlace()) {
                return InteractionResult.FAIL;
            }
            InteractionResult result = blockItem.place(placeContext);

            level.playSound(null, context.getClickedPos(), SoundEvents.COPPER_HIT, SoundSource.PLAYERS);

            if (result.consumesAction()) {
                if (level instanceof ServerLevel serverLevel) {
                    EquipmentSlot slot = context.getHand() == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
                    context.getItemInHand().hurtAndBreak(1, player, (entity) -> {
                        entity.broadcastBreakEvent(slot);
                    });
                    return InteractionResult.SUCCESS;
                }
            } else {
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.press_shift.tooltip"));
            tooltipComponents.add(Component.empty());
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.when_used_on_block.tooltip"));
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.trowel_item.tooltip"));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.press_shift.tooltip"));
        }
        super.appendHoverText(stack, level, tooltipComponents, isAdvanced);
    }

}