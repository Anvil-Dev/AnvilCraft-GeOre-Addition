package dev.anvilcraft.addon.geore.data;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.init.AgoaBlocks;
import dev.anvilcraft.addon.geore.init.AgoaGeodes;
import dev.anvilcraft.addon.geore.init.AgoaItems;
import dev.anvilcraft.addon.geore.item.GeodeItem;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumItemTagsProvider;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumTagsProvider;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import dev.dubhe.anvilcraft.init.block.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;

public class AgoaTagsHandler {
    private static final TagKey<Block> ANVILCRAFT_BROKEN_CRYSTALS_CLUSTERS =
        AgoaTagsHandler.blockTag("anvilcraft", "broken_crystals_clusters");
    private static final TagKey<Block> BROKEN_CRYSTALS_CORNER =
        AgoaTagsHandler.blockTag(AncGeOreAddon.MOD_ID, "broken_crystals_corner");
    private static final TagKey<Block> GEORE_BUDDING_GEORE = AgoaTagsHandler.blockTag("geore", "budding_geore");
    private static final TagKey<Block> GEORE_BUDS_TITANIUM = AgoaTagsHandler.blockTag("geore", "buds/geore_titanium");
    private static final TagKey<Block> GEORE_CLUSTERS_TITANIUM =
        AgoaTagsHandler.blockTag("geore", "clusters/geore_titanium");
    private static final TagKey<Block> GEORE_STORAGE_BLOCKS_TITANIUM =
        AgoaTagsHandler.blockTag("geore", "storage_blocks/geore_titanium");
    private static final TagKey<Block> COMMON_BUDDING_BLOCKS = AgoaTagsHandler.blockTag("c", "budding_blocks");
    private static final TagKey<Block> COMMON_BUDS = AgoaTagsHandler.blockTag("c", "buds");
    private static final TagKey<Block> COMMON_CLUSTERS = AgoaTagsHandler.blockTag("c", "clusters");
    private static final TagKey<Block> COMMON_TINTED_GLASS_BLOCKS =
        AgoaTagsHandler.blockTag("c", "glass_blocks/tinted");
    private static final TagKey<Block> MINEABLE_PICKAXE =
        AgoaTagsHandler.blockTag("minecraft", "mineable/pickaxe");

    private static final TagKey<Item> GEORE_BLOCKS_TITANIUM = AgoaTagsHandler.itemTag("geore", "geore_blocks/titanium");
    private static final TagKey<Item> GEORE_BLOCKS = AgoaTagsHandler.itemTag("geore", "geore_blocks");
    private static final TagKey<Item> GEORE_BUDDING = AgoaTagsHandler.itemTag("geore", "geore_budding");
    private static final TagKey<Item> GEORE_CLUSTERS_TITANIUM_ITEM =
        AgoaTagsHandler.itemTag("geore", "geore_clusters/titanium");
    private static final TagKey<Item> GEORE_CLUSTERS = AgoaTagsHandler.itemTag("geore", "geore_clusters");
    private static final TagKey<Item> GEORE_LARGE_BUDS_TITANIUM =
        AgoaTagsHandler.itemTag("geore", "geore_large_buds/titanium");
    private static final TagKey<Item> GEORE_LARGE_BUDS = AgoaTagsHandler.itemTag("geore", "geore_large_buds");
    private static final TagKey<Item> GEORE_MEDIUM_BUDS_TITANIUM =
        AgoaTagsHandler.itemTag("geore", "geore_medium_buds/titanium");
    private static final TagKey<Item> GEORE_MEDIUM_BUDS = AgoaTagsHandler.itemTag("geore", "geore_medium_buds");
    private static final TagKey<Item> GEORE_SHARDS_TITANIUM = AgoaTagsHandler.itemTag("geore", "geore_shards/titanium");
    private static final TagKey<Item> GEORE_SHARDS = AgoaTagsHandler.itemTag("geore", "geore_shards");
    private static final TagKey<Item> GEORE_SMALL_BUDS_TITANIUM =
        AgoaTagsHandler.itemTag("geore", "geore_small_buds/titanium");
    private static final TagKey<Item> GEORE_SMALL_BUDS = AgoaTagsHandler.itemTag("geore", "geore_small_buds");
    private static final TagKey<Item> GEORE_STORAGE_BLOCKS_TITANIUM_ITEM =
        AgoaTagsHandler.itemTag("geore", "storage_blocks/geore_titanium");
    private static final TagKey<Item> COMMON_BUDDING_BLOCKS_ITEM = AgoaTagsHandler.itemTag("c", "budding_blocks");
    private static final TagKey<Item> COMMON_BUDS_ITEM = AgoaTagsHandler.itemTag("c", "buds");
    private static final TagKey<Item> COMMON_CLUSTERS_ITEM = AgoaTagsHandler.itemTag("c", "clusters");
    private static final TagKey<Item> COMMON_TINTED_GLASS_BLOCKS_ITEM =
        AgoaTagsHandler.itemTag("c", "glass_blocks/tinted");

