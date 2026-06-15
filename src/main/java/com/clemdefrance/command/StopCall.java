package com.clemdefrance.command;

import com.clemdefrance.voice.Speak;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;

import java.util.UUID;

public class StopCall extends CommandBase {
    @Override
    public String getName() {
        return "stopcall";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/stopcall";
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
        EntityPlayerMP player = server.getPlayerList().getPlayerByUsername(sender.getName());
        if (player == null) return;

        UUID playerUUID = player.getUniqueID();

        if (Answer.appelsActifs.containsKey(playerUUID)) {
            UUID targetUUID = Answer.appelsActifs.remove(playerUUID);
            Answer.appelsActifs.remove(targetUUID);
            Speak.disconnectPlayer(playerUUID, targetUUID);

            player.sendMessage(new TextComponentString("§cCall ended."));
            EntityPlayerMP target = server.getPlayerList().getPlayerByUUID(targetUUID);
            if (target != null) {
                target.sendMessage(new TextComponentString("§cThe other player ended the call."));
            }
        }
        else if (Answer.appelsEnAttente.containsValue(playerUUID)) {
            Answer.appelsEnAttente.entrySet().removeIf(entry -> {
                if (entry.getValue().equals(playerUUID)) {
                    EntityPlayerMP target = server.getPlayerList().getPlayerByUUID(entry.getKey());
                    if (target != null) {
                        target.sendMessage(new TextComponentString("§cIncoming call canceled."));
                    }
                    return true;
                }
                return false;
            });
            player.sendMessage(new TextComponentString("§cCall canceled."));
        }
        else {
            player.sendMessage(new TextComponentString("§cYou are not in a call."));
        }
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}