package com.clemdefrance.voice;

import com.clemdefrance.Radiogaga;
import de.maxhenkel.voicechat.api.ForgeVoicechatPlugin;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.VoicechatServerApi;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.VoicechatServerStartedEvent;


@ForgeVoicechatPlugin
public class ApiInit implements VoicechatPlugin {
    @Override
    public String getPluginId() {
        return Radiogaga.MODID;
    }

    @Override
    public void registerEvents(EventRegistration event) {
        event.registerEvent(VoicechatServerStartedEvent.class, this::onServerStarted);
        System.out.println("[Voice radio] Register event: " + event);
    }

    private void onServerStarted(VoicechatServerStartedEvent event) {
        VoicechatServerApi serverApi = event.getVoicechat();
        Speak.setServerApi(serverApi);
        Radiocall.setServerApi(serverApi);
        System.out.println("[Voice radio] Server API: " + serverApi);

    }
 }
