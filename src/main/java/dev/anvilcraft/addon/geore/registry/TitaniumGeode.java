package dev.anvilcraft.addon.geore.registry;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import dev.anvilcraft.addon.geore.api.GeOreIntegrationApi;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.MapColor;

public final class TitaniumGeode {
    public static final GeOreBlockReg TITANIUM = GeOreIntegrationApi.registerGeodeType(
        "titanium",
        MapColor.COLOR_LIGHT_GRAY,
        () -> new Item(new Item.Properties()),
        0x8F9AA6
    );

    private TitaniumGeode() {
    }

    public static void init() {
    }
}
