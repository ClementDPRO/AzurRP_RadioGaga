package com.clemdefrance.packet;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketChanger implements IMessage {
    public int direction;

    public PacketChanger() {}

    public PacketChanger(int direction) {
        this.direction = direction;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.direction = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.direction);
    }
}
