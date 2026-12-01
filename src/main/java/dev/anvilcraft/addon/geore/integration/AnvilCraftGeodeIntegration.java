package dev.anvilcraft.addon.geore.integration;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import dev.anvilcraft.addon.geore.api.GeOreIntegrationApi;
import dev.anvilcraft.addon.geore.config.AnvilCraftGeOreAdditionConfig;
import dev.dubhe.anvilcraft.init.item.ModItems;

public final class AnvilCraftGeodeIntegration {
    private AnvilCraftGeodeIntegration() {
    }

    public static void register() {
        if (!AnvilCraftGeOreAdditionConfig.geodeItemIntegrationEnabled()) {
            return;
        }
        for (GeOreBlockReg reg : GeOreRegistry.getGeOres()) {
            GeOreIntegrationApi.registerDetectableBlock(reg.getBlock().get());
            GeOreIntegrationApi.registerDetectableBlock(reg.getBudding().get());
            GeOreIntegrationApi.registerBuddingLoot(reg.getBudding().get(), ModItems.GEODE.get(), 1);
        }
    }
}
