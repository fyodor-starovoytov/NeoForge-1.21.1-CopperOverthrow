package net.star.copperoverthrow.item.custom.curio;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.item.armor.AbstractExtendedArmorItem;
import net.star.copperoverthrow.screen.custom.MonocleMenu;
import org.jetbrains.annotations.Nullable;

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
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            if (!player.isCrouching()) return super.use(level, player, hand);
            int slotIndex = (hand == InteractionHand.MAIN_HAND)
                    ? serverPlayer.getInventory().selected
                    : Inventory.SLOT_OFFHAND;

            serverPlayer.openMenu(
                    new SimpleMenuProvider(
                            (id, inv, p) -> new MonocleMenu(id, inv, slotIndex),
                            Component.literal("Hologram Monocle")
                    ),
                    buf -> buf.writeVarInt(slotIndex)
            );
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}