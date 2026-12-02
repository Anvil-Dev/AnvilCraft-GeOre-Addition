package dev.anvilcraft.addon.geore.api;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.MapColor;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

/**
 * GeOre 晶洞类型的扩展入口。
 *
 * <p>该类型向第三方模组开放新增 GeOre 材料的能力。登记结果由本模组在运行时合并到 GeOre 的晶洞类型列表，
 * 未调用时不影响 GeOre 的默认行为。
 */
public final class GeOreIntegrationApi {
    private static final List<GeOreBlockReg> EXTRA_GEODE_TYPES = new CopyOnWriteArrayList<>();

    private GeOreIntegrationApi() {
    }

    /**
     * 注册一种新的 GeOre 晶洞材料，并返回可用于后续逻辑的注册结果。
     *
     * <p>必须在模组构造阶段、GeOre 的注册事件触发前调用，否则方块与物品不会进入注册表。
     *
     * @param name 材料名称，用于拼接 {@code geore:<name>_block} 等注册名
     * @param color 方块地图颜色
     * @param shard 碎片物品供应器
     * @param spyglassColor 望远镜染色颜色的 RGB 值
     * @return 新注册的 GeOre 材料
     */
    public static GeOreBlockReg registerGeodeType(
        String name,
        MapColor color,
        Function<Item.Properties, ? extends Item> shard,
        int spyglassColor
    ) {
        if (!name.matches("[a-z0-9_]+")) {
            throw new IllegalArgumentException("name must match [a-z0-9_]+");
        }
        boolean duplicate = GeOreRegistry.getGeOres().stream()
            .anyMatch(reg -> reg.getName().equals(name));
        if (duplicate) {
            throw new IllegalArgumentException("geode type already registered: " + name);
        }
        GeOreBlockReg reg = new GeOreBlockReg(name, color, shard, spyglassColor);
        GeOreIntegrationApi.EXTRA_GEODE_TYPES.add(reg);
        return reg;
    }

    /**
     * 返回由本模组追加的 GeOre 晶洞类型。
     *
     * @return 不可变的追加类型列表
     */
    public static List<GeOreBlockReg> getExtraGeodeTypes() {
        return Collections.unmodifiableList(GeOreIntegrationApi.EXTRA_GEODE_TYPES);
    }
}
