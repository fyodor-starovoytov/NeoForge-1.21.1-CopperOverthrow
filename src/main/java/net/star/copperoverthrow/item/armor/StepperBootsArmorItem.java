package net.star.copperoverthrow.item.armor;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraftforge.common.ForgeMod;
import net.star.copperoverthrow.CommonConfig;
import net.star.copperoverthrow.attribute.ModAttributes;

import java.util.UUID;

public class StepperBootsArmorItem extends ArmorItem {
    public StepperBootsArmorItem(ArmorMaterial material, Type type, Properties properties) {
        super(material, type, properties);
    }

    private static final UUID STEP_HEIGHT_MODIFIER_UUID = UUID.randomUUID();
    private static final UUID SAFE_FALL_MODIFIER_UUID = UUID.randomUUID();

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        if (slot == EquipmentSlot.FEET) {
            ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();

            builder.putAll(super.getDefaultAttributeModifiers(slot));

            builder.put(
                    ForgeMod.STEP_HEIGHT_ADDITION.get(),
                    new AttributeModifier(
                            STEP_HEIGHT_MODIFIER_UUID,
                            "Stepper step-height",
                            CommonConfig.STEPPER_BOOTS_STEP_HEIGHT.get(),
                            AttributeModifier.Operation.ADDITION
                    )
            );

            builder.put(
                    ModAttributes.SAFE_FALL_DISTANCE.get(),
                    new AttributeModifier(
                            SAFE_FALL_MODIFIER_UUID,
                            "Stepper safe fall distance",
                            CommonConfig.STEPPER_BOOTS_SAFE_FALL_DISTANCE.get(),
                            AttributeModifier.Operation.ADDITION
                    )
            );

            return builder.build();
        }
        return super.getDefaultAttributeModifiers(slot);
    }

    @Override
    public boolean canWalkOnPowderedSnow(ItemStack stack, LivingEntity wearer) {
        return true;
    }


    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        if (enchantment.category == EnchantmentCategory.BREAKABLE) {
            return true;
        }
        if (enchantment.category == EnchantmentCategory.ARMOR_FEET) {
            return true;
        }
        return super.canApplyAtEnchantingTable(stack, enchantment);
    }
}
