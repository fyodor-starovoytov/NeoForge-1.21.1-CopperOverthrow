package net.star.copperoverthrow.event.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.ModBlocks;
import net.star.copperoverthrow.component.ModDataComponents;
import net.star.copperoverthrow.util.ModTags;

import java.util.List;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class HologramBlockPreviewRenderEvent {
    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        Block targetBlock = ModBlocks.HOLOGRAM_BLOCK_PREVIEW.get();

        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) return;

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (mc.level == null || player == null) return;

        ItemStack useItem = player.getMainHandItem();
        if (!useItem.is(ModTags.Items.C_TOOLS_HOLOGRAM_TOOL)) return;
        if (useItem.get(ModDataComponents.IS_USED) == null) return;
        Block b = useItem.get(ModDataComponents.TARGET_BLOCK);
        if (b != null) {
            if (b == ModBlocks.HOLOGRAM_BLOCK.get()) {
                targetBlock = ModBlocks.HOLOGRAM_BLOCK_PREVIEW.get();
            } else if (b == ModBlocks.DENSE_HOLOGRAM_BLOCK.get()) {
                targetBlock = ModBlocks.DENSE_HOLOGRAM_BLOCK_PREVIEW.get();
            } else if (b == ModBlocks.LIGHT_HOLOGRAM_BLOCK.get()) {
                targetBlock = ModBlocks.LIGHT_HOLOGRAM_BLOCK_PREVIEW.get();
            }
        }

        List<BlockPos> blockPosList = useItem.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST);
        if (blockPosList == null || blockPosList.isEmpty()) return;

        PoseStack poseStack = event.getPoseStack();
        Vec3 camPos = event.getCamera().getPosition();

        float partialTick = event.getPartialTick().getGameTimeDeltaPartialTick(true);
        float totalTicks = player.level().getGameTime() + partialTick;

        float sizeAnimation = (Mth.sin(totalTicks / 10.0f) * 3.0f + 90.0f) / 100.0f;

        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();

        for (BlockPos targetPos : blockPosList) {
            poseStack.pushPose();
            try {
                poseStack.translate(
                        targetPos.getX() - camPos.x + 0.5,
                        targetPos.getY() - camPos.y + 0.5,
                        targetPos.getZ() - camPos.z + 0.5
                );
                poseStack.scale(sizeAnimation, sizeAnimation, sizeAnimation);
                poseStack.translate(-0.5, -0.5, -0.5);

                int blockLight = player.level().getBrightness(LightLayer.BLOCK, targetPos);
                int skyLight = player.level().getBrightness(LightLayer.SKY, targetPos);
                int packedLight = LightTexture.pack(blockLight, skyLight);

                mc.getBlockRenderer().renderSingleBlock(
                        targetBlock.defaultBlockState(),
                        poseStack,
                        bufferSource,
                        packedLight,
                        OverlayTexture.NO_OVERLAY,
                        ModelData.EMPTY,
                        RenderType.translucent()
                );
            } finally {
                poseStack.popPose();
            }
        }

        bufferSource.endBatch();
    }
}
