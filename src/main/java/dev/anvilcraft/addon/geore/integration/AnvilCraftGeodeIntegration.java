package dev.anvilcraft.addon.geore.integration;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import dev.anvilcraft.addon.geore.api.GeOreIntegrationApi;
import dev.anvilcraft.addon.geore.config.AnvilCraftGeOreAdditionConfig;
import dev.dubhe.anvilcraft.init.item.ModItems;

public final class AnvilCraftGeodeIntegration {
    private AnvilCraftGeodeIntegration() {
    }

    /**
     * 按配置启用可选的铁砧工艺晶洞物品集成。
     *
     * <p>集成开启时，所有已注册 GeOre 晶洞方块都会成为晶洞物品的探测目标，母岩掉落表会追加晶洞物品。
     */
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
