package com.wenxin2.warp_pipes.network;

import com.wenxin2.warp_pipes.network.server_bound.data.ClosePipeButtonPayload;
import com.wenxin2.warp_pipes.network.server_bound.data.ConnectedPipesCheckboxPayload;
import com.wenxin2.warp_pipes.network.server_bound.data.MenuTypePayload;
import com.wenxin2.warp_pipes.network.server_bound.data.PaymentsPayload;
import com.wenxin2.warp_pipes.network.server_bound.data.PipeBubblesButtonPayload;
import com.wenxin2.warp_pipes.network.server_bound.data.PipeBubblesSliderPayload;
import com.wenxin2.warp_pipes.network.server_bound.data.PipePricePayload;
import com.wenxin2.warp_pipes.network.server_bound.data.RenamePipePayload;
import com.wenxin2.warp_pipes.network.server_bound.data.TransferOwnerPayload;
import com.wenxin2.warp_pipes.network.server_bound.data.WaterSourceCheckboxPayload;
import com.wenxin2.warp_pipes.network.server_bound.data.WaterSpoutButtonPayload;
import com.wenxin2.warp_pipes.network.server_bound.data.WaterSpoutSliderPayload;
import com.wenxin2.warp_pipes.network.server_bound.handler.ClosePipeButtonPacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.ConnectedPipesCheckboxPacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.MenuTypePacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.PaymentsPacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.PipeBubblesButtonPacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.PipeBubblesSliderPacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.PipePricePacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.RenamePipePacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.TransferOwnerPacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.WaterSourceCheckboxPacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.WaterSpoutButtonPacket;
import com.wenxin2.warp_pipes.network.server_bound.handler.WaterSpoutSliderPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber
public class PacketHandler {

    @SubscribeEvent
    public static void registerPackets(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("warp_pipes").versioned("1.0.0");

        // Sends to server
        registrar.playToServer(ClosePipeButtonPayload.CLOSE_STATE_PAYLOAD, ClosePipeButtonPayload.STREAM_CODEC, ClosePipeButtonPacket.get()::handle);
        registrar.playToServer(PipeBubblesSliderPayload.BUBBLES_DISTANCE_PAYLOAD, PipeBubblesSliderPayload.STREAM_CODEC, PipeBubblesSliderPacket.get()::handle);
        registrar.playToServer(PipeBubblesButtonPayload.BUBBLES_STATE_PAYLOAD, PipeBubblesButtonPayload.STREAM_CODEC, PipeBubblesButtonPacket.get()::handle);
        registrar.playToServer(RenamePipePayload.RENAME_PIPE_PAYLOAD, RenamePipePayload.STREAM_CODEC, RenamePipePacket.get()::handle);
        registrar.playToServer(WaterSpoutSliderPayload.SPOUT_HEIGHT_PAYLOAD, WaterSpoutSliderPayload.STREAM_CODEC, WaterSpoutSliderPacket.get()::handle);
        registrar.playToServer(WaterSpoutButtonPayload.SPOUT_STATE_PAYLOAD, WaterSpoutButtonPayload.STREAM_CODEC, WaterSpoutButtonPacket.get()::handle);
        registrar.playToServer(WaterSourceCheckboxPayload.PAYLOAD, WaterSourceCheckboxPayload.STREAM_CODEC, WaterSourceCheckboxPacket.get()::handle);
        registrar.playToServer(ConnectedPipesCheckboxPayload.PAYLOAD, ConnectedPipesCheckboxPayload.STREAM_CODEC, ConnectedPipesCheckboxPacket.get()::handle);
        registrar.playToServer(MenuTypePayload.PAYLOAD, MenuTypePayload.STREAM_CODEC, MenuTypePacket.get()::handle);
        registrar.playToServer(PaymentsPayload.PAYLOAD, PaymentsPayload.STREAM_CODEC, PaymentsPacket.get()::handle);
        registrar.playToServer(PipePricePayload.PAYLOAD, PipePricePayload.STREAM_CODEC, PipePricePacket.get()::handle);
        registrar.playToServer(TransferOwnerPayload.PAYLOAD, TransferOwnerPayload.STREAM_CODEC, TransferOwnerPacket.get()::handle);
    }

    public static <MSG extends CustomPacketPayload> void sendToServer(MSG message) {
        PacketDistributor.sendToServer(message);
    }

    public static <MSG extends CustomPacketPayload> void sentToAllClients(MSG message) {
        PacketDistributor.sendToAllPlayers(message);
    }

    public static <MSG extends CustomPacketPayload> void sendToPlayer(MSG message, ServerPlayer player) {
        PacketDistributor.sendToPlayer(player, message);
    }
}
