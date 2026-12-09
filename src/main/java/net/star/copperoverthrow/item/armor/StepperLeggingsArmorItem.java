package net.star.copperoverthrow.item.armor;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraftforge.common.ForgeMod;
import net.star.copperoverthrow.CommonConfig;

import java.util.UUID;

public class StepperLeggingsArmorItem extends ArmorItem {
    public StepperLeggingsArmorItem(ArmorMaterial material, Type type, Properties properties) {
        super(material, type, properties);
    }

    private static final UUID SPEED_MODIFIER_UUID = UUID.randomUUID();
    private static final UUID SWIM_MODIFIER_UUID = UUID.randomUUID();

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        if (slot == EquipmentSlot.LEGS) {
            ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();

            builder.putAll(super.getDefaultAttributeModifiers(slot));

            builder.put(
                    Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            SPEED_MODIFIER_UUID,
                            "Stepper movement speed",
                            CommonConfig.STEPPER_LEGGINGS_SPEED_BOOST.get(),
                            AttributeModifier.Operation.ADDITION
                    )
            );

            builder.put(
                    ForgeMod.SWIM_SPEED.get(),
                    new AttributeModifier(
                            SWIM_MODIFIER_UUID,
                            "Stepper swim boost",
                            CommonConfig.STEPPER_LEGGINGS_WATER_MOBILITY.get(),
                            AttributeModifier.Operation.ADDITION
                    )
            );

            return builder.build();
        }
        return super.getDefaultAttributeModifiers(slot);
    }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        if (enchantment.category == EnchantmentCategory.BREAKABLE) {
            return true;
        }
        if (enchantment.category == EnchantmentCategory.ARMOR_LEGS) {
            return true;
        }
        return super.canApplyAtEnchantingTable(stack, enchantment);
    }
}
