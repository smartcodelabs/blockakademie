package de.smartcodelabs.blockakademie.modules.schule.view;

import org.bukkit.entity.Player;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapView;

import java.awt.*;
import java.awt.image.BufferedImage;

public class AufgabenMapRenderer extends MapRenderer {

    private final BufferedImage bild;

    public AufgabenMapRenderer(BufferedImage bild) {
        this.bild = bild;
    }

    @Override
    public void render(MapView view, MapCanvas canvas, Player player) {
        canvas.drawImage(0, 0, bild);
    }
}
