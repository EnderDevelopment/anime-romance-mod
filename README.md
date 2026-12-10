# Anime Romance Plugin — Consensual Romance Companions for Minecraft

Anime Romance is a Paper server plugin that adds a consensual, non-graphic romance system with three adult anime-inspired companions. Players can meet companions, confirm mutual consent, and share a fade-to-black affectionate moment, with the ability to end any scene at any time. The plugin implements a /romance command with subcommands for listing, meeting, consent, intimacy, and help, plus tab completion. All companions are adults, all interactions require explicit consent, and nothing graphic is ever displayed.

## Install

1. Build the plugin with Maven (Java 21 or newer required): run `mvn package` in the project root.
2. Copy the resulting `target/plugin.jar` into your server's `plugins/` folder.
3. Restart the server. The plugin requires Paper 1.21 or newer (api-version 1.21).
4. Confirm in the server log that "AnimeRomance enabled" appears.

## Use

1. Join the server as a player and run `/romance help` to see all available commands.
2. Run `/romance list` to see the three companions: Akari, Mio, and Yuna, with short descriptions.
3. Run `/romance meet <name>` (for example `/romance meet akari`) to be introduced to a companion.
4. Run `/romance consent <name>` to confirm mutual consent with that companion. Consent is required before any romantic interaction.
5. Run `/romance intimacy <name>` to share a private, non-graphic, fade-to-black moment. A follow-up message appears after a short delay.
6. Run `/romance intimacy stop` at any time to end the current scene.
7. Subcommands and companion names support tab completion.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/3d3b2de0-ff3e-49fe-8bd0-30a6f7270348?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=3d3b2de0-ff3e-49fe-8bd0-30a6f7270348
