package de.smartcodelabs.blockakademie.modules.schule.controller;

import de.smartcodelabs.blockakademie.modules.schule.view.AufgabenMapRenderer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.map.MapView;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.awt.image.BufferedImage;

public class TestCardCommand implements CommandExecutor {

    private final Plugin plugin;

    public TestCardCommand(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Nur Spieler können diesen Befehl verwenden.");
            return true;
        }

        Player player = (Player) sender;

        if (args.length != 1) {
            player.sendMessage("/testcard <Symbol oder Zahl>");
            return true;
        }

        String symbol = args[0];

        // Karte erstellen
        BufferedImage image = createSymbolImage(symbol);

        MapView mapView = Bukkit.createMap(player.getWorld());
        mapView.getRenderers().forEach(mapView::removeRenderer);
        mapView.addRenderer(new AufgabenMapRenderer(image));

        ItemStack mapItem = new ItemStack(Material.FILLED_MAP);
        MapMeta meta = (MapMeta) mapItem.getItemMeta();
        meta.setMapView(mapView);

        // Symbol als NBT-Daten speichern
        NamespacedKey key = new NamespacedKey(plugin, "symbol");
        meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, symbol);

        mapItem.setItemMeta(meta);

        // Dem Spieler die Karte geben
        player.getInventory().addItem(mapItem);
        player.sendMessage("Du hast eine Karte mit Symbol: " + symbol + " erhalten.");

        return true;
    }

    private BufferedImage createSymbolImage(String symbol) {
        int width = 128;
        int height = 128;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        var g = image.createGraphics();
        g.setColor(java.awt.Color.WHITE);
        g.fillRect(0, 0, width, height);

        g.setColor(java.awt.Color.BLACK);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 96));

        var fm = g.getFontMetrics();
        int x = (width - fm.stringWidth(symbol)) / 2;
        int y = ((height - fm.getHeight()) / 2) + fm.getAscent();

        g.drawString(symbol, x, y);
        g.dispose();

        return image;
    }
}
