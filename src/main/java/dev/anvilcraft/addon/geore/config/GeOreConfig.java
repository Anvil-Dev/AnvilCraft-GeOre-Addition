package dev.anvilcraft.addon.geore.config;

import dev.anvilcraft.lib.v2.config.ConfigManager;

public final class GeOreConfig {
    public static final AnvilCraftGeOreAdditionConfig CONFIG =
        ConfigManager.register("anvilcraft_geore_addition", AnvilCraftGeOreAdditionConfig::new);

    private GeOreConfig() {
    }

    public static void init() {
    }
}
