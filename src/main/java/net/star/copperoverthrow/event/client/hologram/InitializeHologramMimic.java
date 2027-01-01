package net.star.copperoverthrow.event.client.hologram;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.compat.CuriosCompat;
import net.star.copperoverthrow.item.ModItems;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class InitializeHologramMimic {
    public static boolean showAltTexture = false;

    public static boolean shouldShowAlt() {
        return showAltTexture;
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        ItemStack helmetStack = mc.player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack activeGoggles = ItemStack.EMPTY;

        if (helmetStack.is(ModItems.HOLOGRAM_MONOCLE.get())) {
            activeGoggles = helmetStack;
        } else if (CopperOverthrow.CURIOS_LOADED) {
            activeGoggles = CuriosCompat.findFirstCurio(mc.player, ModItems.HOLOGRAM_MONOCLE.get());
        }

        boolean hasMonocle = activeGoggles.is(ModItems.HOLOGRAM_MONOCLE.get());

        if (hasMonocle != showAltTexture) {
            showAltTexture = hasMonocle;
            mc.levelRenderer.allChanged();
        }
    }
}
