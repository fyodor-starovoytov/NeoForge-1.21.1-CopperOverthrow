package net.star.copperoverthrow.event;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.ModBlocks;
import net.star.copperoverthrow.component.ModDataComponents;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.util.ModTags;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class HologramBlockPreviewRenderEvent {
    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) return;

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (mc.level == null || player == null) return;

        ItemStack useItem = player.getMainHandItem();
        if (!useItem.is(ModTags.Items.C_TOOLS_HOLOGRAM_TOOL)) return;
        if (useItem.get(ModDataComponents.IS_USED) == null) return;

        List<BlockPos> blockPosList = useItem.get(ModDataComponents.TEMPORAL_BLOCKPOS_LIST);
        if (blockPosList == null || blockPosList.isEmpty()) return;

        PoseStack poseStack = event.getPoseStack();
        Vec3 camPos = event.getCamera().getPosition();
        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();

        for (BlockPos targetPos : blockPosList) {
            poseStack.pushPose();
            try {
                poseStack.translate(
                        targetPos.getX() - camPos.x,
                        targetPos.getY() - camPos.y,
                        targetPos.getZ() - camPos.z
                );

                int blockLight = player.level().getBrightness(LightLayer.BLOCK, targetPos);
                int skyLight = player.level().getBrightness(LightLayer.SKY, targetPos);
                int packedLight = LightTexture.pack(blockLight, skyLight);

                mc.getBlockRenderer().renderSingleBlock(
                        ModBlocks.HOLOGRAM_BLOCK.get().defaultBlockState(),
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
