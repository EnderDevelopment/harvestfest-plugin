package com.enderdevelopment.plugin;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {
    private FoodManager foodManager;

    @Override
    public void onEnable() {
        foodManager = new FoodManager(this);
        FoodCommand foodCommand = new FoodCommand(foodManager);
        PluginCommand cmd = getCommand("food");
        if (cmd != null) {
            cmd.setExecutor(foodCommand);
        }
        getLogger().info("Registered " + FoodRegistry.size() + " custom foods.");
    }

    @Override
    public void onDisable() {
        getLogger().info("Custom foods plugin disabled.");
    }

    public FoodManager getFoodManager() {
        return foodManager;
    }
}
