package com.example.hexalonaddon.command.minecraft;

import com.example.hexalonaddon.HexalonAddon;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import me.gamingto12.api.HexalonApi;
import me.gamingto12.api.minecraft.command.HexalonCommand;
import me.gamingto12.api.minecraft.command.annotation.CommandParameters;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.apache.commons.lang3.StringUtils;

// This is what gives the command its parameters. This is also required
@CommandParameters(name = "say", description = "Broadcast a message to the entire server", usage = "/<command> <message>")
public final class SayCommand extends HexalonCommand<HexalonAddon>
{
    // This is what builds the command using Mojang's Brigadier system.
    @Override
    public void build(LiteralArgumentBuilder<CommandSourceStack> root)
    {
        // First, we must give the builder a required String argument, in this case, it's "message".
        root.then(argument("message", StringArgumentType.greedyString())
                .executes(executes(ctx ->
                {
                    // Now, we must give the builder something to execute using the required "message" String argument from above.
                    broadcast("<aqua>[Server:<sender>] <message>",
                            // This unparsed Placeholder defines what/who the "sender" is. It could be CONSOLE or it could be you.
                            Placeholder.unparsed("sender", sender(ctx).getName()),
                            // This Placeholder defines what the message is using the required "message" String argument that was already defined above. The extra quotes at the end are needed in order for proper spacing. Sothatmessagesdon'tlooklikethis
                            Placeholder.unparsed("message", StringUtils.join(StringArgumentType.getString(ctx, "message"), " ")));
                })));
    }
}
