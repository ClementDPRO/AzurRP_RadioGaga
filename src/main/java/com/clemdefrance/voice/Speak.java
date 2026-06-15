package com.clemdefrance.voice;

import de.maxhenkel.voicechat.api.*;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class Speak {
    private static VoicechatServerApi serverApi;

    private static final ConcurrentHashMap<UUID, Group> groupesActifs = new ConcurrentHashMap<>();

    public static void setServerApi(VoicechatServerApi api) {
        serverApi = api;
    }

    public static void connectPlayer(UUID joueurA, UUID joueurB) {
        if(serverApi == null) {
            System.out.println("[RADIO GAGA] [ERROR] Server API isn't init and it return null!");
            return;
        }

        VoicechatConnection connA = serverApi.getConnectionOf(joueurA);
        VoicechatConnection connB = serverApi.getConnectionOf(joueurB);

        if(connA == null || connB == null) {
            System.out.println("[RADIO GAGA] [ERROR] connection with players isn't init and return null! \n First Player Connection: " + connA + "\nSecond Player Conecction: " + connB);
            return;
        }

        String uniquename = "Call-" + joueurA.toString().substring(0, 5);

        Group group = serverApi.groupBuilder().setName(uniquename).setPassword(UUID.randomUUID().toString()).setPersistent(false).build();

        connA.setGroup(group);
        connB.setGroup(group);

        groupesActifs.put(joueurA, group);
        groupesActifs.put(joueurB, group);
    }

    public static void disconnectPlayer(UUID joueurA, UUID joueurB) {
        if(serverApi == null) {
            System.out.println("[RADIO GAGA] [ERROR] Server API isn't init and it return null!");
            return;
        }

        VoicechatConnection connA = serverApi.getConnectionOf(joueurA);
        VoicechatConnection connB = serverApi.getConnectionOf(joueurB);

        if (connA != null) connA.setGroup(null);
        if (connB != null) connB.setGroup(null);

        Group g = groupesActifs.remove(joueurA);
        groupesActifs.remove(joueurB);

        if (g != null) {
            serverApi.removeGroup(g.getId());
        }

    }

    public static ConcurrentHashMap<UUID, Group> getGroupesActifs() {
        return groupesActifs;
    }

    public static void setGroupesActifs(UUID uuid, Group group){
        groupesActifs.put(uuid, group);
    }
}
