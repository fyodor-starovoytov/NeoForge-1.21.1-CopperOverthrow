package net.star.copperoverthrow.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.loot.AddItemModifier;

import java.util.concurrent.CompletableFuture;

public class ModGlobalLootModifierProvider extends GlobalLootModifierProvider {
    public ModGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CopperOverthrow.MOD_ID);
    }
    @Override
    protected void start() {
        this.add("cancel_arrow_to_end_city",
                new AddItemModifier(
                        new LootItemCondition[]{
                                new LootTableIdCondition.Builder(BuiltInLootTables.END_CITY_TREASURE.location()).build(),
                                LootItemRandomChanceCondition.randomChance(0.30f).build()
                        },
                        ModItems.CTRL_Z.get()
                )
        );

        this.add("cancel_arrow_to_simple_dungeon",
                new AddItemModifier(
                        new LootItemCondition[]{
                                new LootTableIdCondition.Builder(BuiltInLootTables.SIMPLE_DUNGEON.location()).build(),
                                LootItemRandomChanceCondition.randomChance(0.5f).build()
                        },
                        ModItems.CTRL_Z.get()
                )
        );

        this.add("step_ladder_to_bastion",
                new AddItemModifier(
                        new LootItemCondition[]{
                                new LootTableIdCondition.Builder(BuiltInLootTables.BASTION_TREASURE.location()).build(),
                                LootItemRandomChanceCondition.randomChance(0.25f).build()
                        },
                        ModItems.STEP_LADDER.get()
                )
        );

        this.add("step_ladder_to_nether_fortress",
                new AddItemModifier(
                        new LootItemCondition[]{
                                new LootTableIdCondition.Builder(BuiltInLootTables.NETHER_BRIDGE.location()).build(),
                                LootItemRandomChanceCondition.randomChance(0.20f).build()
                        },
                        ModItems.STEP_LADDER.get()
                )
        );

        this.add("hologram_monocle_to_buried_treasure",
                new AddItemModifier(
                        new LootItemCondition[]{
                                new LootTableIdCondition.Builder(BuiltInLootTables.BURIED_TREASURE.location()).build(),
                                LootItemRandomChanceCondition.randomChance(0.20f).build()
                        },
                        ModItems.HOLOGRAM_MONOCLE.get()
                )
        );

        this.add("hologram_monocle_to_shipwreck",
                new AddItemModifier(
                        new LootItemCondition[]{
                                new LootTableIdCondition.Builder(BuiltInLootTables.SHIPWRECK_TREASURE.location()).build(),
                                LootItemRandomChanceCondition.randomChance(0.20f).build()
                        },
                        ModItems.HOLOGRAM_MONOCLE.get()
                )
        );

        this.add("hologram_monocle_to_shipwreck1",
                new AddItemModifier(
                        new LootItemCondition[]{
                                new LootTableIdCondition.Builder(BuiltInLootTables.SHIPWRECK_SUPPLY.location()).build(),
                                LootItemRandomChanceCondition.randomChance(0.20f).build()
                        },
                        ModItems.HOLOGRAM_MONOCLE.get()
                )
        );

        this.add("glowing_goggles_to_cave",
                new AddItemModifier(
                        new LootItemCondition[]{
                                new LootTableIdCondition.Builder(BuiltInLootTables.ABANDONED_MINESHAFT.location()).build(),
                                LootItemRandomChanceCondition.randomChance(0.25f).build()
                        },
                        ModItems.COPPER_GLOWING_GOGGLES.get()
                )
        );

        this.add("glowing_goggles_to_simple_dungeon",
                new AddItemModifier(
                        new LootItemCondition[]{
                                new LootTableIdCondition.Builder(BuiltInLootTables.SIMPLE_DUNGEON.location()).build(),
                                LootItemRandomChanceCondition.randomChance(0.20f).build()
                        },
                        ModItems.COPPER_GLOWING_GOGGLES.get()
                )
        );
    }
}
