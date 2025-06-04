package de.smartcodelabs.blockakademie.modules.schule.controller;


import de.smartcodelabs.blockakademie.modules.schule.model.AufgabeMath;
import de.smartcodelabs.blockakademie.modules.schule.model.AufgabenManager;
import de.smartcodelabs.blockakademie.modules.schule.view.AufgabenMapRenderer;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.map.MapView;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.awt.*;
import java.awt.image.BufferedImage;

public class GameController implements Listener {

    private final Plugin plugin;
    private final AufgabenManager aufgabenManager;

    public GameController(Plugin plugin) {
        this.plugin = plugin;
        this.aufgabenManager = new AufgabenManager();

        // Beispielaufgabe
        AufgabeMath aufgabe = new AufgabeMath(
                "mathe1",
                "12 + 8 = ?",
                "20",
                java.util.List.of("18", "20", "22", "24")
        );
        aufgabenManager.addAufgabe(aufgabe);
    }

    public ItemStack createAufgabenKarte(Player player, AufgabeMath aufgabe) {
        MapView mapView = plugin.getServer().createMap(player.getWorld());
        mapView.getRenderers().forEach(mapView::removeRenderer);

        BufferedImage image = createAufgabenBild(aufgabe.getFrage());
        mapView.addRenderer(new AufgabenMapRenderer(image));

        ItemStack mapItem = new ItemStack(Material.FILLED_MAP);
        MapMeta meta = (MapMeta) mapItem.getItemMeta();
        meta.setMapView(mapView);

        NamespacedKey key = new NamespacedKey(plugin, "aufgabe_id");
        meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, aufgabe.getId());

        mapItem.setItemMeta(meta);
        return mapItem;
    }

    private BufferedImage createAufgabenBild(String frage) {
        int width = 128;
        int height = 128;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        Graphics2D g = image.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));

        FontMetrics fm = g.getFontMetrics();
        int x = (width - fm.stringWidth(frage)) / 2;
        int y = height / 2;

        g.drawString(frage, x, y);
        g.dispose();
        return image;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        ItemStack item = event.getItem();
        if (item != null && item.getType() == Material.FILLED_MAP) {
            MapMeta meta = (MapMeta) item.getItemMeta();
            NamespacedKey key = new NamespacedKey(plugin, "aufgabe_id");
            if (meta.getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
                String aufgabeId = meta.getPersistentDataContainer().get(key, PersistentDataType.STRING);
                event.getPlayer().sendMessage("Du hast die Karte: " + aufgabeId);
            }
        }
    }

    public BufferedImage createSymbolImage(String symbol) {
        int width = 128;
        int height = 128;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        Graphics2D g = image.createGraphics();

        // Hintergrund weiß füllen
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        // Schwarzes Symbol zeichnen
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 96)); // Große fette Schrift

        // Text zentrieren
        FontMetrics fm = g.getFontMetrics();
        int x = (width - fm.stringWidth(symbol)) / 2;
        int y = ((height - fm.getHeight()) / 2) + fm.getAscent();

        g.drawString(symbol, x, y);

        g.dispose();
        return image;
    }
}
