package dev.anvilcraft.addon.geore.registry;

import dev.anvilcraft.addon.geore.AnvilCraftGeOreAddition;
import dev.anvilcraft.lib.v2.registrum.Registrum;

public final class ModRegistries {
    public static final Registrum REGISTRUM = Registrum.create(AnvilCraftGeOreAddition.MOD_ID);

    private ModRegistries() {
    }

    public static void init() {
    }
}
