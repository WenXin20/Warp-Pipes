package com.wenxin2.warp_pipes.network.server_bound.handler;

import com.wenxin2.warp_pipes.blocks.entities.WarpPipeBlockEntity;
import com.wenxin2.warp_pipes.inventory.WarpPipeMenu;
import com.wenxin2.warp_pipes.network.server_bound.data.MenuTypePayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class MenuTypePacket {
    public static final MenuTypePacket INSTANCE = new MenuTypePacket();

    public static MenuTypePacket get() {
        return INSTANCE;
    }

    public void handle(final MenuTypePayload payload, IPayloadContext context) {
        if (context.flow().isServerbound()) {
            context.enqueueWork(() -> {
                ServerPlayer player = (ServerPlayer) context.player();

                if (player.containerMenu.containerId != payload.containerId())
                    return;

                if (player.containerMenu instanceof WarpPipeMenu menu) {
                    menu.getAccess().execute((level, pos) -> {
                        if (level.getBlockEntity(pos) instanceof WarpPipeBlockEntity pipeBE) {
                            int menuType = Mth.clamp(payload.menuTypeID(), WarpPipeMenu.WARP_PIPE_TAB, WarpPipeMenu.PAYMENTS_TAB);

                            if (menuType != WarpPipeMenu.PAYMENTS_TAB || pipeBE.canAccessPayments(player))
                                pipeBE.setMenuType(menuType);
                        }
                    });
                }
            });
        }
    }
}