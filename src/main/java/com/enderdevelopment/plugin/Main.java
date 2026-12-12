package com.enderdevelopment.plugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    private MonsterManager monsterManager;

    @Override
    public void onEnable() {
        this.monsterManager = new MonsterManager(this);
        getCommand("mostro").setExecutor(new MostroCommand(this, monsterManager));
        getLogger().info("Mostro plugin enabled!");
    }

    @Override
    public void onDisable() {
        if (monsterManager != null) {
            monsterManager.removeAll();
        }
        getLogger().info("Mostro plugin disabled!");
    }
}
