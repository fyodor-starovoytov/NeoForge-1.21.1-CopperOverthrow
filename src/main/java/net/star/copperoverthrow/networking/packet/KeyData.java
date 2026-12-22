package net.star.copperoverthrow.networking.packet;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.star.copperoverthrow.CopperOverthrow;

public record KeyData(int action, boolean value) implements CustomPacketPayload {
    public static final Type<KeyData> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "key_data")
    );

    public static final StreamCodec<ByteBuf, KeyData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT,
            KeyData::action,

            ByteBufCodecs.BOOL,
            KeyData::value,

            KeyData::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}