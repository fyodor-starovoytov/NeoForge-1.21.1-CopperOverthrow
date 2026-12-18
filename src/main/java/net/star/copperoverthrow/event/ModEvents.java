package net.star.copperoverthrow.event;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.HandlerThread;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.component.ModComponent;
import net.star.copperoverthrow.enchantment.ModEnchantments;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.item.armor.GlowingGogglesArmorItem;
import net.star.copperoverthrow.item.custom.diggers.HammerItem;
import net.star.copperoverthrow.networking.ClientPayloadHandler;
import net.star.copperoverthrow.networking.packet.KeyData;
import net.star.copperoverthrow.sound.ModSounds;
import top.theillusivec4.curios.api.CuriosCapability;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID)
public class ModEvents {

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event){
        final PayloadRegistrar registrar = event.registrar("1")
                .executesOn(HandlerThread.MAIN);

        registrar.playToServer(KeyData.TYPE, KeyData.STREAM_CODEC, ClientPayloadHandler::rotateSelection);
    }

    @SubscribeEvent
    public static void registerCurios(RegisterCapabilitiesEvent event){
        event.registerItem(
                CuriosCapability.ITEM,
                (stack, context) -> new ICurio() {
                    @Override
                    public ItemStack getStack() {
                        return null;
                    }

                    @Override
                    public void curioTick(SlotContext slotContext) {
                        LivingEntity livingEntity = slotContext.entity();

                        int currentLight = GlowingGogglesArmorItem.getLight(livingEntity);
                        stack.set(ModComponent.LIGHT_LEVEL, currentLight);

                        MobEffectInstance nightVision = new MobEffectInstance(MobEffects.NIGHT_VISION, 220, 0, false, false, false);
                        livingEntity.addEffect(nightVision);
                    }
                }, ModItems.COPPER_GLOWING_GOGGLES.asItem()
        );
    }
}