package com.ruhdas;

import com.ruhdas.client.ClientState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.function.Supplier;

public final class Net {
    private static final String VERSION = "2";
    private static SimpleChannel channel;

    public static void register() {
        channel = NetworkRegistry.newSimpleChannel(new ResourceLocation(RuhdasMod.ID, "main"),
                () -> VERSION, VERSION::equals, VERSION::equals);
        channel.registerMessage(0, ToClient.class, ToClient::write, ToClient::read, ToClient::handle);
        channel.registerMessage(1, ToServer.class, ToServer::write, ToServer::new, ToServer::handle);
    }

    public static void toClient(ServerPlayer player, CompoundTag data) {
        channel.send(PacketDistributor.PLAYER.with(() -> player), new ToClient(data));
    }

    /** action: 0 pick starter, 1 throw/recall, 2 move, 3 capsule, 4 run */
    public static void toServer(int action, int argument) {
        channel.sendToServer(new ToServer(action, argument));
    }

    public record ToClient(CompoundTag data) {
        static ToClient read(FriendlyByteBuf buffer) {
            return new ToClient(buffer.readNbt());
        }

        void write(FriendlyByteBuf buffer) {
            buffer.writeNbt(data);
        }

        void handle(Supplier<NetworkEvent.Context> context) {
            context.get().enqueueWork(() ->
                    DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientState.receive(data)));
            context.get().setPacketHandled(true);
        }
    }

    public record ToServer(int action, int argument) {
        public ToServer(FriendlyByteBuf buffer) {
            this(buffer.readVarInt(), buffer.readVarInt());
        }

        void write(FriendlyByteBuf buffer) {
            buffer.writeVarInt(action);
            buffer.writeVarInt(argument);
        }

        void handle(Supplier<NetworkEvent.Context> context) {
            context.get().enqueueWork(() -> {
                ServerPlayer player = context.get().getSender();
                if (player == null) {
                    return;
                }
                if (action == 0) {
                    chooseStarter(player, argument);
                } else if (action == 1) {
                    Party.toggle(player, argument);
                } else {
                    Battle.action(player, action, argument);
                }
            });
            context.get().setPacketHandled(true);
        }

        private static void chooseStarter(ServerPlayer player, int choice) {
            if (!Party.list(player).isEmpty() || choice < 0 || choice >= Species.values().length
                    || !Species.values()[choice].starter) {
                Party.sync(player);
                return;
            }
            Species species = Species.values()[choice];
            Party.add(player, species, 5, species.maxHp(5));
        }
    }
}
