package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public final class FoodCommand implements CommandExecutor {
    private final FoodManager manager;

    public FoodCommand(FoodManager manager) {
        this.manager = manager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            List<FoodDefinition> all = FoodRegistry.all();
            sender.sendMessage(Component.text("Custom foods (" + all.size() + "):")
                    .color(NamedTextColor.GOLD));
            StringBuilder line = new StringBuilder();
            for (FoodDefinition def : all) {
                String entry = def.id() + " ";
                if (line.length() + entry.length() > 60) {
                    sender.sendMessage(Component.text(line.toString().trim()).color(NamedTextColor.YELLOW));
                    line = new StringBuilder();
                }
                line.append(entry);
            }
            if (line.length() > 0) {
                sender.sendMessage(Component.text(line.toString().trim()).color(NamedTextColor.YELLOW));
            }
            sender.sendMessage(Component.text("Use /food <id> [amount] to get one.").color(NamedTextColor.GRAY));
            return true;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can receive food items.").color(NamedTextColor.RED));
            return true;
        }

        FoodDefinition def = FoodRegistry.get(args[0]);
        if (def == null) {
            player.sendMessage(Component.text("Unknown food: " + args[0]).color(NamedTextColor.RED));
            return true;
        }

        int amount = 1;
        if (args.length >= 2) {
            try {
                amount = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                player.sendMessage(Component.text("Amount must be a number.").color(NamedTextColor.RED));
                return true;
            }
            if (amount < 1 || amount > 64) {
                player.sendMessage(Component.text("Amount must be between 1 and 64.").color(NamedTextColor.RED));
                return true;
            }
        }

        ItemStack item = manager.createItem(def);
        item.setAmount(amount);
        player.getInventory().addItem(item);
        player.sendMessage(Component.text("Gave you " + amount + "x " + def.displayName())
                .color(NamedTextColor.GREEN));
        return true;
    }
}
