package net.star.copperoverthrow.event.client.hologram;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EquipmentSlot;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.item.ModItems;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class InitializeHologramMimic {
    private static boolean showAltTexture = false;

    public static boolean shouldShowAlt() {
        return showAltTexture;
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        boolean hasMonocle = mc.player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.HOLOGRAM_MONOCLE.get());

        if (hasMonocle != showAltTexture) {
            showAltTexture = hasMonocle;
            mc.levelRenderer.allChanged();
        }
    }
}
