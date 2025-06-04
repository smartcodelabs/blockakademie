package de.smartcodelabs.blockakademie.modules.tierheim;

import net.citizensnpcs.api.event.NPCClickEvent;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Listener class for handling NPC teleportation.
 */
public class TeleportNpc implements Listener {

    private final JavaPlugin plugin;
    private Economy economy;

    public TeleportNpc(JavaPlugin plugin) {
        this.plugin = plugin;
        plugin.getLogger().info("TeleportNpc Listener registriert.");
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
        if (plugin.getServer().getPluginManager().getPlugin("Vault") == null) {
            plugin.getLogger().severe("Vault not found!");
            return;
        }else plugin.getLogger().severe("Vault found!");

        plugin.getServer().getMessenger().registerOutgoingPluginChannel(plugin, "BungeeCord");

        var registration = plugin.getServer().getServicesManager().getRegistration(Economy.class);
        if (registration != null) {
            economy = registration.getProvider();
            plugin.getLogger().severe("Economy service found!");

        } else {
            plugin.getLogger().severe("Economy service not found!");
            plugin.getServer().getPluginManager().disablePlugin(plugin);
        }
    }

    @EventHandler
    public void onNpcClick(NPCClickEvent event) {
        Player player = event.getClicker();
        plugin.getLogger().info("Clicked on NPC: " + event.getNPC().getName());
        if (event.getNPC().getName().equalsIgnoreCase("Tierpark")) {
            double cost = 50.0;

            if (economy.getBalance(player) >= cost) {
                economy.withdrawPlayer(player, cost);
                Location loc = new Location(Bukkit.getWorld("Tierpark"), 10, -44, 80);
                player.teleport(loc);
                player.sendMessage("§aDu wurdest für §650§a$ teleportiert.");
            } else {
                player.sendMessage("§cDu hast nicht genug Geld.");
            }
        }
    }


    @EventHandler
    public void onNpcRightClick(NPCRightClickEvent event) {
        Player player = event.getClicker();
        plugin.getLogger().info("Right clicked on NPC: " + event.getNPC().getName());
        if (event.getNPC().getName().equalsIgnoreCase("Tierpark")) {
            double cost = 50.0;

            if (economy.getBalance(player) >= cost) {
                economy.withdrawPlayer(player, cost);

                Location loc = new Location(Bukkit.getWorld("flatworld"), 10, -44, 80,player.getYaw(),player.getPitch());
                player.teleport(loc);
                player.sendMessage("§aDu wurdest für §650§a$ teleportiert.");
            } else {
                player.sendMessage("§cDu hast nicht genug Geld.");
            }
        }    }
}