    public static void initBlock(RegistrumTagsProvider<Block> provider) {
        for (Map.Entry<String, ItemEntry<GeodeItem>> type : AgoaItems.GEODES.entrySet()) {
            String name = type.getKey();
            GeOreBlockReg reg = AgoaGeodes.geore(name);
            TagKey<Block> blocks = TagKey.create(Registries.BLOCK, AncGeOreAddon.of("geores/" + name));
            provider.addTag(blocks)
                .add(reg.getBlock().getKey())
                .add(reg.getBudding().getKey());
        }

        GeOreBlockReg titanium = AgoaBlocks.TITANIUM;
        Block titaniumBlock = titanium.getBlock().get();
        Block titaniumBudding = titanium.getBudding().get();
        Block titaniumCluster = titanium.getCluster().get();
        Block titaniumSmallBud = titanium.getSmallBud().get();
        Block titaniumMediumBud = titanium.getMediumBud().get();
        Block titaniumLargeBud = titanium.getLargeBud().get();
        Block titaniumTintedGlass = titanium.getTintedGlass().get();

        provider.addTag(ANVILCRAFT_BROKEN_CRYSTALS_CLUSTERS)
            .addAll(GeOreRegistry.getGeOres().stream().map(material -> material.getCluster().getKey()).toList());

        provider.addTag(BROKEN_CRYSTALS_CORNER)
            .addAll(GeOreRegistry.getGeOres().stream().map(material -> material.getBlock().getKey()).toList())
            .add(ModBlocks.ZINC_BLOCK.getKey())
            .add(ModBlocks.TIN_BLOCK.getKey())
            .add(ModBlocks.TITANIUM_BLOCK.getKey())
            .add(ModBlocks.TUNGSTEN_BLOCK.getKey())
            .add(ModBlocks.LEAD_BLOCK.getKey())
            .add(ModBlocks.SILVER_BLOCK.getKey())
            .add(ModBlocks.URANIUM_BLOCK.getKey())
            .add(AgoaTagsHandler.blockKey(Blocks.AMETHYST_BLOCK));

        provider.addTag(GEORE_BUDDING_GEORE).add(AgoaTagsHandler.blockKey(titaniumBudding));
        provider.addTag(GEORE_BUDS_TITANIUM)
            .add(AgoaTagsHandler.blockKey(titaniumSmallBud))
            .add(AgoaTagsHandler.blockKey(titaniumMediumBud))
            .add(AgoaTagsHandler.blockKey(titaniumLargeBud));
        provider.addTag(GEORE_CLUSTERS_TITANIUM).add(AgoaTagsHandler.blockKey(titaniumCluster));
        provider.addTag(GEORE_STORAGE_BLOCKS_TITANIUM).add(AgoaTagsHandler.blockKey(titaniumBlock));

        provider.addTag(COMMON_BUDDING_BLOCKS).add(AgoaTagsHandler.blockKey(titaniumBudding));
        provider.addTag(COMMON_BUDS).addTag(GEORE_BUDS_TITANIUM);
        provider.addTag(COMMON_CLUSTERS).addTag(GEORE_CLUSTERS_TITANIUM);
        provider.addTag(COMMON_TINTED_GLASS_BLOCKS).add(AgoaTagsHandler.blockKey(titaniumTintedGlass));

        provider.addTag(MINEABLE_PICKAXE)
            .add(AgoaTagsHandler.blockKey(titaniumBlock))
            .add(AgoaTagsHandler.blockKey(titaniumBudding))
            .add(AgoaTagsHandler.blockKey(titaniumCluster))
            .add(AgoaTagsHandler.blockKey(titaniumSmallBud))
            .add(AgoaTagsHandler.blockKey(titaniumMediumBud))
            .add(AgoaTagsHandler.blockKey(titaniumLargeBud));
    }

