package net.star.copperoverthrow.networking;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.star.copperoverthrow.component.ModDataComponents;
import net.star.copperoverthrow.networking.packet.KeyData;

import java.util.ArrayList;
import java.util.List;

//FROM client TO server
public class ClientPayloadHandler {
    public static void rotateSelection(KeyData keyData, IPayloadContext context) {
        Player player = context.player();
        if (player == null) return;

        ItemStack stack = player.getMainHandItem();
        if (stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_OFFSET_LIST) == null) return;

        List<BlockPos> oldOffsets = new ArrayList<>(stack.get(ModDataComponents.TEMPORAL_BLOCKPOS_OFFSET_LIST));
        oldOffsets.forEach((pos -> player.sendSystemMessage(Component.literal(pos.getX() + " / " + pos.getZ()))));
        List<BlockPos> newOffsets = new ArrayList<>(oldOffsets.size());

        for (BlockPos pos : oldOffsets) {
            int oldX = pos.getX();
            int oldZ = pos.getZ();

            if (oldX + oldZ == 0) {
                newOffsets.add(pos);
                continue;
            }

            int[] rotationValue = rotateClockWise(oldX, oldZ);
            newOffsets.add(new BlockPos(rotationValue[0], pos.getY(), rotationValue[1]));
        }

        player.sendSystemMessage(Component.literal("NEW OFFSETS"));
        newOffsets.forEach((pos -> player.sendSystemMessage(Component.literal("NEW: " + pos.getX() + " - " + pos.getZ()))));
        stack.set(ModDataComponents.TEMPORAL_BLOCKPOS_OFFSET_LIST, newOffsets);
    }

    private static int[] rotateClockWise(int x, int y){
        if (x != 0 && y == 0){
            return new int[]{0, -x};
        }
        if (x == 0 && y != 0){
            return new int[]{-y, 0};
        }
        if (x > 0 && y > 0){
            return new int[]{x, -y};
        }
        if (x > 0 && y < 0){
            return new int[]{-x, y};
        }
        if (x < 0 && y < 0){
            return new int[]{x, -y};
        }
        return new int[]{-x, y};

    }
}
