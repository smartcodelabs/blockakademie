package de.smartcodelabs.blockakademie.config;

import org.bukkit.plugin.java.JavaPlugin;

public class ConfigManager {

    private final JavaPlugin plugin;

    public ConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;
        plugin.saveDefaultConfig(); // Falls noch keine Config vorhanden ist, wird sie erstellt
    }

    public boolean isTeleportNpcEnabled() {
        return plugin.getConfig().getBoolean("modules.teleportnpc.enabled", true);
    }

    public boolean isCardReaderEnabled() {
        return plugin.getConfig().getBoolean("modules.cardreader.enabled", true);
    }

    public void reloadConfig() {
        plugin.reloadConfig();
    }
}
