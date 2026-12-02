package dev.anvilcraft.addon.geore.init;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import dev.anvilcraft.addon.geore.item.GeodeItem;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import net.minecraft.resources.ResourceLocation;
import javax.annotation.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class AgoaGeodes {
    private static final Map<ResourceLocation, ItemEntry<GeodeItem>> DROPS = new HashMap<>();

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
            ResourceLocation table = AgoaGeodes.geore(type.getKey()).getBudding().get().getLootTable().location();
            AgoaGeodes.DROPS.put(table, type.getValue());
        }
    }

    @Nullable
    public static ItemEntry<GeodeItem> dropFor(ResourceLocation table) {
        if (AgoaGeodes.DROPS.isEmpty()) {
            AgoaGeodes.initDrops();
        }
        return AgoaGeodes.DROPS.get(table);
    }
}
