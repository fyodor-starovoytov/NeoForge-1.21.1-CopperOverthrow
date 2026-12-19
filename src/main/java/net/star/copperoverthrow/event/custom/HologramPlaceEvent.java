package net.star.copperoverthrow.event.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;

import java.util.List;

public class HologramPlaceEvent extends Event implements ICancellableEvent {

    private final Player player;
    private final List<BlockPos> pos;

    public HologramPlaceEvent(Player player, List<BlockPos> pos) {
        this.player = player;
        this.pos = pos;
    }

    public List<BlockPos> getPos() {
        return pos;
    }

    public Player getPlayer() {
        return player;
    }
}
