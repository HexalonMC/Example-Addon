package com.example.hexalonaddon;

import java.util.Objects;

import me.gamingto12.api.HexalonApi;
import org.bukkit.plugin.java.JavaPlugin;

public final class HexalonAddon extends JavaPlugin
{
    @Override
    public void onEnable()
    {
        if (!HexalonApi.isAvailable())
        {
            throw new IllegalStateException("Hexalon must be enabled before this addon.");
        }

        HexalonApi api = HexalonApi.get();
        api.commands().register(this, new ServerInfoCommand(this));
        Objects.requireNonNull(getCommand("discordannounce"),
                "discordannounce must be declared in plugin.yml")
                .setExecutor(new DiscordAnnounceCommand(this, api));

        getLogger().info("Hexalon addon example enabled.");
    }
}
