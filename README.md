# MegaMonster - Minecraft Plugin

MegaMonster is a Minecraft server plugin for Paper 1.21+ that spawns a giant, super fast monster that destroys everything around it. The plugin, named "DISTROYER", is a massively scaled Warden with 300 health and 25 attack damage that continuously breaks all blocks within a 3-block radius as it moves, leaving a trail of destruction behind it — perfect for chaos events, boss fights, or survival challenges on your Minecraft server.

## Install

1. Build the plugin with Maven (Java 21 required):
   ```
   mvn clean package
   ```
2. Copy the resulting `target/plugin.jar` into your server's `plugins/` folder.
3. Restart or reload your Paper server (version 1.21 or newer).
4. The plugin enables automatically; you will see "Mostro plugin enabled!" in the console.

## Use

1. Join your server as a player (the command only works for players, not from the console).
2. Run the command:
   ```
   /mostro
   ```
3. A giant "DISTROYER" Warden spawns about 5 blocks in front of you, in the direction you are looking.
4. Run! The monster is extremely fast, deals 25 damage per hit, and destroys all blocks around it every half second (except bedrock, air, and barrier blocks).
5. There is no limit on how many monsters you can spawn — use it responsibly.
6. Monsters are automatically removed when the plugin is disabled or the server shuts down cleanly.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/d19df0b8-c631-4b13-a7dc-e89073a76a8d?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=d19df0b8-c631-4b13-a7dc-e89073a76a8d
