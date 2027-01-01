package net.star.copperoverthrow.event.gui;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;
import net.star.copperoverthrow.ClientConfig;
import net.star.copperoverthrow.CopperOverthrow;
import org.joml.Vector2ic;

import java.util.List;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class CustomTooltipRender {

    private static final ResourceLocation CHAIN_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "textures/gui/tooltip_weathered_chain.png");

    @SubscribeEvent
    public static void onTooltipColor(RenderTooltipEvent.Color event) {
        if (!ClientConfig.SHOULD_RENDER_CUSTOM_TOOLTIP.get()) return;

        ResourceLocation id = BuiltInRegistries.ITEM.getKey(event.getItemStack().getItem());
        String modId = id.getNamespace();

        if (!modId.equals(CopperOverthrow.MOD_ID)) return;

        event.setBackgroundStart(0xF1402008);
        event.setBackgroundEnd(0xF1481703);
        event.setBorderStart(0xFF34FF89);
        event.setBorderEnd(0xFF14AA3D);
    }

//    @SubscribeEvent
//    public static void onTooltipPre(RenderTooltipEvent.Pre event) {
//        ResourceLocation id = BuiltInRegistries.ITEM.getKey(event.getItemStack().getItem());
//        String modId = id.getNamespace();
//
//        if (!modId.equals(CopperOverthrow.MOD_ID)) return;
//
//        GuiGraphics guiGraphics = event.getGraphics();
//        Font font = event.getFont();
//        List<ClientTooltipComponent> components = event.getComponents();
//
//        if (components.isEmpty()) return;
//
//        int width = 0;
//        int height = components.size() == 1 ? -2 : 0;
//
//        for (ClientTooltipComponent component : components) {
//            int compWidth = component.getWidth(font);
//            if (compWidth > width) {
//                width = compWidth;
//            }
//            height += component.getHeight();
//        }
//
//        Vector2ic pos = event.getTooltipPositioner().positionTooltip(
//                event.getScreenWidth(),
//                event.getScreenHeight(),
//                event.getX(),
//                event.getY(),
//                width,
//                height
//        );
//
//        int x = pos.x();
//        int y = pos.y();
//
//        PoseStack pose = guiGraphics.pose();
//        pose.pushPose();
//        pose.translate(0.0F, 0.0F, 390.0F);
//
//
//        guiGraphics.blit(
//                CHAIN_TEXTURE,
//                x - 12,
//                y - 12,
//                0, 0,
//                width + 24, height + 24,
//                3, 14
//        );
//
//        pose.popPose();
//    }
}
