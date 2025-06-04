package de.smartcodelabs.blockakademie.modules.schule;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CardCommand implements CommandExecutor {

    private final CardReader cardReader;

    public CardCommand(CardReader cardReader) {
        this.cardReader = cardReader;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cNur Spieler können diesen Befehl benutzen.");
            return true;
        }

        if (command.getName().equalsIgnoreCase("setcardvalue")) {
            if (args.length != 1) {
                player.sendMessage("§cBitte gib einen Wert an. Beispiel: /setcardvalue 100");
                return true;
            }

            int value;
            try {
                value = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                player.sendMessage("§cUngültige Zahl.");
                return true;
            }

            cardReader.assignCardValue(player, value);
            return true;
        }

        if (command.getName().equalsIgnoreCase("getcardvalue")) {
            Integer cardValue = cardReader.getCardValue(player);
            if (cardValue != null) {
                player.sendMessage("§aDeine Karte hat den Wert: §e" + cardValue);
            } else {
                player.sendMessage("§cKeine gültige Karte in der Hand.");
            }
            return true;
        }

        return false;
    }
}
