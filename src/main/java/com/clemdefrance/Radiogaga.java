package com.clemdefrance;

import com.clemdefrance.item.Radio;
import com.clemdefrance.proxy.CommonProxy;
import com.clemdefrance.tab.CreativeTab;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod(modid = Radiogaga.MODID, name = Radiogaga.NAME, version = Radiogaga.version, dependencies = "required-after:voicechat")
public class Radiogaga {
    public static final String MODID = "radiogaga";
    public static final String NAME = "Radio Ga Ga";
    public static final String version = "1.0.1";

    public static final CreativeTab RADIO_TAB = new CreativeTab();
    public static Item radio = new Radio();

    @SidedProxy(clientSide = "com.clemdefrance.proxy.ClientProxy", serverSide = "com.clemdefrance.proxy.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        MinecraftForge.EVENT_BUS.register(this);
        proxy.preInit(e);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent e) {
        proxy.init(e);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent e) {
        proxy.postInit(e);
    }

    @Mod.EventHandler
    public void onServerStarting(FMLServerStartingEvent e) {
        proxy.onServerStarting(e);
    }

    @SubscribeEvent
    public void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(radio);
    }

    @SubscribeEvent
    public void registerModels(ModelRegistryEvent event) {
        proxy.registerItemRenderer(radio, 0, "inventory");
    }
}