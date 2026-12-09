package net.star.copperoverthrow.event;

import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.item.ModItems;

@Mod.EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class ModClientEvents {

    private static boolean swingOffhandNext = false;

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Player player = event.player;
        if (!player.level().isClientSide() || player != Minecraft.getInstance().player) return;

        if (!player.getMainHandItem().is(ModItems.COPPER_DOUBLE_PICKAXES.get()) || !player.getOffhandItem().is(ModItems.COPPER_DOUBLE_PICKAXES_LEFT.get())) {
            swingOffhandNext = false;
            return;
        }

        if (player.swinging && player.swingTime == 0 && player.swingingArm == InteractionHand.MAIN_HAND) {
            if (swingOffhandNext) {
                swingOffhandNext = false;
                player.swingingArm = InteractionHand.OFF_HAND;
            } else {
                swingOffhandNext = true;
            }
        }
    }
}
