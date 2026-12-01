package dev.anvilcraft.addon.geore.event;

import dev.anvilcraft.addon.geore.AnvilCraftGeOreAddition;
import dev.anvilcraft.addon.geore.api.GeOreIntegrationApi;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.LootTableLoadEvent;

@EventBusSubscriber(modid = AnvilCraftGeOreAddition.MOD_ID)
public final class LootTableEventListener {
    private LootTableEventListener() {
    }

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        GeOreIntegrationApi.LootEntry entry = GeOreIntegrationApi.getBuddingLoot(event.getName());
        if (entry == null) {
            return;
        }
        event.getTable().addPool(LootPool.lootPool()
            .setRolls(ConstantValue.exactly(1))
            .add(LootItem.lootTableItem(entry.item())
                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(entry.count()))))
            .when(ExplosionCondition.survivesExplosion())
            .build());
    }
}
