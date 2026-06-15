package com.clemdefrance.proxy;

import com.clemdefrance.command.Answer;
import com.clemdefrance.command.Call;
import com.clemdefrance.command.StopCall;
import com.clemdefrance.packet.HandlerChanger;
import com.clemdefrance.packet.HandlerRadio;
import com.clemdefrance.packet.PacketChanger;
import com.clemdefrance.packet.PacketRadio;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.event.*;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public class CommonProxy {

    public static SimpleNetworkWrapper network;

    public void preInit(FMLPreInitializationEvent e) {

    }

    public void init(FMLInitializationEvent e) {
        network = NetworkRegistry.INSTANCE.newSimpleChannel("radiochannel");
        network.registerMessage(HandlerChanger.class, PacketChanger.class, 1, Side.SERVER);
        network.registerMessage(HandlerRadio.class, PacketRadio.class, 1, Side.SERVER);
    }

    public void postInit(FMLPostInitializationEvent e) {
    }

    public void onServerStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new Answer());
        event.registerServerCommand(new Call());
        event.registerServerCommand(new StopCall());
    }

    public void registerItemRenderer(Item item, int meta, String id) {}
}
