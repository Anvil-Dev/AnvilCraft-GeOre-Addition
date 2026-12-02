package dev.anvilcraft.addon.geore.data;

import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.config.AncGeOreAddonConfig;
import dev.anvilcraft.lib.v2.config.ConfigData;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumLangProvider;

public final class AgoaLangHandler {
    private AgoaLangHandler() {
    }

    public static void init(RegistrumLangProvider provider) {
        ConfigData.readConfigClass(provider, AncGeOreAddonConfig.class);
        provider.add("component_content.anvilcraft.mod_name." + AncGeOreAddon.MOD_ID, AncGeOreAddon.MOD_NAME);
        provider.add("item.anvilcraft_geore_addition.geode.tooltip", "Find the surrounding %s when using it");
        provider.add("item.anvilcraft_geore_addition.geode.find", "Suspected %s, located %s");
        provider.add("block.geore.titanium_block", "Block Of Titanium GeOre");
        provider.add("block.geore.budding_titanium", "Budding Titanium GeOre");
        provider.add("block.geore.small_titanium_bud", "Small Titanium GeOre Bud");
        provider.add("block.geore.medium_titanium_bud", "Medium Titanium GeOre Bud");
        provider.add("block.geore.large_titanium_bud", "Large Titanium GeOre Bud");
        provider.add("block.geore.titanium_cluster", "Titanium GeOre Cluster");
        provider.add("block.geore.titanium_tinted_glass", "Titanium Tinted Glass");
        provider.add("item.geore.titanium_shard", "Titanium GeOre Shard");
        provider.add("item.geore.titanium_spyglass", "Titanium GeOre Spyglass");
    }
}
