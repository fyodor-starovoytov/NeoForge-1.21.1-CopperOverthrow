package net.star.copperoverthrow.block;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.BakedModelWrapper;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.event.client.hologram.InitializeHologramMimic;

import javax.annotation.Nullable;
import java.util.List;

public class HologramBakedModel extends BakedModelWrapper<BakedModel> {
    private final int index;

    public HologramBakedModel(BakedModel originalModel, int index) {
        super(originalModel);
        this.index = index;
    }

    private BakedModel getMimicModel(BlockState mimicState) {
        return Minecraft.getInstance()
                .getBlockRenderer()
                .getBlockModelShaper()
                .getBlockModel(mimicState);
    }

    @Nullable
    private BlockState getMimicState() {
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return null;
        }

        ItemStack stack = player.getItemBySlot(EquipmentSlot.HEAD);
        List<BlockState> states = stack.get(ModComponent.BLOCKSTATE_LIST.get());

        if (states != null && this.index >= 0 && this.index < states.size()) {
            BlockState chosen = states.get(this.index);
            if (chosen != null) {
                return chosen;
            }
        }

        return null;
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side,
                                    RandomSource rand, ModelData data, @Nullable RenderType renderType) {
        if (InitializeHologramMimic.shouldShowAlt()) {
            BlockState mimicState = getMimicState();
            if (mimicState != null) {
                BakedModel mimicModel = getMimicModel(mimicState);
                if (mimicModel != this && !(mimicModel instanceof HologramBakedModel)) {
                    return mimicModel.getQuads(mimicState, side, rand, data, renderType);
                }
            }
        }
        return originalModel.getQuads(state, side, rand, data, renderType);
    }


//    @Override
//    public TextureAtlasSprite getParticleIcon(ModelData data) {
//        if (InitializeHologramMimic.shouldShowAlt()) {
//            return getMimicModel(getMimicState()).getParticleIcon(data);
//        }
//        return originalModel.getParticleIcon(data);
//    }
}
