# HarvestFest - 100 Custom Foods Plugin for Minecraft

HarvestFest is a Minecraft server plugin that adds 100 new custom food items to the game. Each food has its own display name, nutrition value, saturation modifier and, for some foods, a random potion effect applied on eating. Foods include cakes, pies, cookies, candies, sandwiches, burgers, tacos, soups, ramen bowls, sushi, smoothies and hearty dinner platters. Items are built on vanilla base materials and their nutrition data is stored in the item's persistent data container, so eating works reliably even after the item is moved or stored. The plugin registers a `/food` command that lists all foods and gives items directly to players.

## Install

1. Build the plugin with Maven: run `mvn package` in the project root. The jar file is created in the `target/` folder as `plugin.jar`.
2. Copy `plugin.jar` into your server's `plugins/` folder.
3. Restart or reload the server. The console will log `Registered 100 custom foods.` on startup.

Requirements: a Paper (or compatible Spigot-based) server running Minecraft 1.21 or newer, and Java 21.

## Use

- Run `/food` with no arguments to list all 100 custom food IDs.
- Run `/food <id>` to receive one item of that food, e.g. `/food cheeseburger`.
- Run `/food <id> <amount>` to receive between 1 and 64 items, e.g. `/food healing_stew 5`.
- Eat a custom food by holding it and using it like any vanilla food item. The plugin applies its own nutrition and saturation values, plays an eating sound, and may apply a potion effect (for example Regeneration from the healing stew, Speed from the honeyed apple, or Jump Boost from the ginger snap).

All foods are registered in `FoodRegistry.java`; you can add or edit entries in the table (id, base material, nutrition, saturation, effect) and rebuild with Maven. Effect format: `POTIONEFFECT:amplifier:probability:durationTicks`, or `-` for no effect.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/1d95267a-3f95-4d71-b030-e2e2a55f0445?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=1d95267a-3f95-4d71-b030-e2e2a55f0445
