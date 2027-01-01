package net.star.copperoverthrow.block;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.BakedModelWrapper;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.compat.CuriosCompat;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.event.client.hologram.InitializeHologramMimic;
import net.star.copperoverthrow.item.ModItems;

import javax.annotation.Nullable;
import java.util.ArrayList;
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

        ItemStack helmetStack = player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack activeGoggles = ItemStack.EMPTY;

        if (helmetStack.is(ModItems.HOLOGRAM_MONOCLE.get())) {
            activeGoggles = helmetStack;
        } else if (CopperOverthrow.CURIOS_LOADED) {
            activeGoggles = CuriosCompat.findFirstCurio(player, ModItems.HOLOGRAM_MONOCLE.get());
        }

        ItemContainerContents contents = activeGoggles.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
        if (contents == ItemContainerContents.EMPTY) return null;

        List<BlockState> states = new ArrayList<>(3);

        for (int i = 0; i < 3; i++) {
            if (i < contents.getSlots()) {
                ItemStack slotStack = contents.getStackInSlot(i);
                if (slotStack.getItem() instanceof BlockItem blockItem) {
                    states.add(blockItem.getBlock().defaultBlockState());
                    continue;
                }
            }
            states.add(null);
        }

        if (this.index >= 0 && this.index < states.size()) {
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
