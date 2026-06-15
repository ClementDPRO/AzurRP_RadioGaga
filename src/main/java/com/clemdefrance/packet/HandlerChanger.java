package com.clemdefrance.packet;

import com.clemdefrance.voice.Radiocall;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.util.UUID;

public class HandlerChanger implements IMessageHandler<PacketChanger, IMessage> {
    @Override
    public IMessage onMessage(PacketChanger msg, MessageContext ctx) {
        EntityPlayerMP playerMP = ctx.getServerHandler().player;
        UUID uuid = playerMP.getUniqueID();

        int CurrentCanal = 100;
        int NewCanal = CurrentCanal + msg.direction;

        if(NewCanal < 0) NewCanal = 0;

        Radiocall.disconnectRadioPlayer(uuid);
        Radiocall.connect(uuid, NewCanal);

        return null;
    }
}
