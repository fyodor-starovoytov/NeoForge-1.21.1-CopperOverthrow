package net.star.copperoverthrow.compat;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.item.armor.client.model.GlowingGogglesModel;
import net.star.copperoverthrow.item.armor.client.model.HologramMonocleModel;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public final class CuriosClientCompat {
    private CuriosClientCompat() {}

    public static void registerRenderers() {
        CuriosRendererRegistry.register(
                ModItems.COPPER_GLOWING_GOGGLES.get(),
                GogglesCurioRenderer::new
        );
        CuriosRendererRegistry.register(
                ModItems.HOLOGRAM_MONOCLE.get(),
                MonocleCurioRenderer::new
        );
    }

    public static class GogglesCurioRenderer implements ICurioRenderer {
        private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
                CopperOverthrow.MOD_ID,
                "textures/models/armor/copper_glowing_goggles.png"
        );

        private final GlowingGogglesModel model;

        public GogglesCurioRenderer() {
            this.model = new GlowingGogglesModel(GlowingGogglesModel.createBodyLayer().bakeRoot());
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T extends LivingEntity, M extends EntityModel<T>> void render(
                ItemStack stack,
                SlotContext slotContext,
                PoseStack poseStack,
                RenderLayerParent<T, M> renderLayerParent,
                MultiBufferSource buffer,
                int light,
                float limbSwing,
                float limbSwingAmount,
                float partialTicks,
                float ageInTicks,
                float netHeadYaw,
                float headPitch
        ) {
            if (!(renderLayerParent.getModel() instanceof HumanoidModel<?> parentModel)) {
                return;
            }

            model.partVisible(EquipmentSlot.HEAD);
            ((HumanoidModel<T>) parentModel).copyPropertiesTo((HumanoidModel<T>) model);
            model.head.copyFrom(parentModel.head);

            VertexConsumer vertexConsumer = ItemRenderer.getArmorFoilBuffer(
                    buffer,
                    RenderType.armorCutoutNoCull(TEXTURE),
                    stack.hasFoil()
            );
            model.renderToBuffer(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY);
        }
    }
    public static class MonocleCurioRenderer implements ICurioRenderer {
        private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
                CopperOverthrow.MOD_ID,
                "textures/models/armor/hologram_monocle.png"
        );

        private final HologramMonocleModel model;

        public MonocleCurioRenderer() {
            this.model = new HologramMonocleModel(HologramMonocleModel.createBodyLayer().bakeRoot());
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T extends LivingEntity, M extends EntityModel<T>> void render(
                ItemStack stack,
                SlotContext slotContext,
                PoseStack poseStack,
                RenderLayerParent<T, M> renderLayerParent,
                MultiBufferSource buffer,
                int light,
                float limbSwing,
                float limbSwingAmount,
                float partialTicks,
                float ageInTicks,
                float netHeadYaw,
                float headPitch
        ) {
            if (!(renderLayerParent.getModel() instanceof HumanoidModel<?> parentModel)) {
                return;
            }

            model.partVisible(EquipmentSlot.HEAD);
            ((HumanoidModel<T>) parentModel).copyPropertiesTo((HumanoidModel<T>) model);
            model.head.copyFrom(parentModel.head);

            VertexConsumer vertexConsumer = ItemRenderer.getArmorFoilBuffer(
                    buffer,
                    RenderType.armorCutoutNoCull(TEXTURE),
                    stack.hasFoil()
            );
            model.renderToBuffer(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY);
        }
    }
}
