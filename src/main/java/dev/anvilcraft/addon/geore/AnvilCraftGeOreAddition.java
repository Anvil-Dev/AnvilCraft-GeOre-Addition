package dev.anvilcraft.addon.geore;

import dev.anvilcraft.lib.v2.registrum.Registrum;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(AnvilCraftGeOreAddition.MOD_ID)
public class AnvilCraftGeOreAddition {
    public static final String MOD_ID = "anvilcraft_geore_addition";
    public static final String MOD_NAME = "AnvilCraft: GeOre Addition";
    public static final Registrum REGISTRUM = Registrum.create(MOD_ID);

    public AnvilCraftGeOreAddition(IEventBus modEventBus, ModContainer container) {
    }
}
