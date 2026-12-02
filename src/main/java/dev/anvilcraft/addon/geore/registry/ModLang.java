package dev.anvilcraft.addon.geore.registry;

import dev.anvilcraft.addon.geore.config.AnvilCraftGeOreAdditionConfig;
import dev.anvilcraft.lib.v2.config.ConfigData;
import dev.anvilcraft.lib.v2.registrum.providers.ProviderType;

public final class ModLang {
    private ModLang() {
    }

    public static void init() {
        ModRegistries.REGISTRUM.addRawLang(
            "component_content.anvilcraft.mod_name.anvilcraft_geore_addition",
            "AnvilCraft: GeOre Addition"
        );
        ModRegistries.REGISTRUM.addRawLang(
            "item.anvilcraft_geore_addition.geode.tooltip",
            "Find the surrounding %s when using it"
        );
        ModRegistries.REGISTRUM.addRawLang(
            "item.anvilcraft_geore_addition.geode.find",
            "Suspected %s, located %s"
        );
        ModRegistries.REGISTRUM.addRawLang("block.geore.titanium_block", "Block Of Titanium GeOre");
        ModRegistries.REGISTRUM.addRawLang("block.geore.budding_titanium", "Budding Titanium GeOre");
        ModRegistries.REGISTRUM.addRawLang("block.geore.small_titanium_bud", "Small Titanium GeOre Bud");
        ModRegistries.REGISTRUM.addRawLang("block.geore.medium_titanium_bud", "Medium Titanium GeOre Bud");
        ModRegistries.REGISTRUM.addRawLang("block.geore.large_titanium_bud", "Large Titanium GeOre Bud");
        ModRegistries.REGISTRUM.addRawLang("block.geore.titanium_cluster", "Titanium GeOre Cluster");
        ModRegistries.REGISTRUM.addRawLang("block.geore.titanium_tinted_glass", "Titanium Tinted Glass");
        ModRegistries.REGISTRUM.addRawLang("item.geore.titanium_shard", "Titanium GeOre Shard");
        ModRegistries.REGISTRUM.addRawLang("item.geore.titanium_spyglass", "Titanium GeOre Spyglass");
        ModRegistries.REGISTRUM.addDataGenerator(
            ProviderType.LANG,
            provider -> ConfigData.readConfigClass(provider, AnvilCraftGeOreAdditionConfig.class)
        );
    }
}
