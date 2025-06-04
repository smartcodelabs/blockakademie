package de.smartcodelabs.blockakademie.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;

public class AdminCommand implements CommandExecutor {

    private final Plugin plugin;

    public AdminCommand(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("blockakademie.admin")) {
            sender.sendMessage("§cDazu hast du keine Berechtigung.");
            return true;
        }

        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            sender.sendMessage("§eReloading BlockAkademie...");
            // Plugin unloaden und reloaden
            Bukkit.getScheduler().runTask(plugin, () -> {
                Bukkit.getPluginManager().disablePlugin(plugin);
                Bukkit.getPluginManager().enablePlugin(plugin);
                sender.sendMessage("§aBlockAkademie erfolgreich neu geladen!");
            });
            return true;
        }

        sender.sendMessage("§cBenutzung: /blockakademie reload");
        return true;
    }
}
