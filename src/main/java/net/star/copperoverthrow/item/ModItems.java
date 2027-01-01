package net.star.copperoverthrow.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShearsItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.effect.ModEffects;
import net.star.copperoverthrow.item.armor.*;
import net.star.copperoverthrow.item.custom.*;
import net.star.copperoverthrow.item.custom.curio.CtrlZItem;
import net.star.copperoverthrow.item.custom.curio.HologramMonocleArmorItem;
import net.star.copperoverthrow.item.custom.curio.StepLadderItem;
import net.star.copperoverthrow.item.custom.diggers.*;
import net.star.copperoverthrow.item.custom.hologram.*;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CopperOverthrow.MOD_ID);

    public static final DeferredItem<Item> BEE_CATCHER = ITEMS.register("bee_catcher",
            () -> new BeeCatcherItem(new Properties().stacksTo(1)));

    public static final DeferredItem<Item> CTRL_Z = ITEMS.register("ctrl_z",
            () -> new CtrlZItem(new Properties().stacksTo(1)));

    public static final DeferredItem<Item> STEP_LADDER = ITEMS.register("step_ladder",
            () -> new StepLadderItem(new Properties().stacksTo(1)));

    public static final DeferredItem<Item> COPPER_SEXTANT = ITEMS.register("copper_sextant",
            () -> new CopperSextant(new Properties().durability(727).stacksTo(1)));

    public static final DeferredItem<Item> COPPER_FILL_BUCKET = ITEMS.register("copper_fill_bucket",
            () -> new CopperFillBucketItem(new Properties().durability(727).stacksTo(1)));

    public static final DeferredItem<Item> COPPER_LONG_RULER = ITEMS.register("copper_long_ruler",
            () -> new CopperLongRuler(new Properties().durability(727).stacksTo(1)));

    public static final DeferredItem<Item> COPPER_ERASER = ITEMS.register("copper_eraser",
            () -> new CopperEraser(new Properties().durability(472).stacksTo(1)));

    public static final DeferredItem<Item> COPPER_COPY_HAND = ITEMS.register("copper_pan_tool",
            () -> new CopperCopyHand(new Properties().durability(727).stacksTo(1)));

    public static final DeferredItem<Item> COPPER_CHISEL = ITEMS.register("copper_chisel",
            () -> new CopperChiselItem(new Properties().durability(472).stacksTo(1)));

    public static final DeferredItem<Item> COPPER_TROWEL = ITEMS.register("copper_trowel",
            () -> new CopperTrowelItem(new Properties().durability(472).stacksTo(1)));

    public static final DeferredItem<Item> COPPER_COOKIE = ITEMS.register("copper_cookie",
            () -> new Item(new Properties().food(new FoodProperties.Builder()
                    .nutrition(3)
                    .saturationModifier(2.0F)
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 0), 1.0F)
                    .effect(() -> new MobEffectInstance(ModEffects.CONDUCTIVITY_EFFECT, 1200, 0, false, false, true), 1.0F)
                    .alwaysEdible()
                    .build())));

    public static final DeferredItem<ArmorItem> COPPER_STEPPER_LEGGINGS = ITEMS.register("copper_stepper_leggings",
            () -> new StepperLeggingsArmorItem(ModArmorMaterials.STEPPER_ARMOR, ArmorItem.Type.LEGGINGS,
                    new Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(15))));

    public static final DeferredItem<ArmorItem> COPPER_STEPPER_BOOTS = ITEMS.register("copper_stepper_boots",
            () -> new StepperBootsArmorItem(ModArmorMaterials.STEPPER_ARMOR, ArmorItem.Type.BOOTS,
                    new Properties().durability(ArmorItem.Type.BOOTS.getDurability(15))));

    public static final DeferredItem<ArmorItem> CRASH_HELMET = ITEMS.register("crash_helmet",
            () -> new CrashHelmetArmorItem(ModArmorMaterials.CRASH_HELMET, ArmorItem.Type.HELMET,
                    new Properties().durability(ArmorItem.Type.HELMET.getDurability(25))));

    public static final DeferredItem<ArmorItem> HOLOGRAM_MONOCLE = ITEMS.register("hologram_monocle",
            () -> new HologramMonocleArmorItem(ModArmorMaterials.STEPPER_ARMOR, ArmorItem.Type.HELMET,
                    new Properties().durability(ArmorItem.Type.HELMET.getDurability(10))));

    public static final DeferredItem<ArmorItem> COPPER_EXOSKELETON = ITEMS.register("copper_exoskeleton",
            () -> new CopperExoskeletonArmorItem(ModArmorMaterials.STEPPER_ARMOR, ArmorItem.Type.CHESTPLATE,
                    new Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(25))));

    public static final DeferredItem<ArmorItem> COPPER_GLOWING_GOGGLES = ITEMS.register("copper_glowing_goggles",
            () -> new GlowingGogglesArmorItem(ModArmorMaterials.STEPPER_ARMOR, ArmorItem.Type.HELMET,
                    new Properties().durability(ArmorItem.Type.HELMET.getDurability(10))));

    public static final DeferredItem<HammerItem> COPPER_HAMMER = ITEMS.register("copper_hammer",
            () -> new HammerItem(ModToolTiers.COPPER_REINFORCED, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.COPPER_REINFORCED, 6f, -3.6f))));

    public static final DeferredItem<DoublePickaxesItem> COPPER_DOUBLE_PICKAXES = ITEMS.register("copper_double_pickaxes",
            () -> new DoublePickaxesItem(ModToolTiers.COPPER_MEDIUM, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.COPPER_MEDIUM, 0f, -3.2f))));

    public static final DeferredItem<Item> COPPER_DOUBLE_PICKAXES_LEFT = ITEMS.register("copper_double_pickaxes_left",
            () -> new DoublePickaxesLeftItem(ModToolTiers.COPPER_MEDIUM, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.COPPER_MEDIUM, 0f, -3.2f))));

    public static final DeferredItem<CrowbarItem> COPPER_CROWBAR = ITEMS.register("copper_crowbar",
            () -> new CrowbarItem(ModToolTiers.COPPER_WEAK, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.COPPER_WEAK, 0f, -2.8f))));

    public static final DeferredItem<Item> COPPER_HANDSAW = ITEMS.register("copper_handsaw",
            () -> new HandsawItem(new Properties().durability(727).stacksTo(1).component(DataComponents.TOOL, ShearsItem.createToolProperties())));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
