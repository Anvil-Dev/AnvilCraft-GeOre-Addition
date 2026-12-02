package dev.anvilcraft.addon.geore.data;

import com.shynieke.geore.registry.GeOreBlockReg;
import dev.anvilcraft.addon.geore.init.AgoaBlocks;
import dev.anvilcraft.lib.v2.registrum.providers.loot.RegistrumLootTableProvider;
import net.minecraft.advancements.criterion.DataComponentMatchers;
import net.minecraft.advancements.criterion.EnchantmentPredicate;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.advancements.criterion.MinMaxBounds;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.predicates.DataComponentPredicates;
import net.minecraft.core.component.predicates.EnchantmentsPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.ApplyExplosionDecay;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.List;
import java.util.function.BiConsumer;

public final class AgoaLootHandler {
    private AgoaLootHandler() {
    }

    public static void init(RegistrumLootTableProvider provider) {
        provider.addLootAction(
            LootContextParamSets.BLOCK,
            output -> AgoaLootHandler.addTables(output, provider.getProvider())
        );
    }

    private static void addTables(
        BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output,
        HolderLookup.Provider registries
    ) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = registries.lookupOrThrow(Registries.ENCHANTMENT);
        HolderGetter<Item> items = registries.lookupOrThrow(Registries.ITEM);
        LootItemCondition.Builder silkTouch = AgoaLootHandler.silkTouch(enchantments);

        GeOreBlockReg titanium = AgoaBlocks.TITANIUM;
        Block block = titanium.getBlock().get();
        Block cluster = titanium.getCluster().get();
        Item shard = titanium.getShard().get();

        output.accept(titanium.getBudding().get().getLootTable().orElseThrow(), LootTable.lootTable());
        output.accept(block.getLootTable().orElseThrow(), LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(block))
                .when(ExplosionCondition.survivesExplosion())));
        output.accept(titanium.getTintedGlass().get().getLootTable().orElseThrow(), LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(titanium.getTintedGlass().get()))
                .when(ExplosionCondition.survivesExplosion())));

        for (Block bud : List.of(
            titanium.getSmallBud().get(),
            titanium.getMediumBud().get(),
            titanium.getLargeBud().get()
        )) {
            output.accept(bud.getLootTable().orElseThrow(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                    .when(silkTouch)
                    .setRolls(ConstantValue.exactly(1))
                    .add(LootItem.lootTableItem(bud))));
        }

        output.accept(cluster.getLootTable().orElseThrow(), LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(cluster)
                    .when(silkTouch)
                    .otherwise(AgoaLootHandler.clusterDrops(shard, items, enchantments)))));
    }

    private static LootPoolEntryContainer.Builder<?> clusterDrops(
        Item shard,
        HolderGetter<Item> items,
        HolderLookup.RegistryLookup<Enchantment> enchantments
    ) {
        return LootItem.lootTableItem(shard)
            .apply(SetItemCountFunction.setCount(ConstantValue.exactly(4)))
            .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
            .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(items, ItemTags.CLUSTER_MAX_HARVESTABLES)))
            .otherwise(LootItem.lootTableItem(shard)
                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(2)))
                .apply(ApplyExplosionDecay.explosionDecay()));
    }

    private static LootItemCondition.Builder silkTouch(HolderLookup.RegistryLookup<Enchantment> enchantments) {
        return MatchTool.toolMatches(ItemPredicate.Builder.item().withComponents(
            DataComponentMatchers.Builder.components()
                .partial(
                    DataComponentPredicates.ENCHANTMENTS,
                    EnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate(
                        enchantments.getOrThrow(Enchantments.SILK_TOUCH),
                        MinMaxBounds.Ints.atLeast(1)
                    )))
                )
                .build()
        ));
    }
}

