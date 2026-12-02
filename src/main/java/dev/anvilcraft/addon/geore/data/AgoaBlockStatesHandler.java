package dev.anvilcraft.addon.geore.data;

import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.init.AgoaBlocks;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumBlockstateProvider;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.BlockModelProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ModelBuilder;
import net.neoforged.neoforge.client.model.generators.ModelFile;

import java.util.function.Function;

public class AgoaBlockStatesHandler {
    public static void init(RegistrumBlockstateProvider provider) {
        AgoaBlockStatesHandler.cubeAll(provider, AgoaBlocks.TITANIUM.getBlock().get());
        AgoaBlockStatesHandler.cubeAll(provider, AgoaBlocks.TITANIUM.getBudding().get());
        AgoaBlockStatesHandler.glass(provider, AgoaBlocks.TITANIUM.getTintedGlass().get());
        AgoaBlockStatesHandler.bud(
            provider,
            AgoaBlocks.TITANIUM.getSmallBud().get(),
            "amethyst_bud",
            builder -> builder
                .transform(ItemDisplayContext.FIXED).translation(0, 7, 0).end()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
                .rotation(0, -90, 25)
                .scale(0.68f)
                .translation(0, 6, 0)
                .end()
        );
        AgoaBlockStatesHandler.bud(
            provider,
            AgoaBlocks.TITANIUM.getMediumBud().get(),
            "amethyst_bud",
            builder -> builder.transform(ItemDisplayContext.FIXED).translation(0, 6, 0).end()
        );
        AgoaBlockStatesHandler.bud(
            provider,
            AgoaBlocks.TITANIUM.getLargeBud().get(),
            "amethyst_bud",
            builder -> builder.transform(ItemDisplayContext.FIXED).translation(0, 4, 0).end()
        );
        AgoaBlockStatesHandler.bud(
            provider,
            AgoaBlocks.TITANIUM.getCluster().get(),
            "generated",
            builder -> builder.transform(ItemDisplayContext.HEAD).translation(0, 14, -5).end()
        );
    }

    private static void cubeAll(RegistrumBlockstateProvider provider, Block block) {
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        BlockModelBuilder model = provider.models().cubeAll(key.toString(), AgoaBlockStatesHandler.blockTexture(key));

        provider.simpleBlock(block, model);
        provider.itemModels().getBuilder(key.toString()).parent(model);
    }

    private static void glass(RegistrumBlockstateProvider provider, Block block) {
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        BlockModelBuilder model = provider.models()
            .cubeAll(key.toString(), AgoaBlockStatesHandler.blockTexture(key))
            .renderType("translucent");

        provider.simpleBlock(block, model);
        provider.itemModels().getBuilder(key.toString()).parent(model);
    }

    private static void bud(
        RegistrumBlockstateProvider provider,
        Block block,
        String parent,
        Function<ModelBuilder<ItemModelBuilder>.TransformsBuilder, ModelBuilder<ItemModelBuilder>.TransformsBuilder> transformer
    ) {
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        ResourceLocation texture = AgoaBlockStatesHandler.blockTexture(key);

        provider.getVariantBuilder(block).forAllStatesExcept(
            state -> {
                Direction dir = state.getValue(BlockStateProperties.FACING);
                return ConfiguredModel.builder()
                    .modelFile(
                        provider.models()
                            .cross(key.toString(), texture)
                            .renderType("cutout")
                    )
                    .rotationX(dir == Direction.DOWN ? 180 : dir.getAxis().isHorizontal() ? 90 : 0)
                    .rotationY(dir.getAxis().isVertical() ? 0 : (((int) dir.toYRot()) + 180) % 360)
                    .build();
            },
            AmethystClusterBlock.WATERLOGGED
        );
        transformer.apply(
            provider.itemModels().getBuilder(key.toString())
                .parent(new ModelFile.ExistingModelFile(
                    ResourceLocation.parse("item/" + parent),
                    provider.itemModels().existingFileHelper
                ))
                .texture("layer0", texture)
                .transforms()
        ).end();
    }

    private static ResourceLocation blockTexture(ResourceLocation key) {
        return AncGeOreAddon.of(BlockModelProvider.BLOCK_FOLDER + "/" + key.getPath());
    }
}
