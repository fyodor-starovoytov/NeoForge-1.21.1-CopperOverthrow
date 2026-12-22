package net.star.copperoverthrow.event.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.item.custom.curio.CtrlZItem;
import net.star.copperoverthrow.networking.packet.KeyData;
import net.star.copperoverthrow.util.ModKeymappings;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class KeyClientTickEvent {


    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event){
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        while (ModKeymappings.PRESS_R.get().consumeClick()){
            ItemStack stack = player.getMainHandItem();

            if (stack.is(ModItems.COPPER_COPY_HAND) && stack.get(ModComponent.IS_USED) != null){
                PacketDistributor.sendToServer(new KeyData(1, false));
            }
        }
        while (ModKeymappings.PRESS_SHIFT_R.get().consumeClick()){
            ItemStack stack = player.getMainHandItem();

            if (stack.is(ModItems.COPPER_COPY_HAND) && stack.get(ModComponent.IS_USED) != null){
                PacketDistributor.sendToServer(new KeyData(1, true));
            }
        }

        while (ModKeymappings.PRESS_CTRL_Z.get().consumeClick()){
            ItemStack stack = CtrlZItem.getCtrlZ(player.getInventory());

            if (stack.is(ModItems.CTRL_Z_ARROW)){
                ClientLevel level = Minecraft.getInstance().level;
                PacketDistributor.sendToServer(new KeyData(2, false));
            }
        }
    }
}
