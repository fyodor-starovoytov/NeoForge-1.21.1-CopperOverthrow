package net.star.copperoverthrow.event.client.draw;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.star.copperoverthrow.ClientConfig;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.compat.CuriosCompat;
import net.star.copperoverthrow.item.ModItems;

public class MonocleOverlayLayeredDrawEvent implements LayeredDraw.Layer {

    @Override
    public void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
        if (!ClientConfig.MONOCLE_BLUE_OVERLAY.getAsBoolean()) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        ItemStack helmetStack = mc.player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack activeGoggles = ItemStack.EMPTY;

        if (helmetStack.is(ModItems.HOLOGRAM_MONOCLE.get())) {
            activeGoggles = helmetStack;
        } else if (CopperOverthrow.CURIOS_LOADED) {
            activeGoggles = CuriosCompat.findFirstCurio(mc.player, ModItems.HOLOGRAM_MONOCLE.get());
        }

        if (activeGoggles.isEmpty()) {
            return;
        }

        int width = guiGraphics.guiWidth();
        int height = guiGraphics.guiHeight();


        guiGraphics.fillGradient(0, 0, width, height, 0x334F787D, 0x3334627D);
    }
}
