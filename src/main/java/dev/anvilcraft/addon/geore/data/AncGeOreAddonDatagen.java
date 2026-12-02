package dev.anvilcraft.addon.geore.data;

import dev.anvilcraft.lib.v2.registrum.providers.ProviderType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLLoader;

import java.util.function.Supplier;

import static dev.anvilcraft.addon.geore.AncGeOreAddon.REGISTRUM;

public final class AncGeOreAddonDatagen {
    @SuppressWarnings("Convert2Lambda") // F**king class loading issue
    private static final Supplier<Runnable> CLIENT_INITIALIZER = () -> new Runnable() {
        @Override
        public void run() {
            REGISTRUM.addDataGenerator(ProviderType.LANG, AgoaLangHandler::init);
            REGISTRUM.addDataGenerator(ProviderType.ITEM_MODEL, AgoaItemModelsHandler::init);
            REGISTRUM.addDataGenerator(ProviderType.BLOCKSTATE, AgoaBlockStatesHandler::init);
        }
    };

    public static void init() {
        AgoaWorldgenHandler.init();
        REGISTRUM.addDataGenerator(ProviderType.RECIPE, AgoaRecipeHandler::init);
        REGISTRUM.addDataGenerator(ProviderType.BLOCK_TAGS, AgoaTagsHandler::initBlock);
        REGISTRUM.addDataGenerator(ProviderType.ITEM_TAGS, AgoaTagsHandler::initItem);
        REGISTRUM.addDataGenerator(ProviderType.LOOT, AgoaLootHandler::init);
        if (FMLLoader.getCurrent().getDist() == Dist.CLIENT) {
            AncGeOreAddonDatagen.CLIENT_INITIALIZER.get().run();
        }
    }
}
