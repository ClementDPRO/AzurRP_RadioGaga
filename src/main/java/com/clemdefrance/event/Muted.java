package com.clemdefrance.event;

import com.clemdefrance.voice.Radiocall;
import de.maxhenkel.voicechat.api.events.MicrophonePacketEvent;

import java.util.UUID;

public class Muted {

    public void onPlayerTransmit(MicrophonePacketEvent event) {
        UUID joueurUUID = event.getSenderConnection().getPlayer().getUuid();

        if(Radiocall.muted.contains(joueurUUID)) {
            event.cancel();
        }
    }
}
