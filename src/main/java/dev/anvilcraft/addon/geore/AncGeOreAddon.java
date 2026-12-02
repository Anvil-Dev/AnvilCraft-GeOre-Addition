package dev.anvilcraft.addon.geore;

import dev.anvilcraft.addon.geore.config.AncGeOreAddonConfig;
import dev.anvilcraft.addon.geore.data.AncGeOreAddonDatagen;
import dev.anvilcraft.addon.geore.init.AgoaGeodes;
import dev.anvilcraft.addon.geore.init.AgoaItems;
import dev.anvilcraft.addon.geore.init.AgoaPlacementModifiers;
import dev.anvilcraft.addon.geore.init.AgoaBlocks;
import dev.anvilcraft.lib.v2.config.ConfigManager;
import dev.anvilcraft.lib.v2.registrum.Registrum;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(AncGeOreAddon.MOD_ID)
public class AncGeOreAddon {
    public static final String MOD_ID = "anvilcraft_geore_addition";
    public static final String MOD_NAME = "AnvilCraft: GeOre Addition";
    public static final Registrum REGISTRUM = Registrum.create(AncGeOreAddon.MOD_ID)
        .defaultCreativeTab((ResourceKey<CreativeModeTab>) null);
    public static final AncGeOreAddonConfig CONFIG = ConfigManager.register(AncGeOreAddon.MOD_ID, AncGeOreAddonConfig::new);

    public AncGeOreAddon(IEventBus modEventBus, ModContainer ignoredContainer) {
        AgoaBlocks.init();
        AgoaItems.init();
        AgoaPlacementModifiers.init();
        AncGeOreAddonDatagen.init();
        modEventBus.addListener(this::commonSetup);
    }

    public static ResourceLocation of(String path) {
        return ResourceLocation.fromNamespaceAndPath(AncGeOreAddon.MOD_ID, path);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(AgoaGeodes::initDrops);
    }
}
