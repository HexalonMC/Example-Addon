package com.example.hexalonaddon.listener;

import com.example.hexalonaddon.HexalonAddon;
import me.gamingto12.api.minecraft.listener.HexalonListener;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;

public class ExampleListener extends HexalonListener<HexalonAddon>
{
    // This is a typical Bukkit/Paper Listener class. Refer to Hexalon documentation about how HexalonListeners work.

    @EventHandler
    public void onJoin(PlayerJoinEvent event)
    {
        final Player player = event.getPlayer();
        event.joinMessage(mmDeserialize("<dark_gray>[<green>+</green>] <yellow><player> has joined the game",
                Placeholder.unparsed("player", player.getName())));
    }
}
