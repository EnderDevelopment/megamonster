package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Handles the /mostro command: spawns a giant, fast, destructive monster.
 */
public final class MostroCommand implements CommandExecutor {

    private final Main plugin;
    private final MonsterManager monsterManager;

    public MostroCommand(Main plugin, MonsterManager monsterManager) {
        this.plugin = plugin;
        this.monsterManager = monsterManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command.").color(NamedTextColor.RED));
            return true;
        }

        monsterManager.spawn(player.getLocation().add(player.getLocation().getDirection().normalize().multiply(5)));
        player.sendMessage(Component.text("THE DESTROYER HAS AWAKENED! RUN!").color(NamedTextColor.DARK_RED));
        plugin.getLogger().info("A monster was spawned by " + player.getName());
        return true;
    }
}
