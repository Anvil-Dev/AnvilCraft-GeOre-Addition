package dev.anvilcraft.addon.geore.data;

import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.init.AgoaBlocks;
import dev.anvilcraft.lib.v2.registrum.providers.generators.RegistrumItemModelGenerator;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class AgoaItemModelsHandler {
    public static void init(RegistrumItemModelGenerator generator) {
        AgoaItemModelsHandler.flatItem(generator, AgoaBlocks.TITANIUM.getShard().get());
        AgoaItemModelsHandler.spyglass(generator, AgoaBlocks.TITANIUM.getSpyglass().get());
    }

    private static void flatItem(RegistrumItemModelGenerator generator, Item item) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        Identifier texture = AgoaItemModelsHandler.itemTexture(id);

        generator.itemModelOutput.accept(
            item,
            ItemModelUtils.plainModel(ModelTemplates.FLAT_ITEM.create(
                ModelLocationUtils.getModelLocation(item),
                new TextureMapping().put(TextureSlot.LAYER0, new Material(texture)),
                generator.modelOutput
            ))
        );
    }

    private static void spyglass(RegistrumItemModelGenerator generator, Item item) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        Identifier texture = AgoaItemModelsHandler.itemTexture(id);

        ItemModel.Unbaked flatModel = ItemModelUtils.plainModel(ModelTemplates.FLAT_ITEM.create(
            ModelLocationUtils.getModelLocation(item),
            new TextureMapping().put(TextureSlot.LAYER0, new Material(texture)),
            generator.modelOutput
        ));
        TextureSlot spyglass = TextureSlot.create("spyglass");
        ItemModel.Unbaked inHandModel = ItemModelUtils.plainModel(ModelTemplates.createItem("spyglass_in_hand", spyglass).create(
            ModelLocationUtils.getModelLocation(item, "_in_hand"),
            new TextureMapping().put(spyglass, new Material(texture.withSuffix("_model"))),
            generator.modelOutput
        ));
        generator.itemModelOutput.accept(item, ItemModelGenerators.createFlatModelDispatch(flatModel, inHandModel));
    }

    private static Identifier itemTexture(Identifier key) {
        return AncGeOreAddon.of("item/" + key.getPath());
    }
}
