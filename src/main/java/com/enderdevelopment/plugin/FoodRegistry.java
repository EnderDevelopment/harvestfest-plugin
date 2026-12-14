package com.enderdevelopment.plugin;

import org.bukkit.Material;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Registry of the 100 custom foods added by this plugin.
 * Table format: id, base material, nutrition (half-drumsticks), saturation modifier, eating effect.
 * Effect format: "POTIONEFFECT_NAME:amplifier:probability:durationTicks" or "-" for none.
 */
public final class FoodRegistry {
    private static final Map<String, FoodDefinition> FOODS = new LinkedHashMap<>();

    private static final String[][] TABLE = {
        {"golden_raisin", "GLOW_BERRIES", "3", "0.4", "-"},
        {"honeyed_apple", "APPLE", "6", "0.8", "SPEED:0:1.0:600"},
        {"crystal_berry", "SWEET_BERRIES", "4", "0.6", "REGENERATION:0:0.5:100"},
        {"spiced_loaf", "BREAD", "7", "0.7", "-"},
        {"banana_bread", "BREAD", "7", "0.9", "-"},
        {"cinnamon_roll", "COOKIE", "3", "0.4", "SPEED:0:1.0:300"},
        {"maple_cookie", "COOKIE", "3", "0.5", "-"},
        {"ginger_snap", "COOKIE", "2", "0.4", "JUMP_BOOST:0:1.0:300"},
        {"stuffed_mushroom", "RED_MUSHROOM", "5", "0.6", "-"},
        {"cream_soup", "MUSHROOM_STEW", "7", "0.8", "-"},
        {"tomato_bisque", "BEETROOT_SOUP", "6", "0.9", "-"},
        {"pumpkin_stew", "PUMPKIN_PIE", "8", "0.6", "-"},
        {"corn_cob", "KELP", "3", "0.3", "-"},
        {"buttered_corn", "KELP", "5", "0.6", "-"},
        {"popcorn", "DRIED_KELP", "2", "0.2", "-"},
        {"candied_popcorn", "DRIED_KELP", "3", "0.4", "SPEED:0:1.0:200"},
        {"roasted_potato", "BAKED_POTATO", "6", "0.7", "-"},
        {"loaded_potato", "BAKED_POTATO", "8", "1.0", "-"},
        {"potato_chips", "CARROT", "2", "0.2", "-"},
        {"sweet_potato_fries", "CARROT", "5", "0.5", "-"},
        {"onion_ring", "COOKIE", "4", "0.4", "-"},
        {"garlic_bread", "BREAD", "6", "0.6", "-"},
        {"cheese_wedge", "HONEYCOMB", "5", "0.7", "-"},
        {"cheese_wheel_slice", "HONEYCOMB", "8", "1.0", "-"},
        {"grilled_cheese", "BREAD", "8", "0.9", "-"},
        {"mac_and_cheese", "MUSHROOM_STEW", "9", "0.9", "-"},
        {"cheesecake_slice", "CAKE", "7", "0.8", "-"},
        {"strawberry_cake_slice", "CAKE", "6", "0.7", "-"},
        {"chocolate_cake_slice", "CAKE", "8", "0.8", "-"},
        {"red_velvet_cake_slice", "CAKE", "7", "0.9", "-"},
        {"carrot_cake_slice", "CAKE", "6", "0.8", "-"},
        {"birthday_cake_slice", "CAKE", "9", "1.0", "REGENERATION:1:1.0:200"},
        {"brownie", "COOKIE", "5", "0.6", "REGENERATION:0:0.3:80"},
        {"blondie", "COOKIE", "5", "0.6", "-"},
        {"chocolate_chip_cookie", "COOKIE", "4", "0.5", "-"},
        {"double_choc_cookie", "COOKIE", "5", "0.6", "-"},
        {"oatmeal_cookie", "COOKIE", "3", "0.5", "-"},
        {"snickerdoodle", "COOKIE", "3", "0.4", "-"},
        {"fudge_cube", "SLIME_BALL", "4", "0.5", "-"},
        {"caramel_chew", "SLIME_BALL", "3", "0.4", "-"},
        {"toffee_bar", "SLIME_BALL", "3", "0.5", "-"},
        {"peanut_brittle", "COOKIE", "4", "0.4", "-"},
        {"nougat_bar", "SLIME_BALL", "4", "0.5", "-"},
        {"chocolate_bar", "COOKIE", "4", "0.5", "-"},
        {"dark_chocolate_bar", "COOKIE", "3", "0.4", "-"},
        {"white_chocolate_bar", "COOKIE", "4", "0.4", "-"},
        {"mint_chocolate_bar", "COOKIE", "4", "0.5", "-"},
        {"lollipop", "AMETHYST_SHARD", "2", "0.2", "SPEED:0:1.0:300"},
        {"rock_candy", "AMETHYST_SHARD", "2", "0.3", "-"},
        {"cotton_candy", "WHITE_WOOL", "3", "0.3", "JUMP_BOOST:0:1.0:300"},
        {"gummy_bear", "SLIME_BALL", "2", "0.3", "JUMP_BOOST:0:1.0:200"},
        {"gummy_worm", "SLIME_BALL", "2", "0.2", "-"},
        {"jelly_bean", "SWEET_BERRIES", "1", "0.2", "-"},
        {"cherry_pie_slice", "PUMPKIN_PIE", "6", "0.7", "-"},
        {"apple_pie_slice", "PUMPKIN_PIE", "7", "0.7", "-"},
        {"berry_pie_slice", "PUMPKIN_PIE", "6", "0.8", "-"},
        {"pecan_pie_slice", "PUMPKIN_PIE", "8", "0.9", "-"},
        {"meat_pie_slice", "PUMPKIN_PIE", "9", "1.0", "-"},
        {"shepherds_pie", "MUSHROOM_STEW", "10", "1.0", "-"},
        {"chicken_pot_pie_slice", "PUMPKIN_PIE", "8", "0.9", "-"},
        {"beef_wellington_slice", "COOKED_BEEF", "10", "1.0", "-"},
        {"ham_sandwich", "BREAD", "8", "0.9", "-"},
        {"turkey_sandwich", "BREAD", "9", "0.9", "-"},
        {"club_sandwich", "BREAD", "10", "1.0", "-"},
        {"egg_salad_sandwich", "BREAD", "7", "0.8", "-"},
        {"blt_sandwich", "BREAD", "8", "0.8", "-"},
        {"philly_cheesesteak", "COOKED_BEEF", "9", "0.9", "-"},
        {"hamburger", "BREAD", "9", "1.0", "-"},
        {"cheeseburger", "BREAD", "10", "1.0", "-"},
        {"double_cheeseburger", "BREAD", "12", "1.2", "-"},
        {"hotdog", "BREAD", "6", "0.7", "-"},
        {"chili_hotdog", "BREAD", "7", "0.8", "-"},
        {"corndog", "BREAD", "7", "0.8", "-"},
        {"chicken_wrap", "BREAD", "7", "0.8", "-"},
        {"fish_taco", "COOKED_COD", "6", "0.8", "-"},
        {"beef_taco", "COOKED_BEEF", "7", "0.8", "-"},
        {"burrito", "BREAD", "9", "0.9", "-"},
        {"quesadilla", "BREAD", "7", "0.7", "-"},
        {"nachos", "COOKIE", "6", "0.6", "-"},
        {"chili_bowl", "MUSHROOM_STEW", "8", "0.9", "-"},
        {"ramen_bowl", "MUSHROOM_STEW", "9", "0.9", "-"},
        {"pho_bowl", "MUSHROOM_STEW", "8", "0.8", "-"},
        {"miso_soup", "MUSHROOM_STEW", "6", "0.7", "-"},
        {"fried_rice", "COOKED_RABBIT", "7", "0.8", "-"},
        {"sushi_roll", "COOKED_COD", "6", "0.8", "-"},
        {"salmon_sushi_roll", "COOKED_SALMON", "7", "0.8", "-"},
        {"fried_noodles", "COOKED_RABBIT", "7", "0.7", "-"},
        {"dumplings", "COOKED_RABBIT", "6", "0.7", "-"},
        {"spring_rolls", "COOKED_RABBIT", "5", "0.6", "-"},
        {"teriyaki_chicken", "COOKED_CHICKEN", "9", "0.9", "-"},
        {"honey_glazed_ham", "COOKED_PORKCHOP", "11", "1.1", "REGENERATION:0:1.0:150"},
        {"roast_dinner", "COOKED_MUTTON", "11", "1.1", "-"},
        {"steak_and_eggs", "COOKED_BEEF", "10", "1.1", "-"},
        {"breakfast_platter", "COOKED_BEEF", "12", "1.2", "REGENERATION:0:1.0:200"},
        {"fruit_salad_bowl", "MUSHROOM_STEW", "6", "0.7", "-"},
        {"smoothie", "MUSHROOM_STEW", "5", "0.6", "SPEED:1:1.0:400"},
        {"energy_smoothie", "MUSHROOM_STEW", "5", "0.6", "SPEED:1:1.0:600"},
        {"healing_stew", "SUSPICIOUS_STEW", "6", "0.6", "REGENERATION:1:1.0:200"}
    };

    static {
        for (String[] row : TABLE) {
            Material material = Material.matchMaterial(row[1]);
            if (material == null) {
                throw new IllegalStateException("Unknown material in food table: " + row[1]);
            }
            FoodDefinition def = new FoodDefinition(
                    row[0], material,
                    Integer.parseInt(row[2]),
                    Float.parseFloat(row[3]),
                    row[4]);
            FOODS.put(def.id(), def);
        }
    }

    private FoodRegistry() { }

    public static List<FoodDefinition> all() {
        return new ArrayList<>(FOODS.values());
    }

    public static FoodDefinition get(String id) {
        return FOODS.get(id.toLowerCase());
    }

    public static int size() {
        return FOODS.size();
    }
}
