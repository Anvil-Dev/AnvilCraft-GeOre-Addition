package dev.anvilcraft.addon.geore.registry;

import dev.anvilcraft.addon.geore.worldgen.TitaniumGeodeChanceFilter;
import dev.anvilcraft.lib.v2.registrum.util.entry.RegistryEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public final class ModPlacementModifiers {
    public static final RegistryEntry<PlacementModifierType<?>, PlacementModifierType<?>> TITANIUM_GEODE_CHANCE =
        ModRegistries.REGISTRUM.simple(
            "titanium_geode_chance",
            Registries.PLACEMENT_MODIFIER_TYPE,
            () -> TitaniumGeodeChanceFilter.TYPE
        );

    private ModPlacementModifiers() {
    }

    public static void init() {
    }
}
