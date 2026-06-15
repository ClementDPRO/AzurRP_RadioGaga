package com.clemdefrance.command;

import com.clemdefrance.voice.Speak;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Answer extends CommandBase {
    public static final Map<UUID, UUID> appelsEnAttente = new HashMap<>();

    public static final Map<UUID, UUID> appelsActifs = new HashMap<>();

    @Override
    public String getName() {
        return "answer";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/answer";
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
        EntityPlayerMP receiver = server.getPlayerList().getPlayerByUsername(sender.getName());
        if (receiver == null) return;

        if (args.length != 0) {
            sender.sendMessage(new TextComponentString("§cPlease use /answer with no arguments."));
            return;
        }

        if (appelsEnAttente.containsKey(receiver.getUniqueID())) {
            UUID callerUUID = appelsEnAttente.remove(receiver.getUniqueID()); // On récupère et retire l'appel en attente

            Speak.connectPlayer(receiver.getUniqueID(), callerUUID);

            appelsActifs.put(receiver.getUniqueID(), callerUUID);
            appelsActifs.put(callerUUID, receiver.getUniqueID());

            receiver.sendMessage(new TextComponentString("§aCall established!"));
            EntityPlayerMP caller = server.getPlayerList().getPlayerByUUID(callerUUID);
            if (caller != null) {
                caller.sendMessage(new TextComponentString("§a" + receiver.getName() + " accepted your call."));
            }
        } else {
            receiver.sendMessage(new TextComponentString("§cNobody is calling you."));
        }
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}