    public static void initItem(RegistrumItemTagsProvider provider) {
        GeOreBlockReg titanium = AgoaBlocks.TITANIUM;
        Item titaniumBlock = titanium.getBlock().get().asItem();
        Item titaniumBudding = titanium.getBudding().get().asItem();
        Item titaniumCluster = titanium.getCluster().get().asItem();
        Item titaniumSmallBud = titanium.getSmallBud().get().asItem();
        Item titaniumMediumBud = titanium.getMediumBud().get().asItem();
        Item titaniumLargeBud = titanium.getLargeBud().get().asItem();
        Item titaniumShard = titanium.getShard().get();
        Item titaniumTintedGlass = titanium.getTintedGlass().get().asItem();

        provider.addTag(GEORE_BLOCKS_TITANIUM).add(AgoaTagsHandler.itemKey(titaniumBlock));
        provider.addTag(GEORE_BLOCKS).addTag(GEORE_BLOCKS_TITANIUM);
        provider.addTag(GEORE_BUDDING).add(AgoaTagsHandler.itemKey(titaniumBudding));
        provider.addTag(GEORE_CLUSTERS_TITANIUM_ITEM).add(AgoaTagsHandler.itemKey(titaniumCluster));
        provider.addTag(GEORE_CLUSTERS).addTag(GEORE_CLUSTERS_TITANIUM_ITEM);
        provider.addTag(GEORE_LARGE_BUDS_TITANIUM).add(AgoaTagsHandler.itemKey(titaniumLargeBud));
        provider.addTag(GEORE_LARGE_BUDS).addTag(GEORE_LARGE_BUDS_TITANIUM);
        provider.addTag(GEORE_MEDIUM_BUDS_TITANIUM).add(AgoaTagsHandler.itemKey(titaniumMediumBud));
        provider.addTag(GEORE_MEDIUM_BUDS).addTag(GEORE_MEDIUM_BUDS_TITANIUM);
        provider.addTag(GEORE_SHARDS_TITANIUM).add(AgoaTagsHandler.itemKey(titaniumShard));
        provider.addTag(GEORE_SHARDS).addTag(GEORE_SHARDS_TITANIUM);
        provider.addTag(GEORE_SMALL_BUDS_TITANIUM).add(AgoaTagsHandler.itemKey(titaniumSmallBud));
        provider.addTag(GEORE_SMALL_BUDS).addTag(GEORE_SMALL_BUDS_TITANIUM);
        provider.addTag(GEORE_STORAGE_BLOCKS_TITANIUM_ITEM).add(AgoaTagsHandler.itemKey(titaniumBlock));

        provider.addTag(COMMON_BUDDING_BLOCKS_ITEM).add(AgoaTagsHandler.itemKey(titaniumBudding));
        provider.addTag(COMMON_BUDS_ITEM)
            .addTag(GEORE_SMALL_BUDS_TITANIUM)
            .addTag(GEORE_MEDIUM_BUDS_TITANIUM)
            .addTag(GEORE_LARGE_BUDS_TITANIUM);
        provider.addTag(COMMON_CLUSTERS_ITEM).addTag(GEORE_CLUSTERS_TITANIUM_ITEM);
        provider.addTag(COMMON_TINTED_GLASS_BLOCKS_ITEM).add(AgoaTagsHandler.itemKey(titaniumTintedGlass));
    }

    private static TagKey<Block> blockTag(String namespace, String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    private static TagKey<Item> itemTag(String namespace, String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    private static ResourceKey<Block> blockKey(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
    }

    private static ResourceKey<Item> itemKey(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow();
    }
}

