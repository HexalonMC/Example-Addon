package com.example.hexalonaddon;

import me.gamingto12.api.HexalonApi;
import me.gamingto12.api.minecraft.command.CommandLoader;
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
        new CommandLoader(this, "com.example.hexalonaddon").registerOn();

        getLogger().info("Hexalon addon example enabled.");
    }
}
