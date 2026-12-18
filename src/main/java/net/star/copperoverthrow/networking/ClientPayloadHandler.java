package net.star.copperoverthrow.networking;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.networking.packet.KeyData;

import java.util.ArrayList;
import java.util.List;

//FROM client TO server
public class ClientPayloadHandler {
    public static void rotateSelection(KeyData keyData, IPayloadContext context) {
        Player player = context.player();
        if (player == null) return;

        ItemStack stack = player.getMainHandItem();
        if (stack.get(ModComponent.TEMPORAL_BLOCKPOS_OFFSET_LIST) == null) return;

        List<BlockPos> oldOffsets = new ArrayList<>(stack.get(ModComponent.TEMPORAL_BLOCKPOS_OFFSET_LIST));
        List<BlockPos> newOffsets = new ArrayList<>(oldOffsets.size());

        for (BlockPos pos : oldOffsets) {
            int oldX = pos.getX();
            int oldZ = pos.getZ();

            if (oldX == 0 && oldZ == 0) {
                newOffsets.add(pos);
                continue;
            }

            int[] rotationValue = rotateClockWise(oldX, oldZ);
            newOffsets.add(new BlockPos(rotationValue[0], pos.getY(), rotationValue[1]));
        }

        stack.set(ModComponent.TEMPORAL_BLOCKPOS_OFFSET_LIST, newOffsets);
        List<BlockPos> newPreviewPositions = new ArrayList<>(newOffsets.size());
        for (BlockPos offset : newOffsets) {
            newPreviewPositions.add(stack.get(ModComponent.TEMPORARY_LAST_REGISTERED_BLOCK).offset(offset));
        }

        stack.set(ModComponent.TEMPORAL_BLOCKPOS_LIST, newPreviewPositions);
    }

    private static int[] rotateClockWise(int x, int y){
        return new int[]{-y, x};
    }
}
