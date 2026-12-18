package net.star.copperoverthrow.util;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;

public final class CuriosCompat {
    private CuriosCompat() {}

    public static final boolean CURIOS_LOADED = ModList.get().isLoaded("curios");

    public static ItemStack findFirstCurio(Player player, Item item) {
        return CuriosApi.getCuriosInventory(player)
                .flatMap(inv -> inv.findFirstCurio(item))
                .map(SlotResult::stack)
                .orElse(ItemStack.EMPTY);
    }
}

