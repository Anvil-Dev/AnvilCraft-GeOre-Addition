package dev.anvilcraft.addon.geore.init;

import com.shynieke.geore.registry.GeOreBlockReg;
import dev.anvilcraft.addon.geore.api.GeOreIntegrationApi;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public final class AgoaBlocks {
    public static final GeOreBlockReg TITANIUM = GeOreIntegrationApi.registerGeodeType(
        "titanium",
        MapColor.COLOR_LIGHT_GRAY,
        properties -> new Item(properties),
        0x8F9AA6
    );

    private AgoaBlocks() {
    }

    public static void init() {
    }
}
