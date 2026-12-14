package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Random;

/**
 * Builds the custom food items, stores their nutrition data in the item's
 * PersistentDataContainer and applies nutrition, saturation and effects
 * when the player eats them.
 */
public final class FoodManager implements Listener {
    private final Main plugin;
    private final NamespacedKey idKey;
    private final NamespacedKey nutritionKey;
    private final NamespacedKey saturationKey;
    private final Random random = new Random();

    public FoodManager(Main plugin) {
        this.plugin = plugin;
        this.idKey = new NamespacedKey(plugin, "food_id");
        this.nutritionKey = new NamespacedKey(plugin, "food_nutrition");
        this.saturationKey = new NamespacedKey(plugin, "food_saturation");
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    public NamespacedKey idKey() {
        return idKey;
    }

    public ItemStack createItem(FoodDefinition def) {
        ItemStack item = new ItemStack(def.material());
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }
        meta.displayName(Component.text(def.displayName()).color(NamedTextColor.GOLD));
        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        pdc.set(idKey, PersistentDataType.STRING, def.id());
        pdc.set(nutritionKey, PersistentDataType.INTEGER, def.nutrition());
        pdc.set(saturationKey, PersistentDataType.FLOAT, def.saturation());
        item.setItemMeta(meta);
        return item;
    }

    public boolean isCustomFood(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return false;
        }
        return item.getItemMeta().getPersistentDataContainer().has(idKey, PersistentDataType.STRING);
    }

    public FoodDefinition definitionOf(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return null;
        }
        String id = item.getItemMeta().getPersistentDataContainer().get(idKey, PersistentDataType.STRING);
        return id == null ? null : FoodRegistry.get(id);
    }

    public void applyEffects(Player player, FoodDefinition def) {
        int nutrition = Math.min(def.nutrition(), 20);
        player.setFoodLevel(Math.min(player.getFoodLevel() + nutrition, 20));
        float saturation = Math.min(player.getSaturation() + def.saturation() * def.nutrition(), player.getFoodLevel());
        player.setSaturation(saturation);
        applyEffectLine(player, def.effect());
    }

    private void applyEffectLine(Player player, String effect) {
        if (effect == null || effect.equals("-")) {
            return;
        }
        String[] parts = effect.split(":");
        if (parts.length < 4) {
            return;
        }
        PotionEffectType type = PotionEffectType.getByName(parts[0].toUpperCase());
        if (type == null) {
            return;
        }
        int amplifier = Integer.parseInt(parts[1]);
        double chance = Double.parseDouble(parts[2]);
        int duration = Integer.parseInt(parts[3]);
        if (random.nextDouble() <= chance) {
            player.addPotionEffect(new PotionEffect(type, duration, amplifier));
            player.sendMessage(Component.text("You feel a special effect from the food!")
                    .color(NamedTextColor.LIGHT_PURPLE));
        }
    }

    @EventHandler
    public void onConsume(PlayerItemConsumeEvent event) {
        ItemStack item = event.getItem();
        FoodDefinition def = definitionOf(item);
        if (def == null) {
            return;
        }
        // Cancel vanilla behaviour and use our own nutrition values.
        event.setCancelled(true);
        Player player = event.getPlayer();
        player.getInventory().getItemInMainHand().setAmount(item.getAmount() - 1);
        applyEffects(player, def);
        player.playSound(player.getLocation(),
                org.bukkit.Sound.ENTITY_GENERIC_EAT,
                1.0f, 1.0f);
    }
}
