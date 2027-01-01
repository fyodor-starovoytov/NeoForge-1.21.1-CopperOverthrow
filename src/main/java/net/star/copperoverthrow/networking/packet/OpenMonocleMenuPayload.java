package net.star.copperoverthrow.networking.packet;
/*
import io.netty.buffer.ByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.screen.custom.MonocleMenu;

public record OpenMonocleMenuPayload(int slotIndex) implements CustomPacketPayload {
    public static final Type<OpenMonocleMenuPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "open_monocle_menu"));

    public static final StreamCodec<ByteBuf, OpenMonocleMenuPayload> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT,
                    OpenMonocleMenuPayload::slotIndex,
                    OpenMonocleMenuPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(OpenMonocleMenuPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer serverPlayer) {
                ItemStack stack = serverPlayer.getInventory().getItem(payload.slotIndex());
                if (!stack.is(ModItems.HOLOGRAM_MONOCLE)) return;

                serverPlayer.openMenu(
                        new SimpleMenuProvider(
                                (id, inv, p) -> new MonocleMenu(id, inv, payload.slotIndex()),
                                Component.literal("Hologram Monocle")
                        ),
                        buf -> buf.writeVarInt(payload.slotIndex())
                );
            }
        });
    }
}
*/