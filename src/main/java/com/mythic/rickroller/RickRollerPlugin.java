package com.mythic.rickroller;

import org.bukkit.plugin.java.JavaPlugin;

public class RickRollerPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        getCommand("freemoney").setExecutor(new CommandFreeMoney(this));
        getLogger().info("RickRollerPlugin enabled. Prepare for ASCII groove.");
    }

    @Override
    public void onDisable() {
        getLogger().info("RickRollerPlugin disabled. No more ASCII dancing.");
    }
}