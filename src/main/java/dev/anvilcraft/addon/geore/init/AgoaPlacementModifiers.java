package dev.anvilcraft.addon.geore.init;

import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.worldgen.TitaniumGeodeChanceFilter;
import dev.anvilcraft.lib.v2.registrum.util.entry.RegistryEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public final class AgoaPlacementModifiers {
    public static final RegistryEntry<PlacementModifierType<?>, PlacementModifierType<?>> TITANIUM_GEODE_CHANCE =
        AncGeOreAddon.REGISTRUM.simple(
            "titanium_geode_chance",
            Registries.PLACEMENT_MODIFIER_TYPE,
            () -> TitaniumGeodeChanceFilter.TYPE
        );

    private AgoaPlacementModifiers() {
    }

    public static void init() {
    }
}
