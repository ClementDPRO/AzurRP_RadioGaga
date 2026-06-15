package com.clemdefrance.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;

public class Call extends CommandBase {
    @Override
    public String getName() {
        return "call";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/call <player>";
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
        if (args.length != 1) {
            sender.sendMessage(new TextComponentString("Usage: " + getUsage(sender)));
            return;
        }

        EntityPlayerMP caller = server.getPlayerList().getPlayerByUsername(sender.getName());
        EntityPlayerMP target = server.getPlayerList().getPlayerByUsername(args[0]); // Correction : On prend args[0] !

        if (caller == null) return;

        if (target == null) {
            sender.sendMessage(new TextComponentString("§cPlayer not found."));
            return;
        }

        if (target.equals(caller)) {
            sender.sendMessage(new TextComponentString("§cYou cannot call yourself!"));
            return;
        }

        if (Answer.appelsActifs.containsKey(caller.getUniqueID()) || Answer.appelsEnAttente.containsValue(caller.getUniqueID())) {
            sender.sendMessage(new TextComponentString("§cYou are already in a call or waiting for a response."));
            return;
        }

        if (Answer.appelsActifs.containsKey(target.getUniqueID()) || Answer.appelsEnAttente.containsKey(target.getUniqueID())) {
            sender.sendMessage(new TextComponentString("§cThis player is already busy."));
            return;
        }

        Answer.appelsEnAttente.put(target.getUniqueID(), caller.getUniqueID());

        sender.sendMessage(new TextComponentString("§aCalling " + target.getName() + "..."));
        target.sendMessage(new TextComponentString("§a" + caller.getName() + " is calling you! Type /answer to respond."));
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}