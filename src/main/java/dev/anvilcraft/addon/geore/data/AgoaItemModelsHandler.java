package dev.anvilcraft.addon.geore.data;

import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.init.AgoaBlocks;
import dev.anvilcraft.addon.geore.init.AgoaItems;
import dev.anvilcraft.addon.geore.item.GeodeItem;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumItemModelProvider;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import dev.anvilcraft.lib.v2.util.nullness.NonNullSupplier;
import mezz.jei.neoforge.platform.NeoForgeLimitedQuadItemModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.loaders.SeparateTransformsModelBuilder;
import net.neoforged.neoforge.registries.DeferredHolder;

public class AgoaItemModelsHandler {
    private static final ResourceLocation INVALID = AncGeOreAddon.of("invalid");

    public static void init(RegistrumItemModelProvider provider) {
        AgoaItemModelsHandler.generated(provider, AgoaBlocks.TITANIUM.getShard());
        AgoaItemModelsHandler.spyglass(provider, "titanium_spyglass", "geore:");

        for (ItemEntry<GeodeItem> geodes : AgoaItems.GEODES.values()) {
            provider.generated(geodes);
        }
    }

    private static void generated(RegistrumItemModelProvider provider, DeferredHolder<Item, ?> item) {
        provider.getBuilder(AgoaBlocks.TITANIUM.getShard().getId().toString())
            .parent(new ModelFile.UncheckedModelFile("item/generated"))
            .texture("layer0", provider.itemTexture(item::get));
    }

    @SuppressWarnings("SameParameterValue")
    private static void spyglass(RegistrumItemModelProvider provider, String name, String prefix) {
        String id = prefix + name;
        ItemModelBuilder gui = new ItemModelBuilder(AgoaItemModelsHandler.INVALID, provider.existingFileHelper).parent(
            provider.withExistingParent(id + "_gui", ResourceLocation.parse("item/spyglass"))
                .texture("layer0", AncGeOreAddon.of("item/" + name))
        );
        ItemModelBuilder inHand = new ItemModelBuilder(AgoaItemModelsHandler.INVALID, provider.existingFileHelper).parent(
            provider.withExistingParent(id + "_in_hand", ResourceLocation.parse("item/spyglass_in_hand"))
                .texture("spyglass", AncGeOreAddon.of("item/" + name + "_model"))
        );

        provider.withExistingParent(id, ResourceLocation.fromNamespaceAndPath("neoforge", "item/default"))
            .customLoader(SeparateTransformsModelBuilder::begin)
            .base(inHand)
            .perspective(ItemDisplayContext.FIXED, gui)
            .perspective(ItemDisplayContext.GROUND, gui)
            .perspective(ItemDisplayContext.GUI, gui);
    }
}
