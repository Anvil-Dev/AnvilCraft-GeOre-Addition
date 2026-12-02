package dev.anvilcraft.addon.geore.data;

import dev.anvilcraft.lib.v2.registrum.providers.ProviderType;

import static dev.anvilcraft.addon.geore.AncGeOreAddon.REGISTRUM;

public final class AncGeOreAddonDatagen {
    public static void init() {
        AgoaWorldgenHandler.init();
        REGISTRUM.addDataGenerator(ProviderType.LANG, AgoaLangHandler::init);
        REGISTRUM.addDataGenerator(ProviderType.ITEM_MODEL, AgoaItemModelsHandler::init);
        REGISTRUM.addDataGenerator(ProviderType.BLOCKSTATE, AgoaBlockStatesHandler::init);
        REGISTRUM.addDataGenerator(ProviderType.BLOCK_TAGS, AgoaTagsHandler::initBlock);
        REGISTRUM.addDataGenerator(ProviderType.ITEM_TAGS, AgoaTagsHandler::initItem);
        REGISTRUM.addDataGenerator(ProviderType.RECIPE, AgoaRecipeHandler::init);
        REGISTRUM.addDataGenerator(ProviderType.LOOT, AgoaLootHandler::init);
    }
}
