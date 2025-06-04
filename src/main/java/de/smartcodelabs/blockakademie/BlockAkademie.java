package de.smartcodelabs.blockakademie;

import de.smartcodelabs.blockakademie.commands.AdminCommand;
import de.smartcodelabs.blockakademie.config.ConfigManager;
import de.smartcodelabs.blockakademie.modules.schule.CardCommand;
import de.smartcodelabs.blockakademie.modules.schule.CardReader;
import de.smartcodelabs.blockakademie.modules.schule.controller.ImageCardCommand;
import de.smartcodelabs.blockakademie.modules.schule.controller.TestCardCommand;
import de.smartcodelabs.blockakademie.modules.tierheim.TeleportNpc;
import io.papermc.lib.PaperLib;
import org.bukkit.plugin.java.JavaPlugin;

public class BlockAkademie extends JavaPlugin {

  private ConfigManager configManager;
  private CardReader cardReader;

  @Override
  public void onEnable() {
    PaperLib.suggestPaper(this);

    // Config Manager initialisieren
    configManager = new ConfigManager(this);

    if (configManager.isTeleportNpcEnabled()) {
      getLogger().info("TeleportNpc Modul wird geladen...");
      new TeleportNpc(this);
    } else {
      getLogger().info("TeleportNpc Modul ist deaktiviert.");
    }

    if (configManager.isCardReaderEnabled()) {
      getLogger().info("CardReader Modul wird geladen...");
      cardReader = new CardReader(this);
      // Commands registrieren
      getCommand("setcardvalue").setExecutor(new CardCommand(cardReader));
      getCommand("getcardvalue").setExecutor(new CardCommand(cardReader));
    } else {
      getLogger().info("CardReader Modul ist deaktiviert.");
    }


    // Admin Command registrieren
    getCommand("blockakademie").setExecutor(new AdminCommand(this));

    getCommand("testcard").setExecutor(new TestCardCommand(this));
    getCommand("imagecard").setExecutor(new ImageCardCommand(this));

  }


  @Override
  public void onDisable() {
    getLogger().info("BlockAkademie wird heruntergefahren...");
    // Hier kannst du weitere Aufräumarbeiten machen, z.B. HashMaps speichern etc.
  }
}
