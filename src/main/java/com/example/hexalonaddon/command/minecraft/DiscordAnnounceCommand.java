package com.example.hexalonaddon.command.minecraft;

import com.example.hexalonaddon.HexalonAddon;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import me.gamingto12.api.HexalonApi;
import me.gamingto12.api.minecraft.command.HexalonCommand;
import me.gamingto12.api.minecraft.command.annotation.CommandParameters;

@CommandParameters(name = "discordannounce", description = "Announce a message to a configured Discord channel", usage = "/<command> <message>")
public final class DiscordAnnounceCommand extends HexalonCommand<HexalonAddon>
{
    private final HexalonApi api = HexalonApi.get();

    @Override
    public void build(LiteralArgumentBuilder<CommandSourceStack> root)
    {
        root.then(argument("message", StringArgumentType.greedyString()))
                .executes(executes(ctx ->
                {
                    final String message = String.join(" ", StringArgumentType.getString(ctx, "message"));
                    api.channels().send("announcements", message).subscribe(
                            ignored -> plugin.getServer().getScheduler().runTask(plugin,
                                    () -> msg(sender(ctx), "<gray>Announcement sent to Discord.")),
                            error ->
                            {
                                plugin.getSLF4JLogger().warn("Could not send Discord announcement: {}", error.getMessage());
                                plugin.getServer().getScheduler().runTask(plugin,
                                        () -> msg(sender(ctx), "<red>Could not send the Discord announcement."));
                            });
                }));
    }
}
