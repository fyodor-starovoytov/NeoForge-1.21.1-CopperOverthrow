package net.star.copperoverthrow.event.client.hologram;

import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.HologramBakedModel;
import net.star.copperoverthrow.block.ModBlocks;

import java.util.Map;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class HologramModelEvents {

    @SubscribeEvent
    public static void modifyHologramRender(ModelEvent.ModifyBakingResult event) {
        Map<ModelResourceLocation, BakedModel> models = event.getModels();

        for (BlockState state : ModBlocks.HOLOGRAM_BLOCK.get().getStateDefinition().getPossibleStates()) {
            ModelResourceLocation model = BlockModelShaper.stateToModelLocation(state);
            BakedModel originalModel = models.get(model);

            if (originalModel != null) {
                models.put(model, new HologramBakedModel(originalModel, 0));
            }
        }

        for (BlockState state : ModBlocks.DENSE_HOLOGRAM_BLOCK.get().getStateDefinition().getPossibleStates()) {
            ModelResourceLocation model = BlockModelShaper.stateToModelLocation(state);
            BakedModel originalModel = models.get(model);

            if (originalModel != null) {
                models.put(model, new HologramBakedModel(originalModel, 1));
            }
        }

        for (BlockState state : ModBlocks.LIGHT_HOLOGRAM_BLOCK.get().getStateDefinition().getPossibleStates()) {
            ModelResourceLocation model = BlockModelShaper.stateToModelLocation(state);
            BakedModel originalModel = models.get(model);

            if (originalModel != null) {
                models.put(model, new HologramBakedModel(originalModel, 2));
            }
        }
    }
}
