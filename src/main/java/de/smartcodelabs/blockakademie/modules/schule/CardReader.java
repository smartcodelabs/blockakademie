package de.smartcodelabs.blockakademie.modules.schule;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.UUID;

/**
 * Handles assigning and reading server-side-only values for cards.
 */
public class CardReader {

    private final JavaPlugin plugin;
    private final NamespacedKey key;
    private final HashMap<UUID, Integer> cardValues = new HashMap<>();

    public CardReader(JavaPlugin plugin) {
        this.plugin = plugin;
        this.key = new NamespacedKey(plugin, "card_id");
    }

    /**
     * Assigns a value to the card in the player's hand.
     */
    public void assignCardValue(Player player, int value) {
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item == null || item.getType().isAir()) {
            player.sendMessage("§cDu hältst keine gültige Karte.");
            return;
        }

        // Generate a new UUID for this card
        UUID cardId = UUID.randomUUID();

        // Store ID inside the ItemStack
        item.getItemMeta().getPersistentDataContainer().set(key, PersistentDataType.STRING, cardId.toString());
        item.setItemMeta(item.getItemMeta()); // Save meta back to item

        // Map cardId to value serverside
        cardValues.put(cardId, value);

        player.sendMessage("§aKarte erfolgreich mit Wert §e" + value + "§a versehen.");
    }

    /**
     * Gets the value of the card the player is holding.
     */
    public Integer getCardValue(Player player) {
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item == null || item.getType().isAir()) {
            return null;
        }

        String cardIdStr = item.getItemMeta().getPersistentDataContainer().get(key, PersistentDataType.STRING);
        if (cardIdStr == null) {
            return null;
        }

        UUID cardId = UUID.fromString(cardIdStr);
        return cardValues.get(cardId);
    }

    /**
     * Optional: remove value
     */
    public void removeCardValue(Player player) {
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item == null || item.getType().isAir()) {
            return;
        }

        String cardIdStr = item.getItemMeta().getPersistentDataContainer().get(key, PersistentDataType.STRING);
        if (cardIdStr != null) {
            UUID cardId = UUID.fromString(cardIdStr);
            cardValues.remove(cardId);
        }
    }
}
