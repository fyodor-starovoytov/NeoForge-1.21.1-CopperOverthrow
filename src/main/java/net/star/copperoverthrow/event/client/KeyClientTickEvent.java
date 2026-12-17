package net.star.copperoverthrow.event.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.component.ModDataComponents;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.networking.packet.KeyData;
import net.star.copperoverthrow.util.ModKeymappings;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class KeyClientTickEvent {


    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event){
        while (ModKeymappings.PRESS_R.get().consumeClick()){
            Player player = Minecraft.getInstance().player;
            if (player == null) return;

            ItemStack stack = player.getMainHandItem();

            if (stack.is(ModItems.COPPER_COPY_HAND) && stack.get(ModDataComponents.IS_USED) != null){
                PacketDistributor.sendToServer(new KeyData(1));
            }
        }
    }
}
