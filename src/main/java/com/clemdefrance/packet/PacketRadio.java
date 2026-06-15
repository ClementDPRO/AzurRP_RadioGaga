package com.clemdefrance.packet;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketRadio implements IMessage {
    public int actionID;
    public int valeur;

    public PacketRadio() {}

    public PacketRadio(int actionID, int valeur) {
        this.actionID = actionID;
        this.valeur = valeur;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.actionID = buf.readInt();
        this.valeur = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.actionID);
        buf.writeInt(this.valeur);
    }
}
