package dev.anvilcraft.addon.geore.init;

import java.util.List;

public final class AgoaMaterials {
    public static final List<Material> MATERIALS = List.of(
        new Material("coal", "Coal Geode"),
        new Material("copper", "Copper Geode"),
        new Material("diamond", "Diamond Geode"),
        new Material("emerald", "Emerald Geode"),
        new Material("gold", "Gold Geode"),
        new Material("iron", "Iron Geode"),
        new Material("lapis", "Lapis Geode"),
        new Material("quartz", "Quartz Geode"),
        new Material("redstone", "Redstone Geode"),
        new Material("glowstone", "Glowstone Geode"),
        new Material("ancient_debris", "Ancient Debris Geode"),
        new Material("ruby", "Ruby Geode"),
        new Material("sapphire", "Sapphire Geode"),
        new Material("topaz", "Topaz Geode"),
        new Material("zinc", "Zinc Geode"),
        new Material("uraninite", "Uraninite Geode"),
        new Material("black_quartz", "Black Quartz Geode"),
        new Material("monazite", "Monazite Geode"),
        new Material("aluminum", "Aluminum Geode"),
        new Material("lead", "Lead Geode"),
        new Material("nickel", "Nickel Geode"),
        new Material("osmium", "Osmium Geode"),
        new Material("platinum", "Platinum Geode"),
        new Material("silver", "Silver Geode"),
        new Material("tin", "Tin Geode"),
        new Material("tungsten", "Tungsten Geode"),
        new Material("uranium", "Uranium Geode"),
        new Material("allthemodium", "Allthemodium Geode"),
        new Material("vibranium", "Vibranium Geode"),
        new Material("unobtainium", "Unobtainium Geode"),
        new Material("titanium", "Titanium Geode")
    );

    private AgoaMaterials() {
    }

    public record Material(String name, String englishName) {
    }
}
