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
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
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
    private static final TagKey<Item> GEORE_SPYGLASSES = AgoaTagsHandler.itemTag("geore", "spyglasses");
    private static final TagKey<Item> GEORE_STORAGE_BLOCKS_TITANIUM_ITEM =
        AgoaTagsHandler.itemTag("geore", "storage_blocks/geore_titanium");
    private static final TagKey<Item> COMMON_BUDDING_BLOCKS_ITEM = AgoaTagsHandler.itemTag("c", "budding_blocks");
    private static final TagKey<Item> COMMON_BUDS_ITEM = AgoaTagsHandler.itemTag("c", "buds");
    private static final TagKey<Item> COMMON_CLUSTERS_ITEM = AgoaTagsHandler.itemTag("c", "clusters");
    private static final TagKey<Item> COMMON_TINTED_GLASS_BLOCKS_ITEM =
        AgoaTagsHandler.itemTag("c", "glass_blocks/tinted");

    public static void initBlock(RegistrumTagsProvider.Intrinsic<Block> provider) {
        for (Map.Entry<String, ItemEntry<GeodeItem>> type : AgoaItems.GEODES.entrySet()) {
            String name = type.getKey();
            GeOreBlockReg reg = AgoaGeodes.geore(name);
            TagKey<Block> blocks = TagKey.create(Registries.BLOCK, AncGeOreAddon.of("geores/" + name));
            provider.rawBuilder(blocks)
                .addElement(reg.getBlock().getId())
                .addElement(reg.getBudding().getId());
        }

        GeOreBlockReg titanium = AgoaBlocks.TITANIUM;
        Block titaniumBlock = titanium.getBlock().get();
        Block titaniumBudding = titanium.getBudding().get();
        Block titaniumCluster = titanium.getCluster().get();
        Block titaniumSmallBud = titanium.getSmallBud().get();
        Block titaniumMediumBud = titanium.getMediumBud().get();
        Block titaniumLargeBud = titanium.getLargeBud().get();
        Block titaniumTintedGlass = titanium.getTintedGlass().get();

        provider.tag(ANVILCRAFT_BROKEN_CRYSTALS_CLUSTERS)
            .addAll(GeOreRegistry.getGeOres().stream().map(material -> (Block) material.getCluster().get()).toList());

        provider.tag(BROKEN_CRYSTALS_CORNER)
            .addAll(GeOreRegistry.getGeOres().stream().map(material -> (Block) material.getBlock().get()).toList())
            .add(ModBlocks.ZINC_BLOCK.get())
            .add(ModBlocks.TIN_BLOCK.get())
            .add(ModBlocks.TITANIUM_BLOCK.get())
            .add(ModBlocks.TUNGSTEN_BLOCK.get())
            .add(ModBlocks.LEAD_BLOCK.get())
            .add(ModBlocks.SILVER_BLOCK.get())
            .add(ModBlocks.URANIUM_BLOCK.get())
            .add(Blocks.AMETHYST_BLOCK);

        provider.tag(GEORE_BUDDING_GEORE).add(titaniumBudding);
        provider.tag(GEORE_BUDS_TITANIUM)
            .add(titaniumSmallBud)
            .add(titaniumMediumBud)
            .add(titaniumLargeBud);
        provider.tag(GEORE_CLUSTERS_TITANIUM).add(titaniumCluster);
        provider.tag(GEORE_STORAGE_BLOCKS_TITANIUM).add(titaniumBlock);

        provider.tag(COMMON_BUDDING_BLOCKS).add(titaniumBudding);
        provider.tag(COMMON_BUDS).addTag(GEORE_BUDS_TITANIUM);
        provider.tag(COMMON_CLUSTERS).addTag(GEORE_CLUSTERS_TITANIUM);
        provider.tag(COMMON_TINTED_GLASS_BLOCKS).add(titaniumTintedGlass);

        provider.tag(MINEABLE_PICKAXE)
            .add(titaniumBlock)
            .add(titaniumBudding)
            .add(titaniumCluster)
            .add(titaniumSmallBud)
            .add(titaniumMediumBud)
            .add(titaniumLargeBud);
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
        Item titaniumSpyglass = titanium.getSpyglass().get();
        Item titaniumTintedGlass = titanium.getTintedGlass().get().asItem();

        provider.tag(GEORE_BLOCKS_TITANIUM).add(titaniumBlock);
        provider.tag(GEORE_BLOCKS).addTag(GEORE_BLOCKS_TITANIUM);
        provider.tag(GEORE_BUDDING).add(titaniumBudding);
        provider.tag(GEORE_CLUSTERS_TITANIUM_ITEM).add(titaniumCluster);
        provider.tag(GEORE_CLUSTERS).addTag(GEORE_CLUSTERS_TITANIUM_ITEM);
        provider.tag(GEORE_LARGE_BUDS_TITANIUM).add(titaniumLargeBud);
        provider.tag(GEORE_LARGE_BUDS).addTag(GEORE_LARGE_BUDS_TITANIUM);
        provider.tag(GEORE_MEDIUM_BUDS_TITANIUM).add(titaniumMediumBud);
        provider.tag(GEORE_MEDIUM_BUDS).addTag(GEORE_MEDIUM_BUDS_TITANIUM);
        provider.tag(GEORE_SHARDS_TITANIUM).add(titaniumShard);
        provider.tag(GEORE_SHARDS).addTag(GEORE_SHARDS_TITANIUM);
        provider.tag(GEORE_SMALL_BUDS_TITANIUM).add(titaniumSmallBud);
        provider.tag(GEORE_SMALL_BUDS).addTag(GEORE_SMALL_BUDS_TITANIUM);
        provider.tag(GEORE_SPYGLASSES).add(titaniumSpyglass);
        provider.tag(GEORE_STORAGE_BLOCKS_TITANIUM_ITEM).add(titaniumBlock);

        provider.tag(COMMON_BUDDING_BLOCKS_ITEM).add(titaniumBudding);
        provider.tag(COMMON_BUDS_ITEM)
            .addTag(GEORE_SMALL_BUDS_TITANIUM)
            .addTag(GEORE_MEDIUM_BUDS_TITANIUM)
            .addTag(GEORE_LARGE_BUDS_TITANIUM);
        provider.tag(COMMON_CLUSTERS_ITEM).addTag(GEORE_CLUSTERS_TITANIUM_ITEM);
        provider.tag(COMMON_TINTED_GLASS_BLOCKS_ITEM).add(titaniumTintedGlass);
    }

    private static TagKey<Block> blockTag(String namespace, String path) {
        return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(namespace, path));
    }

    private static TagKey<Item> itemTag(String namespace, String path) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(namespace, path));
    }
}

