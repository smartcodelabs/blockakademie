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

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.InputStream;

public class ImageCardCommand implements CommandExecutor {

    private final Plugin plugin;

    public ImageCardCommand(Plugin plugin) {
        this.plugin = plugin;
    }

    private BufferedImage scaleImage(BufferedImage originalImage) {
        int targetWidth = 128;
        int targetHeight = 128;

        BufferedImage scaledImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = scaledImage.createGraphics();

        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.drawImage(originalImage, 0, 0, targetWidth, targetHeight, null);
        g2d.dispose();

        return scaledImage;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Nur Spieler können diesen Befehl verwenden.");
            return true;
        }

        Player player = (Player) sender;

        if (args.length != 1) {
            player.sendMessage("/imagecard <Dateiname ohne Endung>");
            return true;
        }

        String fileName = args[0];

        try {
            InputStream stream = plugin.getResource("aufgaben/math/" + fileName + ".png");
            if (stream == null) {
                player.sendMessage("Bild nicht gefunden: " + fileName);
                return true;
            }

            BufferedImage image = ImageIO.read(stream);

            // Wenn das Bild nicht 128x128 ist, skalieren
            if (image.getWidth() != 128 || image.getHeight() != 128) {
                image = scaleImage(image);
            }

            MapView mapView = Bukkit.createMap(player.getWorld());
            mapView.getRenderers().forEach(mapView::removeRenderer);
            mapView.addRenderer(new AufgabenMapRenderer(image));

            ItemStack mapItem = new ItemStack(Material.FILLED_MAP);
            MapMeta meta = (MapMeta) mapItem.getItemMeta();
            meta.setMapView(mapView);

            NamespacedKey key = new NamespacedKey(plugin, "image_name");
            NamespacedKey key2 = new NamespacedKey(plugin, "card_id");
            meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, fileName);
            meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, "1");


            mapItem.setItemMeta(meta);

            player.getInventory().addItem(mapItem);
            player.sendMessage("Du hast eine Karte mit dem Bild: " + fileName + " erhalten.");

        } catch (Exception e) {
            player.sendMessage("Fehler beim Laden des Bildes.");
            e.printStackTrace();
        }

        return true;
    }
}
