package dev.anvilcraft.addon.geore.init;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.item.GeodeItem;
import dev.anvilcraft.lib.v2.config.util.FormattingUtil;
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

import static dev.anvilcraft.addon.geore.AncGeOreAddon.REGISTRUM;

public final class AgoaItems {
    public static final ResourceKey<CreativeModeTab> GEORE_TAB = ResourceKey.create(
        Registries.CREATIVE_MODE_TAB,
        ResourceLocation.fromNamespaceAndPath("geore", "tab")
    );
    public static final Map<String, ItemEntry<GeodeItem>> GEODES;

    static {
        Map<String, ItemEntry<GeodeItem>> geodes = new LinkedHashMap<>();
        for (GeOreBlockReg material : GeOreRegistry.getGeOres()) {
            String name = material.getName();
            TagKey<Block> blocks = TagKey.create(Registries.BLOCK, AncGeOreAddon.of("geores/" + name));
            ItemEntry<GeodeItem> item = REGISTRUM
                .item(name + "_geode", properties -> new GeodeItem(properties, blocks))
                .lang(FormattingUtil.toEnglishName(name) + " Geode")
                .tab(AgoaItems.GEORE_TAB)
                .register();
            geodes.put(name, item);
        }
        GEODES = Collections.unmodifiableMap(geodes);
    }

    private AgoaItems() {
    }

    public static void init() {
    }
}
