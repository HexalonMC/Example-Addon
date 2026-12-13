package com.example.hexalonaddon;

import com.example.hexalonaddon.command.discord.ServerInfoCommand;
import me.gamingto12.api.HexalonApi;
import me.gamingto12.api.minecraft.command.CommandLoader;
import me.gamingto12.api.minecraft.listener.ListenerLoader;
import org.bukkit.plugin.java.JavaPlugin;

public final class HexalonAddon extends JavaPlugin
{
    @Override
    public void onEnable()
    {
        // check if the Hexalon API is available, if not, throw an error.
        if (!HexalonApi.isAvailable())
        {
            throw new IllegalStateException("Hexalon must be enabled before this addon.");
        }

        // fetch the Hexalon API
        HexalonApi api = HexalonApi.get();
        // load the Discord command
        api.commands().register(this, new ServerInfoCommand(this));
        // load all Minecraft commands inside the commands package
        new CommandLoader(this, "com.example.hexalonaddon.command.minecraft").registerOn();
        getSLF4JLogger().info("Loaded {} commands", new CommandLoader(this).getHexalonCommands().size());

        // register all listeners inside the listener package
        new ListenerLoader(this, "com.example.hexalonaddon.listener").loadListeners();
        getSLF4JLogger().info("Loaded {} listeners", new ListenerLoader(this).getHexalonListeners().size());

        getSLF4JLogger().info("Hexalon addon example enabled.");
    }
}
