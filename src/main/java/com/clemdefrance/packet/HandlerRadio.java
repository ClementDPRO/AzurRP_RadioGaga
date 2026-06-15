package com.clemdefrance.packet;

import com.clemdefrance.voice.Radiocall;
import de.maxhenkel.voicechat.api.VoicechatConnection;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.util.UUID;

public class HandlerRadio implements IMessageHandler<PacketRadio, IMessage> {

    @Override
    public IMessage onMessage(PacketRadio message, MessageContext ctx) {
        EntityPlayerMP player = ctx.getServerHandler().player;
        UUID uuid = player.getUniqueID();

        switch (message.actionID) {
            case 1:
                Radiocall.connect(uuid, message.valeur);
                break;

            case 2:
                Radiocall.disconnectRadioPlayer(uuid);
                break;

            case 3:
                if (Radiocall.muted.contains(uuid)) {
                    Radiocall.muted.remove(uuid);
                    player.sendMessage(new net.minecraft.util.text.TextComponentString("§a[Radio] Micro réactivé."));
                } else {
                    Radiocall.muted.add(uuid);
                    player.sendMessage(new net.minecraft.util.text.TextComponentString("§c[Radio] Micro coupé (Mute)."));
                }
                break;

            case 4:
                int canalActuel = 100;

                if (Radiocall.serverApi != null) {
                    VoicechatConnection conn = Radiocall.serverApi.getConnectionOf(uuid);
                    if (conn != null && conn.isInGroup() && conn.getGroup() != null) {
                        try {
                            canalActuel = Integer.parseInt(conn.getGroup().getName());
                        } catch (NumberFormatException e) {
                        }
                    }
                }

                int nouveauCanal = canalActuel + message.valeur;
                if (nouveauCanal < 0) nouveauCanal = 0;

                Radiocall.disconnectRadioPlayer(uuid);
                Radiocall.connect(uuid, nouveauCanal);
                break;
        }
        return null;
    }
}