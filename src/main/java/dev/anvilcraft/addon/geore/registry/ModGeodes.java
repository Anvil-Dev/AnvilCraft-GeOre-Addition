package dev.anvilcraft.addon.geore.registry;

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

public final class ModGeodes {
    private static final Map<Identifier, ItemEntry<GeodeItem>> DROPS = new HashMap<>();

    private ModGeodes() {
    }

    public static GeOreBlockReg geore(String name) {
        return GeOreRegistry.getGeOres().stream()
            .filter(reg -> reg.getName().equals(name))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Missing GeOre type: " + name));
    }

    public static void initDrops() {
        DROPS.clear();
        for (ModItems.GeodeType type : ModItems.GEODES.values()) {
            ResourceKey<LootTable> lootTable = geore(type.material().name())
                .getBudding()
                .get()
                .getLootTable()
                .orElseThrow(() -> new IllegalStateException("Missing budding loot table: " + type.material().name()));
            DROPS.put(lootTable.identifier(), type.item());
        }
    }

    public static @Nullable ItemEntry<GeodeItem> dropFor(Identifier table) {
        if (DROPS.isEmpty()) {
            initDrops();
        }
        return DROPS.get(table);
    }
}
