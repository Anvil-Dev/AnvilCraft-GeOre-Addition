package dev.anvilcraft.addon.geore.registry;

import dev.anvilcraft.addon.geore.item.GeodeItem;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class ModItems {
    public static final ResourceKey<CreativeModeTab> GEORE_TAB = ResourceKey.create(
        Registries.CREATIVE_MODE_TAB,
        ResourceLocation.fromNamespaceAndPath("geore", "tab")
    );
    public static final Map<String, GeodeType> GEODES;

    static {
        Map<String, GeodeType> geodes = new LinkedHashMap<>();
        for (ModMaterials.Material material : ModMaterials.MATERIALS) {
            TagKey<Block> blocks = ModTags.geode(material.name());
            ItemEntry<GeodeItem> item = ModRegistries.REGISTRUM.item(
                    material.name() + "_geode",
                    properties -> new GeodeItem(properties, blocks)
                )
                .lang(material.englishName())
                .tab(GEORE_TAB)
                .register();
            geodes.put(material.name(), new GeodeType(material, item, blocks));
        }
        GEODES = Collections.unmodifiableMap(geodes);
    }

    private ModItems() {
    }

    public static void init() {
    }

    public record GeodeType(ModMaterials.Material material, ItemEntry<GeodeItem> item, TagKey<Block> blocks) {
    }
}
