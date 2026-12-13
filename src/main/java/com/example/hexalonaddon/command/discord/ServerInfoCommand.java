package com.example.hexalonaddon.command.discord;

import discord4j.core.event.domain.interaction.ChatInputInteractionEvent;
import me.gamingto12.api.command.SlashCommand;
import org.bukkit.Server;
import org.bukkit.plugin.java.JavaPlugin;
import reactor.core.publisher.Mono;

public final class ServerInfoCommand implements SlashCommand
{
    private final JavaPlugin plugin;

    public ServerInfoCommand(JavaPlugin plugin)
    {
        this.plugin = plugin;
    }

    @Override
    public String name()
    {
        return "serverinfo";
    }

    @Override
    public String description()
    {
        return "Show the Minecraft server version and player count.";
    }

    @Override
    public Mono<Void> execute(ChatInputInteractionEvent event)
    {
        Server server = plugin.getServer();
        String reply = "**" + server.getName() + "**\n"
                + "Version: `" + server.getBukkitVersion() + "`\n"
                + "Players: **" + server.getOnlinePlayers().size() + "/" + server.getMaxPlayers() + "**";
        return event.reply(reply);
    }
}
