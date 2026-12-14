package com.enderdevelopment.plugin;

import org.bukkit.Material;

public final class FoodDefinition {
    private final String id;
    private final Material material;
    private final int nutrition;
    private final float saturation;
    private final String effect;

    public FoodDefinition(String id, Material material, int nutrition, float saturation, String effect) {
        this.id = id;
        this.material = material;
        this.nutrition = nutrition;
        this.saturation = saturation;
        this.effect = effect;
    }

    public String id() { return id; }
    public Material material() { return material; }
    public int nutrition() { return nutrition; }
    public float saturation() { return saturation; }
    public String effect() { return effect; }

    public String displayName() {
        String[] parts = id.split("_");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            if (p.isEmpty()) continue;
            sb.append(Character.toUpperCase(p.charAt(0))).append(p.substring(1)).append(' ');
        }
        return sb.toString().trim();
    }
}
