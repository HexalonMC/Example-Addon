package com.example.hexalonaddon;

import java.util.Arrays;

import me.gamingto12.api.HexalonApi;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class DiscordAnnounceCommand implements CommandExecutor
{
    private final JavaPlugin plugin;
    private final HexalonApi api;

    public DiscordAnnounceCommand(JavaPlugin plugin, HexalonApi api)
    {
        this.plugin = plugin;
        this.api = api;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args)
    {
        if (args.length == 0)
        {
            return false;
        }

        String message = String.join(" ", args);
        api.channels().send("announcements", message).subscribe(
                ignored -> plugin.getServer().getScheduler().runTask(plugin,
                        () -> sender.sendMessage("Announcement sent to Discord.")),
                error ->
                {
                    plugin.getLogger().warning("Could not send Discord announcement: " + error.getMessage());
                    plugin.getServer().getScheduler().runTask(plugin,
                            () -> sender.sendMessage("Could not send the Discord announcement."));
                });
        return true;
    }
}
