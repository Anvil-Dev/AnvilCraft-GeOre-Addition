package dev.anvilcraft.addon.geore.data;

import com.shynieke.geore.registry.GeOreBlockReg;
import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.init.AgoaBlocks;
import dev.anvilcraft.addon.geore.worldgen.TitaniumGeodeChanceFilter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GeodeBlockSettings;
import net.minecraft.world.level.levelgen.GeodeCrackSettings;
import net.minecraft.world.level.levelgen.GeodeLayerSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.GeodeConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;

/**
 * 钛晶洞的配置特征、放置特征与生物群系修饰器数据生成。
 *
 * <p>世界生成数据属于数据包注册表，需通过 {@code Registrum} 的数据生成初始化器注册引导函数，
 * 生成的条目才会写入本模组的命名空间。</p>
 */
public final class AgoaWorldgenHandler {
    public static final ResourceKey<ConfiguredFeature<?, ?>> TITANIUM_GEODE =
        ResourceKey.create(Registries.CONFIGURED_FEATURE, AncGeOreAddon.of("titanium_geode"));
    public static final ResourceKey<PlacedFeature> TITANIUM_GEODE_PLACED =
        ResourceKey.create(Registries.PLACED_FEATURE, AncGeOreAddon.of("titanium_geode"));
    public static final ResourceKey<BiomeModifier> TITANIUM_GEODE_BIOME_MODIFIER =
        ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, AncGeOreAddon.of("titanium_geode"));

    private static final ResourceKey<Biome> MUN =
        ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("anvilcraft", "mun"));

    private AgoaWorldgenHandler() {
    }

    public static void init() {
        var initializer = AncGeOreAddon.REGISTRUM.getDataGenInitializer();
        initializer.add(Registries.CONFIGURED_FEATURE, AgoaWorldgenHandler::configuredFeatures);
        initializer.add(Registries.PLACED_FEATURE, AgoaWorldgenHandler::placedFeatures);
        initializer.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, AgoaWorldgenHandler::biomeModifiers);
    }

    private static void configuredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        GeOreBlockReg titanium = AgoaBlocks.TITANIUM;
        context.register(AgoaWorldgenHandler.TITANIUM_GEODE, new ConfiguredFeature<>(
            Feature.GEODE,
            new GeodeConfiguration(
                new GeodeBlockSettings(
                    BlockStateProvider.simple(Blocks.AIR),
                    BlockStateProvider.simple(titanium.getBlock().get()),
                    BlockStateProvider.simple(titanium.getBudding().get()),
                    BlockStateProvider.simple(Blocks.GRANITE),
                    BlockStateProvider.simple(Blocks.POLISHED_DEEPSLATE),
                    List.of(
                        titanium.getSmallBud().get().defaultBlockState(),
                        titanium.getMediumBud().get().defaultBlockState(),
                        titanium.getLargeBud().get().defaultBlockState(),
                        titanium.getCluster().get().defaultBlockState()
                    ),
                    BlockTags.FEATURES_CANNOT_REPLACE,
                    BlockTags.GEODE_INVALID_BLOCKS
                ),
                new GeodeLayerSettings(1.7, 2.2, 3.2, 4.2),
                new GeodeCrackSettings(0.95, 2.0, 2),
                0.35,
                0.083,
                true,
                UniformInt.of(4, 6),
                UniformInt.of(3, 4),
                UniformInt.of(1, 2),
                -16,
                16,
                0.05,
                1
            )
        ));
    }

    private static void placedFeatures(BootstrapContext<PlacedFeature> context) {
        context.register(AgoaWorldgenHandler.TITANIUM_GEODE_PLACED, new PlacedFeature(
            context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(AgoaWorldgenHandler.TITANIUM_GEODE),
            List.of(
                new TitaniumGeodeChanceFilter(0.0375F),
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(6), VerticalAnchor.absolute(30)),
                BiomeFilter.biome()
            )
        ));
    }

    private static void biomeModifiers(BootstrapContext<BiomeModifier> context) {
        context.register(AgoaWorldgenHandler.TITANIUM_GEODE_BIOME_MODIFIER, new BiomeModifiers.AddFeaturesBiomeModifier(
            HolderSet.direct(context.lookup(Registries.BIOME).getOrThrow(AgoaWorldgenHandler.MUN)),
            HolderSet.direct(
                context.lookup(Registries.PLACED_FEATURE).getOrThrow(AgoaWorldgenHandler.TITANIUM_GEODE_PLACED)
            ),
            GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
    }
}
