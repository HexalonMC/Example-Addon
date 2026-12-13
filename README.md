# Hexalon Addon Template

A small, standalone Paper plugin that demonstrates extending Hexalon. It comes with:

- A Discord `/serverinfo` command that reports the Minecraft server version and player count.
- An in-game `/say <message>` command that broadcasts an official-looking message to the entire server.
- An in-game `/discordannounce <message>` command that sends a message to a configured Discord channel.

Hexalon remains the bridge; this addon is an example of a server-specific integration layered on top.

## Requirements

- Java 25
- The included Gradle wrapper
- Paper 26.2 or newer
- Hexalon installed on the server (because of what this example addon comes with, Hexalon is required)

## Build

Set `hexalonApiVersion` in `gradle.properties` to a published Hexalon API version available from the
[Hexalon Maven repository](https://gamingto12.me/maven), then build:

```sh
./gradlew build
```

The jar is written to `build/libs/hexalon-addon-template.jar`. Put it in the server's `plugins/` directory
alongside Hexalon.

## Configure the channel

The `/discordannounce` command sends to the named channel `announcements`. Add an ID for that channel to
Hexalon's `plugins/Hexalon/config.yml`:

```yaml
discord:
  channels:
    chat-id: "your-chat-channel-id"
    announcements-id: "your-announcements-channel-id"
```

Restart the server or reload Hexalon after changing its configuration.

## Make this your own addon

Copy this directory into a new repository, then update:

- `rootProject.name` in `settings.gradle.kts`
- `name`, `main`, and command/permission names in `src/main/resources/paper-plugin.yml`
- The Java package and class names under `src/main/java`
- `hexalonApiVersion` in `gradle.properties` to the latest published API version

The template declares Hexalon as a required plugin, so its public API is available at runtime. Hexalon
automatically removes registered slash commands when the addon is disabled.

This directory is a copyable starter, not a GitHub template repository by itself. To publish it as one, put
its contents in a separate repository and enable **Template repository** under that repository's
**Settings → General**.

See the [Discord API guide](../../docs/api/discord.md) for more integration examples.
