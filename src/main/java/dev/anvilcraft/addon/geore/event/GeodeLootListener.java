package dev.anvilcraft.addon.geore.event;

import dev.anvilcraft.addon.geore.AnvilCraftGeOreAddition;
import dev.anvilcraft.addon.geore.item.GeodeItem;
import dev.anvilcraft.addon.geore.registry.ModGeodes;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.LootTableLoadEvent;

@EventBusSubscriber(modid = AnvilCraftGeOreAddition.MOD_ID)
public final class GeodeLootListener {
    private GeodeLootListener() {
    }

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        ItemEntry<GeodeItem> entry = ModGeodes.dropFor(event.getName());
        if (entry == null) {
            return;
        }
        event.getTable().addPool(LootPool.lootPool()
            .setRolls(ConstantValue.exactly(1))
            .add(LootItem.lootTableItem(entry.get())
                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
            .when(ExplosionCondition.survivesExplosion())
            .build());
    }
}
