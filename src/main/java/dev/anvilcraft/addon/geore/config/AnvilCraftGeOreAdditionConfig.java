package dev.anvilcraft.addon.geore.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class AnvilCraftGeOreAdditionConfig {
    private static final ModConfigSpec.BooleanValue GEODE_ITEM_INTEGRATION;
    public static final ModConfigSpec SPEC;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        GEODE_ITEM_INTEGRATION = builder
            .comment("启用铁砧工艺晶洞物品集成：GeOre 母岩被挖掘时掉落 anvilcraft:geode，并让该物品识别 GeOre 晶洞方块。默认关闭，客户端与服务端都需开启，修改后重启生效。")
            .define("enableAnvilCraftGeodeItemIntegration", false);
        SPEC = builder.build();
    }

    private AnvilCraftGeOreAdditionConfig() {
    }

    public static boolean geodeItemIntegrationEnabled() {
        return GEODE_ITEM_INTEGRATION.get();
    }
}
