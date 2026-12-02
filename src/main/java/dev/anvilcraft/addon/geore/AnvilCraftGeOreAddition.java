package dev.anvilcraft.addon.geore;

import dev.anvilcraft.addon.geore.config.GeOreConfig;
import dev.anvilcraft.addon.geore.data.ModDataGen;
import dev.anvilcraft.addon.geore.registry.ModGeodes;
import dev.anvilcraft.addon.geore.registry.ModItems;
import dev.anvilcraft.addon.geore.registry.ModLang;
import dev.anvilcraft.addon.geore.registry.ModPlacementModifiers;
import dev.anvilcraft.addon.geore.registry.ModRegistries;
import dev.anvilcraft.addon.geore.registry.TitaniumGeode;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(AnvilCraftGeOreAddition.MOD_ID)
public class AnvilCraftGeOreAddition {
    public static final String MOD_ID = "anvilcraft_geore_addition";
    public static final String MOD_NAME = "AnvilCraft: GeOre Addition";

    public AnvilCraftGeOreAddition(IEventBus modEventBus, ModContainer container) {
        GeOreConfig.init();
        TitaniumGeode.init();
        ModRegistries.init();
        ModItems.init();
        ModPlacementModifiers.init();
        ModLang.init();
        ModDataGen.init();
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(ModGeodes::initDrops);
    }
}
