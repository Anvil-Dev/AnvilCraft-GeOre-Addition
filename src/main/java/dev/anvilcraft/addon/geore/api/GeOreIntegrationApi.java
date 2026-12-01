package dev.anvilcraft.addon.geore.api;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jspecify.annotations.Nullable;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

/**
 * GeOre 的可选扩展入口。
 *
 * <p>该类型向第三方模组开放三种能力：注册新的 GeOre 晶洞材料、为母岩追加晶洞物品掉落、把额外方块登记为
 * 铁砧工艺晶洞物品可识别的目标。所有登记结果都由本模组在运行时合并到 GeOre 与铁砧工艺的现有流程中，不改变
 * 未调用这些方法的默认行为。
 */
public final class GeOreIntegrationApi {
    private static final List<GeOreBlockReg> EXTRA_GEODE_TYPES = new CopyOnWriteArrayList<>();
    private static final Map<Identifier, LootEntry> BUDDING_LOOT = new ConcurrentHashMap<>();
    private static final Set<Identifier> DETECTABLE_BLOCKS = ConcurrentHashMap.newKeySet();

    private GeOreIntegrationApi() {
    }

    /**
     * 注册一种新的 GeOre 晶洞材料，并返回可用于后续逻辑的注册结果。
     *
     * <p>必须在模组构造阶段、GeOre 的注册事件触发前调用，否则方块与物品不会进入注册表。
     *
     * @param name 材料名称，用于拼接 {@code geore:<name>_block} 等注册名
     * @param color 方块地图颜色
     * @param shard 碎片物品工厂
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
        EXTRA_GEODE_TYPES.add(reg);
        return reg;
    }

    /**
     * 为指定母岩的掉落表追加晶洞物品。
     *
     * <p>掉落池在战利品表加载阶段追加，母岩必须已注册战利品表。同一母岩重复登记时，后一次覆盖前一次。
     *
     * @param budding 母岩方块
     * @param item 追加掉落的物品
     * @param count 每次掉落的数量，必须为正数
     */
    public static void registerBuddingLoot(Block budding, ItemLike item, int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("count must be positive");
        }
        ResourceKey<LootTable> lootTable = budding.getLootTable()
            .orElseThrow(() -> new IllegalArgumentException("block has no loot table"));
        BUDDING_LOOT.put(lootTable.identifier(), new LootEntry(item, count));
    }

    /**
     * 登记一种可被铁砧工艺晶洞物品识别的方块。
     *
     * @param block 目标方块，必须已完成注册
     */
    public static void registerDetectableBlock(Block block) {
        Identifier id = Objects.requireNonNull(
            BuiltInRegistries.BLOCK.getKey(block),
            "block is not registered: " + block
        );
        DETECTABLE_BLOCKS.add(id);
    }

    /**
     * 查询方块是否已被登记为铁砧工艺晶洞物品的探测目标。
     *
     * @param state 待查询的方块状态
     * @return 已登记返回 {@code true}
     */
    public static boolean isDetectableBlock(BlockState state) {
        return DETECTABLE_BLOCKS.contains(BuiltInRegistries.BLOCK.getKey(state.getBlock()));
    }

    /**
     * 返回本模组追加的 GeOre 材料，供 GeOre 的晶洞列表合并。
     *
     * @return 只读的追加材料列表
     */
    public static List<GeOreBlockReg> getExtraGeodeTypes() {
        return Collections.unmodifiableList(EXTRA_GEODE_TYPES);
    }

    /**
     * 按战利品表 ID 查询母岩的追加掉落。
     *
     * @param tableId 战利品表 ID
     * @return 未登记时返回 {@code null}
     */
    public static @Nullable LootEntry getBuddingLoot(Identifier tableId) {
        return BUDDING_LOOT.get(tableId);
    }

    /**
     * 母岩追加掉落的物品与数量。
     *
     * @param item 掉落物品
     * @param count 掉落数量
     */
    public record LootEntry(ItemLike item, int count) {
    }
}
