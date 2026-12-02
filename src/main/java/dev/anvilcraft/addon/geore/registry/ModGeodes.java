package dev.anvilcraft.addon.geore.registry;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import dev.anvilcraft.addon.geore.item.GeodeItem;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import net.minecraft.resources.ResourceLocation;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class ModGeodes {
    private static final Map<ResourceLocation, ItemEntry<GeodeItem>> DROPS = new HashMap<>();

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
            ResourceLocation table = geore(type.material().name()).getBudding().get().getLootTable().location();
            DROPS.put(table, type.item());
        }
    }

    public static @Nullable ItemEntry<GeodeItem> dropFor(ResourceLocation table) {
        if (DROPS.isEmpty()) {
            initDrops();
        }
        return DROPS.get(table);
    }
}
