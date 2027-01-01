package net.star.copperoverthrow.compat;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.item.armor.GlowingGogglesArmorItem;
import net.star.copperoverthrow.item.custom.curio.StepLadderItem;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.CuriosCapability;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.SlotResult;
import top.theillusivec4.curios.api.type.capability.ICurio;

public final class CuriosCompat {
    private CuriosCompat() {}

    public static ItemStack findFirstCurio(Player player, Item item) {
        return CuriosApi.getCuriosInventory(player)
                .flatMap(inv -> inv.findFirstCurio(item))
                .map(SlotResult::stack)
                .orElse(ItemStack.EMPTY);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override
                    public ItemStack getStack() {
                        return stack;
                    }

                    @Override
                    public void curioTick(SlotContext slotContext) {
                        LivingEntity livingEntity = slotContext.entity();
                        if (livingEntity.level().isClientSide()) {
                            return;
                        }

                        int currentLight = GlowingGogglesArmorItem.getLight(livingEntity);
                        stack.set(ModComponent.LEVEL, currentLight);

                        MobEffectInstance nightVision = new MobEffectInstance(MobEffects.NIGHT_VISION, 220, 0, false, false, false);
                        livingEntity.addEffect(nightVision);
                    }
                },
                ModItems.COPPER_GLOWING_GOGGLES.asItem()
        );

        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override
                    public ItemStack getStack() {
                        return stack;
                    }

                    @Override
                    public void curioTick(SlotContext slotContext) {
                        LivingEntity livingEntity = slotContext.entity();
                        Level level = livingEntity.level();
                        if (level.isClientSide()) {
                            return;
                        }
                        if (!(livingEntity instanceof Player player)){
                            return;
                        }
                        StepLadderItem.buildBlocks(player, stack, level);
                    }
                },
                ModItems.STEP_LADDER.asItem()
        );
    }

    public static ItemStack getCurioStack(Player player, String curioId, int slotIndex) {
        return CuriosApi.getCuriosInventory(player)
                .flatMap(inv -> inv.getStacksHandler(curioId))
                .map(handler -> {
                    if (slotIndex >= 0 && slotIndex < handler.getStacks().getSlots()) {
                        return handler.getStacks().getStackInSlot(slotIndex);
                    }
                    return ItemStack.EMPTY;
                })
                .orElse(ItemStack.EMPTY);
    }
}

