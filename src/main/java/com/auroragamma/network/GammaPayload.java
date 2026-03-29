package com.auroragamma.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

@SuppressWarnings("SpellCheckingInspection")
public record GammaPayload(int gammaPercent) implements CustomPayload {

    public static final Id<GammaPayload> ID =
            new Id<>(Identifier.of("auroragamma", "gamma"));

    public static final PacketCodec<RegistryByteBuf, GammaPayload> CODEC =
            new PacketCodec<>() {
                @Override
                public GammaPayload decode(RegistryByteBuf buf) {
                    return new GammaPayload(buf.readInt());
                }

                @Override
                public void encode(RegistryByteBuf buf, GammaPayload value) {
                    buf.writeInt(value.gammaPercent());
                }
            };

    @Override
    public Id<GammaPayload> getId() {
        return ID;
    }
}