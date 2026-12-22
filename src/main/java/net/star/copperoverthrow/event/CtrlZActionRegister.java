package net.star.copperoverthrow.event;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.star.copperoverthrow.CommonConfig;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.event.custom.HologramPlaceEvent;
import net.star.copperoverthrow.item.custom.curio.CtrlZItem;
import net.star.copperoverthrow.item.custom.hologram.CopperFillBucketItem;

import java.util.HashMap;
import java.util.Map;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID)
public class CtrlZActionRegister {
    @SubscribeEvent
    public static void onBlockBroken(BlockEvent.BreakEvent event){
        if (CommonConfig.CTRL_Z_SHOULD_CANCEL_BROKEN_BLOCKS.isFalse()) return;

        Player player = event.getPlayer();
        if (player.level().isClientSide() || !(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        Inventory inv = serverPlayer.getInventory();
        ItemStack foundStack = ItemStack.EMPTY;

        foundStack = CtrlZItem.getCtrlZ(inv);

        if (!foundStack.isEmpty()) {
            Map<BlockPos, BlockState> map = new HashMap<>();
            map.put(event.getPos(), event.getState());
           foundStack.set(ModComponent.BLOCKSTATE_MAP, map);
        }
    }
    @SubscribeEvent
    public static void onHologramPlaced(HologramPlaceEvent event){
        if (CommonConfig.CTRL_Z_SHOULD_CANCEL_PLACED_BLOCKS_BY_HOLOGRAM_TOOLS.isFalse()) return;
        Player player = event.getPlayer();
        if (player.level().isClientSide() || !(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        Inventory inv = serverPlayer.getInventory();
        ItemStack foundStack = ItemStack.EMPTY;

        foundStack = CtrlZItem.getCtrlZ(inv);

        if (!foundStack.isEmpty()) {
            Map<BlockPos, BlockState> blockMap = new HashMap<>();
            for (BlockPos blockPos : event.getPos()) {
                blockMap.put(blockPos, Blocks.AIR.defaultBlockState());
            }
            foundStack.set(ModComponent.BLOCKSTATE_MAP, blockMap);
        }
    }
    @SubscribeEvent
    public static void onBlockPlaced(BlockEvent.EntityPlaceEvent event) {
        if (CommonConfig.CTRL_Z_SHOULD_CANCEL_PLACED_BLOCKS.isFalse()) return;
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) {
            return;
        }

        if (serverPlayer.getMainHandItem().getItem() instanceof CopperFillBucketItem
                || serverPlayer.getOffhandItem().getItem() instanceof CopperFillBucketItem) {
            return;
        }

        if (event.getPlacedBlock().hasProperty(HologramBlock.PLACED_BY_RULER)
                && event.getPlacedBlock().getValue(HologramBlock.PLACED_BY_RULER)) {
            return;
        }

        ItemStack foundStack = CtrlZItem.getCtrlZ(serverPlayer.getInventory());
        if (!foundStack.isEmpty()) {
            Map<BlockPos, BlockState> map = new HashMap<>();
            map.put(event.getPos(), Blocks.AIR.defaultBlockState());
            foundStack.set(ModComponent.BLOCKSTATE_MAP, map);
        }
    }
}
