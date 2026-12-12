package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Warden;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Manages the giant, fast, block-destroying monsters.
 */
public final class MonsterManager {

    private final JavaPlugin plugin;
    private final Set<UUID> monsters = new HashSet<>();

    private static final double SCALE = 3.0;       // Giant size
    private static final double SPEED = 0.9;       // Super fast movement speed
    private static final double MAX_HEALTH = 300.0;
    private static final double ATTACK_DAMAGE = 25.0;
    private static final int DESTROY_RADIUS = 3;   // Blocks destroyed around it
    private static final long DESTROY_PERIOD = 10L; // Ticks between destruction bursts

    public MonsterManager(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Spawns a giant, fast monster at the given location that destroys blocks around it.
     */
    public LivingEntity spawn(Location location) {
        Warden monster = (Warden) location.getWorld().spawnEntity(location, EntityType.WARDEN);
        monster.customName(Component.text("DISTROYER").color(NamedTextColor.DARK_RED));
        monster.setCustomNameVisible(true);

        AttributeInstance scaleAttr = monster.getAttribute(Attribute.SCALE);
        if (scaleAttr != null) {
            scaleAttr.setBaseValue(SCALE);
        }
        AttributeInstance speedAttr = monster.getAttribute(Attribute.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.setBaseValue(SPEED);
        }
        AttributeInstance healthAttr = monster.getAttribute(Attribute.MAX_HEALTH);
        if (healthAttr != null) {
            healthAttr.setBaseValue(MAX_HEALTH);
            monster.setHealth(MAX_HEALTH);
        }
        AttributeInstance attackAttr = monster.getAttribute(Attribute.ATTACK_DAMAGE);
        if (attackAttr != null) {
            attackAttr.setBaseValue(ATTACK_DAMAGE);
        }

        monster.setRemoveWhenFarAway(false);

        monsters.add(monster.getUniqueId());

        startDestructionTask(monster);
        return monster;
    }

    private void startDestructionTask(LivingEntity monster) {
        UUID id = monster.getUniqueId();
        BukkitTask task = plugin.getServer().getScheduler().runTaskTimer(plugin, () -> {
            LivingEntity entity = findMonster(id);
            if (entity == null || !entity.isValid()) {
                monsters.remove(id);
                return;
            }
            destroyAround(entity.getLocation());
        }, DESTROY_PERIOD, DESTROY_PERIOD);
    }

    private void destroyAround(Location center) {
        int r = DESTROY_RADIUS;
        for (int x = -r; x <= r; x++) {
            for (int y = -r; y <= r; y++) {
                for (int z = -r; z <= r; z++) {
                    Material type = center.getWorld()
                            .getBlockAt(center.getBlockX() + x, center.getBlockY() + y, center.getBlockZ() + z)
                            .getType();
                    if (type == Material.BEDROCK || type == Material.AIR || type == Material.VOID_AIR
                            || type == Material.CAVE_AIR || type == Material.BARRIER) {
                        continue;
                    }
                    center.getWorld().getBlockAt(center.getBlockX() + x, center.getBlockY() + y, center.getBlockZ() + z)
                            .breakNaturally(new ItemStack(Material.DIAMOND_PICKAXE));
                }
            }
        }
    }

    private LivingEntity findMonster(UUID id) {
        for (var world : plugin.getServer().getWorlds()) {
            if (world.getEntity(id) instanceof LivingEntity living) {
                return living;
            }
        }
        return null;
    }

    public void removeAll() {
        for (UUID id : monsters) {
            for (var world : plugin.getServer().getWorlds()) {
                var entity = world.getEntity(id);
                if (entity != null) {
                    entity.remove();
                }
            }
        }
        monsters.clear();
        plugin.getServer().getScheduler().cancelTasks(plugin);
    }
}
