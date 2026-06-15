package com.clemdefrance.voice;

import de.maxhenkel.voicechat.api.Group;
import de.maxhenkel.voicechat.api.VoicechatConnection;
import de.maxhenkel.voicechat.api.VoicechatServerApi;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fml.common.FMLCommonHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class Radiocall {

    public static VoicechatServerApi serverApi;
    private static final ConcurrentHashMap<UUID, Group> groupesActifs = Speak.getGroupesActifs();

    public static List<UUID> muted = new ArrayList<>();

    public static void setServerApi(VoicechatServerApi api) {
        serverApi = api;
    }


    private static Group getGroupByName(VoicechatServerApi serverApi, String groupName) {
        if (serverApi.getGroups() != null) {
            for (Group group : serverApi.getGroups()) {
                if (group.getName().equalsIgnoreCase(groupName)) {
                    return group;
                }
            }
        }
        return null;
    }


    public static void connect(UUID joueur, int ID) {
        EntityPlayerMP playerMP = FMLCommonHandler.instance().getMinecraftServerInstance().getPlayerList().getPlayerByUUID(joueur);
        if (playerMP == null) return;

        playerMP.sendMessage(new TextComponentString(TextFormatting.YELLOW + "[Radio] connection..."));
        if (serverApi == null) {
            System.out.println("[RADIO GAGA] [ERROR] Server API isn't init and it return null!");
            return;
        }

        VoicechatConnection conn = serverApi.getConnectionOf(joueur);
        if (conn == null) {
            System.out.println("[RADIO GAGA] [ERROR] connection with player isn't init and return null!");
            return;
        }


        String name = "Radio-" + ID;

        Group existingGroup = getGroupByName(serverApi, name);

        if (existingGroup != null) {
            conn.setGroup(existingGroup);
            System.out.println("Player " + playerMP.getName() + " with ip: " + playerMP.getPlayerIP() + " join radio channel: " + name);
            Speak.setGroupesActifs(joueur, existingGroup);
        } else {
            Group newGroup = serverApi.groupBuilder()
                    .setName(name)
                    .setPassword(UUID.randomUUID().toString())
                    .setPersistent(false)
                    .build();

            conn.setGroup(newGroup);
            System.out.println("Player " + playerMP.getName() + " with ip: " + playerMP.getPlayerIP() + " join radio channel: " + name + " (channel created)");
            Speak.setGroupesActifs(joueur, newGroup);
        }

        playerMP.sendMessage(new TextComponentString(TextFormatting.YELLOW + "[Radio] player connect!"));

    }

    public static void disconnectRadioPlayer(UUID joueur) {
        EntityPlayerMP playerMP = FMLCommonHandler.instance().getMinecraftServerInstance().getPlayerList().getPlayerByUUID(joueur);
        if (playerMP == null) return;

        playerMP.sendMessage(new TextComponentString(TextFormatting.YELLOW + "[Radio] Disconnection..."));


        if (serverApi == null) return;

        VoicechatConnection conn = serverApi.getConnectionOf(joueur);
        if (conn != null) {
            conn.setGroup(null);
        }

        groupesActifs.remove(joueur);
        System.out.println("[RADIO GAGA] Le joueur " + joueur + " a quitté sa fréquence radio.");
        playerMP.sendMessage(new TextComponentString(TextFormatting.YELLOW + "[Radio] Disconnect..."));

    }

}