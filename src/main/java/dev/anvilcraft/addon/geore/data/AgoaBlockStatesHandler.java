package dev.anvilcraft.addon.geore.data;

import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.init.AgoaBlocks;
import dev.anvilcraft.lib.v2.registrum.providers.generators.RegistrumBlockModelGenerator;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

public class AgoaBlockStatesHandler {
    public static void init(RegistrumBlockModelGenerator generator) {
        AgoaBlockStatesHandler.cubeAll(generator, AgoaBlocks.TITANIUM.getBlock().get());
        AgoaBlockStatesHandler.cubeAll(generator, AgoaBlocks.TITANIUM.getBudding().get());
        AgoaBlockStatesHandler.glass(generator, AgoaBlocks.TITANIUM.getTintedGlass().get());
        AgoaBlockStatesHandler.bud(generator, AgoaBlocks.TITANIUM.getSmallBud().get());
        AgoaBlockStatesHandler.bud(generator, AgoaBlocks.TITANIUM.getMediumBud().get());
        AgoaBlockStatesHandler.bud(generator, AgoaBlocks.TITANIUM.getLargeBud().get());
        AgoaBlockStatesHandler.bud(generator, AgoaBlocks.TITANIUM.getCluster().get());
    }

    private static void cubeAll(RegistrumBlockModelGenerator generator, Block block) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);

        generator.createTrivialBlock(
            block,
            TexturedModel.createDefault(
                _ -> TextureMapping.cube(new Material(AgoaBlockStatesHandler.blockTexture(id))),
                ModelTemplates.CUBE_ALL
            )
        );
        generator.itemModelOutput.accept(block.asItem(), ItemModelUtils.plainModel(id.withPrefix("block/")));
    }

    private static void glass(RegistrumBlockModelGenerator generator, Block block) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);

        generator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(
            block,
            BlockModelGenerators.plainVariant(new TexturedModel(
                new TextureMapping().put(TextureSlot.ALL, new Material(AgoaBlockStatesHandler.blockTexture(id), true)),
                ModelTemplates.CUBE_ALL
            ).create(block, generator.modelOutput))
        ));
        generator.itemModelOutput.accept(block.asItem(), ItemModelUtils.plainModel(id.withPrefix("block/")));
    }

    private static void bud(RegistrumBlockModelGenerator generator, Block block) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);

        generator.blockStateOutput.accept(MultiVariantGenerator.dispatch(
            block,
            BlockModelGenerators.plainVariant(ModelTemplates.CROSS.create(
                block,
                TextureMapping.singleSlot(TextureSlot.CROSS, new Material(AgoaBlockStatesHandler.blockTexture(id))),
                generator.modelOutput
            ))
        ).with(BlockModelGenerators.ROTATIONS_COLUMN_WITH_FACING));
        generator.itemModelOutput.accept(block.asItem(), ItemModelUtils.plainModel(id.withPrefix("block/")));
    }

    private static Identifier blockTexture(Identifier key) {
        return AncGeOreAddon.of("block/" + key.getPath());
    }
}
