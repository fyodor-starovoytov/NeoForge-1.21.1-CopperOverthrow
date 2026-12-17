package net.star.copperoverthrow.event.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterItemDecorationsEvent;
import net.star.copperoverthrow.ClientConfig;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.ModBlocks;
import net.star.copperoverthrow.component.MDC;
import net.star.copperoverthrow.util.ModTags;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class RenderTargetBlockItemDecorator {

    private static final ResourceLocation HOLOGRAM_FRAME_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "textures/gui/hologram_overlay_frame.png");

    private static final ResourceLocation DENSE_HOLOGRAM_FRAME_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "textures/gui/dense_hologram_overlay_frame.png");

    private static final ResourceLocation LIGHT_HOLOGRAM_FRAME_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "textures/gui/light_hologram_overlay_frame.png");


    @SubscribeEvent
    public static void registerItemDecorators(RegisterItemDecorationsEvent event) {
        for (Item item : BuiltInRegistries.ITEM) {
            event.register(item, (guiGraphics, font, stack, x, y) -> {
                if (stack.is(ModTags.Items.C_TOOLS_HOLOGRAM_TOOL)) {
                    if (stack.get(MDC.TARGET_BLOCK) == null) return false;

                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();

                    if (ClientConfig.RENDER_TARGET_BLOCK.get()) {
                        guiGraphics.pose().pushPose();

                        guiGraphics.pose().translate(0, 0, 200);

                        Block b = stack.get(MDC.TARGET_BLOCK);
                        if (b != null) {
                            if (b == ModBlocks.HOLOGRAM_BLOCK.get()) {
                                guiGraphics.blit(HOLOGRAM_FRAME_TEXTURE, x, y, 0, 0, 16, 16, 16, 16);
                            } else if (b == ModBlocks.DENSE_HOLOGRAM_BLOCK.get()) {
                                guiGraphics.blit(DENSE_HOLOGRAM_FRAME_TEXTURE, x, y, 0, 0, 16, 16, 16, 16);
                            } else if (b == ModBlocks.LIGHT_HOLOGRAM_BLOCK.get()) {
                                guiGraphics.blit(LIGHT_HOLOGRAM_FRAME_TEXTURE, x, y, 0, 0, 16, 16, 16, 16);
                            }
                        }

                        guiGraphics.pose().popPose();
                    }

                    RenderSystem.disableBlend();
                }
                return false;
            });
        }
    }
}
