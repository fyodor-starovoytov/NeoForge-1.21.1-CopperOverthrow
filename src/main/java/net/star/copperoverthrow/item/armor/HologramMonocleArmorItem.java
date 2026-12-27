package net.star.copperoverthrow.item.armor;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.component.ModComponent;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class HologramMonocleArmorItem extends AbstractExtendedArmorItem {
    private static final ResourceLocation TEXTURE = makeCustomTextureLocation(CopperOverthrow.MOD_ID, "hologram_monocle");

    public HologramMonocleArmorItem(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties);
    }

    @Override
    public boolean isFullSetActive(LivingEntity living) {
        return false;
    }

    @Override
    public @Nullable ResourceLocation getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, ArmorMaterial.Layer layer, boolean innerModel) {
        return TEXTURE;
    }

    @Override
    public boolean onDroppedByPlayer(ItemStack item, Player player) {
//        FOR TESTING
//        List<BlockState> blockstates = new ArrayList<>(3);
//
//        blockstates.add(Blocks.STONE.defaultBlockState());
//        blockstates.add(Blocks.REDSTONE_TORCH.defaultBlockState());
//        blockstates.add(Blocks.SMITHING_TABLE.defaultBlockState());
//
//        item.set(ModComponent.BLOCKSTATE_LIST, blockstates);
        return super.onDroppedByPlayer(item, player);
    }
}