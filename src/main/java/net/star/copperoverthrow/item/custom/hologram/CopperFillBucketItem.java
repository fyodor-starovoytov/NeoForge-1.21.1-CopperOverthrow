package net.star.copperoverthrow.item.custom.hologram;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.NeoForge;
import net.star.copperoverthrow.CommonConfig;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.event.custom.HologramPlaceEvent;
import net.star.copperoverthrow.item.custom.AbstractRepairableCopperItem;
import net.star.copperoverthrow.item.custom.CopperTrowelItem;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CopperFillBucketItem extends AbstractRepairableCopperItem {
    public CopperFillBucketItem(Properties properties) {
        super(properties);
    }

    public static List<BlockPos> getBlocksToBeFilled(BlockPos initialBlockPos, Level level, boolean isHologramBlock) {
        List<BlockPos> toBeChecked = new ArrayList<>();
        List<BlockPos> toBeDestroyed = new ArrayList<>();
        Set<BlockPos> visited = new HashSet<>();
        Block targetBlock = level.getBlockState(initialBlockPos).getBlock();

        int maxDistance = CommonConfig.MEASURE_MAX_DISTANCE.get();
        int radius = 1;

        BlockPos initialImmutable = initialBlockPos.immutable();
        toBeChecked.addFirst(initialImmutable);
        toBeDestroyed.addFirst(initialImmutable);
        visited.add(initialImmutable);

        if (isHologramBlock) {
            while (!toBeChecked.isEmpty() && toBeDestroyed.size() < maxDistance) {
                BlockPos current = toBeChecked.removeLast();
                for (BlockPos pos : BlockPos.betweenClosed(current.offset(-radius, -radius, -radius), current.offset(radius, radius, radius))) {
                    BlockPos immutablePos = pos.immutable();
                    if (level.getBlockState(pos).is(targetBlock) && visited.add(immutablePos)) {
                        toBeChecked.add(immutablePos);
                        toBeDestroyed.add(immutablePos);
                    }
                }
            }
            return toBeDestroyed;
        }

        while (!toBeChecked.isEmpty() && toBeDestroyed.size() < maxDistance) {
            BlockPos current = toBeChecked.removeFirst();
            BlockPos below = current.below();

            if (level.getBlockState(below).canBeReplaced() && visited.add(below)) {
                toBeChecked.addFirst(below);
                toBeDestroyed.add(below);
                continue;
            }

            BlockPos[] horizontalNeighbors = {
                    current.north(),
                    current.south(),
                    current.east(),
                    current.west()
            };

            for (BlockPos neighbor : horizontalNeighbors) {
                if (toBeDestroyed.size() >= maxDistance) {
                    break;
                }

                if (level.getBlockState(neighbor).canBeReplaced() && visited.add(neighbor)) {
                    toBeChecked.add(neighbor);
                    toBeDestroyed.add(neighbor);
                }
            }
        }

        return toBeDestroyed;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        if (player == null) {
            return InteractionResult.FAIL;
        }

        InteractionHand bucketHand = context.getHand();
        InteractionHand offhand = bucketHand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        ItemStack bucketStack = context.getItemInHand();
        ItemStack offhandStack = player.getItemInHand(offhand);

        boolean isTrowel = offhandStack.getItem() instanceof CopperTrowelItem;
        if (!isTrowel && !(offhandStack.getItem() instanceof BlockItem)) {
            return InteractionResult.FAIL;
        }

        List<ItemStack> hotbarBlocks = isTrowel ? CopperTrowelItem.getHotbarBlockItems(player) : List.of();
        if (isTrowel && hotbarBlocks.isEmpty()) {
            return InteractionResult.PASS;
        }

        BlockPos clickedPos = context.getClickedPos();
        boolean isHologram = level.getBlockState(clickedPos).getBlock() instanceof HologramBlock;
        BlockPos startPos = isHologram ? clickedPos : clickedPos.relative(context.getClickedFace());
        List<BlockPos> blocksToFill = getBlocksToBeFilled(startPos, level, isHologram);

        if (blocksToFill.isEmpty()) {
            return InteractionResult.PASS;
        }

        EquipmentSlot bucketSlot = bucketHand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
        EquipmentSlot offhandSlot = offhand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
        boolean placedAny = false;

        List<BlockPos> actuallyPlaced = new ArrayList<>();

        for (BlockPos fillPos : blocksToFill) {
            if (bucketStack.isEmpty() || offhandStack.isEmpty()) {
                break;
            }

            ItemStack stackToPlace = resolveStackToPlace(offhandStack, hotbarBlocks, fillPos);
            if (!(stackToPlace.getItem() instanceof BlockItem blockItem)) {
                break;
            }

            BlockHitResult hitResult = new BlockHitResult(
                    context.getClickLocation(),
                    context.getClickedFace(),
                    fillPos,
                    context.isInside()
            );

            BlockPlaceContext placeContext = new BlockPlaceContext(
                    level,
                    player,
                    offhand,
                    stackToPlace,
                    hitResult
            );

            if (!placeContext.canPlace()) {
                continue;
            }

            BlockState stateToPlace = blockItem.getBlock().getStateForPlacement(placeContext);
            if (stateToPlace == null || !stateToPlace.canSurvive(level, fillPos)) {
                continue;
            }

            if (level.setBlock(fillPos, stateToPlace, Block.UPDATE_ALL)) {
                placedAny = true;

                stateToPlace.getBlock().setPlacedBy(level, fillPos, stateToPlace, player, stackToPlace);
                level.gameEvent(GameEvent.BLOCK_PLACE, fillPos, GameEvent.Context.of(player, stateToPlace));
                actuallyPlaced.add(fillPos);

                if (!player.getAbilities().instabuild) {
                    stackToPlace.shrink(1);
                }

                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(
                            new BlockParticleOption(ParticleTypes.BLOCK, stateToPlace),
                            fillPos.getX() + 0.5, fillPos.getY() + 0.5, fillPos.getZ() + 0.5,
                            4, 0.2, 0.2, 0.2, 0.05
                    );
                    bucketStack.hurtAndBreak(1, serverLevel, player, tool -> player.onEquippedItemBroken(tool, bucketSlot));
                    if (isTrowel) {
                        offhandStack.hurtAndBreak(1, serverLevel, player, tool -> player.onEquippedItemBroken(tool, offhandSlot));
                    }
                }
            }
        }

        if (!placedAny) {
            return InteractionResult.PASS;
        }

        HologramPlaceEvent event = new HologramPlaceEvent(player, actuallyPlaced);
        NeoForge.EVENT_BUS.post(event);

        if (level.isClientSide) {
            level.playLocalSound(clickedPos, SoundEvents.BRUSH_GENERIC, SoundSource.PLAYERS, 1, 1, false);
            level.playLocalSound(clickedPos, SoundEvents.WOOL_PLACE, SoundSource.PLAYERS, 1, 1, false);
        } else {
            player.inventoryMenu.broadcastChanges();
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private static ItemStack resolveStackToPlace(ItemStack offhandStack, List<ItemStack> hotbarBlocks, BlockPos pos) {
        if (!(offhandStack.getItem() instanceof CopperTrowelItem)) {
            return offhandStack;
        }

        hotbarBlocks.removeIf(ItemStack::isEmpty);
        if (hotbarBlocks.isEmpty()) {
            return ItemStack.EMPTY;
        }

        RandomSource posRandom = RandomSource.create(pos.asLong());
        return hotbarBlocks.get(posRandom.nextInt(hotbarBlocks.size()));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.press_shift.tooltip"));
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.empty());
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.when_used_on_block.tooltip"));
            tooltipComponents.add(Component.translatable("tooltip.copperoverthrow.copper_fill_bucket.tooltip"));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}