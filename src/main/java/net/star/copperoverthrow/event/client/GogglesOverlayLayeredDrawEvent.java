package net.star.copperoverthrow.event.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.star.copperoverthrow.ClientConfig;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.CommonConfig;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.util.CuriosCompat;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class GogglesOverlayLayeredDrawEvent implements LayeredDraw.Layer {

    @Override
    public void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
        if (!ClientConfig.GOGGLES_GREEN_OVERLAY.getAsBoolean()) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        ItemStack helmetStack = mc.player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack activeGoggles = ItemStack.EMPTY;

        if (helmetStack.is(ModItems.COPPER_GLOWING_GOGGLES.get())) {
            activeGoggles = helmetStack;
        } else if (CopperOverthrow.CURIOS_LOADED) {
            activeGoggles = CuriosCompat.findFirstCurio(mc.player, ModItems.COPPER_GLOWING_GOGGLES.get());
        }

        if (activeGoggles.isEmpty()) {
            return;
        }

        int width = guiGraphics.guiWidth();
        int height = guiGraphics.guiHeight();
        guiGraphics.fillGradient(0, 0, width, height, 0x4D067d00, 0x3A067d00);

        if (CommonConfig.GOGGLES_BLINDING.getAsBoolean()) {
            int lightLevel = Math.max(0, activeGoggles.getOrDefault(ModComponent.LIGHT_LEVEL.get(), 0) - 10);

            float alpha = Mth.clamp(lightLevel / 5.0f, 0.0f, 1.0f);
            int alphaInt = (int) (alpha * 255.0f);
            int color = (alphaInt << 24) | 0xCCCCCC;

            guiGraphics.fill(0, 0, width, height, color);
        }
    }

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerBelow(
                VanillaGuiLayers.CAMERA_OVERLAYS,
                ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "goggles_overlay"),
                new GogglesOverlayLayeredDrawEvent()
        );
    }
}
