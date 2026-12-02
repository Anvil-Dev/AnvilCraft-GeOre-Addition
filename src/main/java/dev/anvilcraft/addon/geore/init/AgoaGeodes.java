package dev.anvilcraft.addon.geore.init;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import dev.anvilcraft.addon.geore.item.GeodeItem;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class AgoaGeodes {
    private static final Map<Identifier, ItemEntry<GeodeItem>> DROPS = new HashMap<>();

    private AgoaGeodes() {
    }

    public static GeOreBlockReg geore(String name) {
        return GeOreRegistry.getGeOres().stream()
            .filter(reg -> reg.getName().equals(name))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Missing GeOre type: " + name));
    }

    public static void initDrops() {
        AgoaGeodes.DROPS.clear();
        for (Map.Entry<String, ItemEntry<GeodeItem>> type : AgoaItems.GEODES.entrySet()) {
            ResourceKey<LootTable> lootTable = AgoaGeodes.geore(type.getKey())
                .getBudding()
                .get()
                .getLootTable()
                .orElseThrow(() -> new IllegalStateException("Missing budding loot table: " + type.getKey()));
            AgoaGeodes.DROPS.put(lootTable.identifier(), type.getValue());
        }
    }

    @Nullable
    public static ItemEntry<GeodeItem> dropFor(Identifier table) {
        if (AgoaGeodes.DROPS.isEmpty()) {
            AgoaGeodes.initDrops();
        }
        return AgoaGeodes.DROPS.get(table);
    }
}
