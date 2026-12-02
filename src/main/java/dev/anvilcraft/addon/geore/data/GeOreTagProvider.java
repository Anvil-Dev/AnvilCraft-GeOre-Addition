package dev.anvilcraft.addon.geore.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.anvilcraft.addon.geore.registry.ModItems;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * 为每种 GeOre 母岩生成晶洞探测方块标签。
 *
 * <p>GeOre 的晶洞结构核心是材料方块与母岩，二者任一存在即可被对应的晶洞物品定位。
 */
public final class GeOreTagProvider implements DataProvider {
    private static final String NAMESPACE = "anvilcraft_geore_addition";
    private final PackOutput output;
    private final List<CompletableFuture<?>> writes = new ArrayList<>();
    private CachedOutput cache;

    public GeOreTagProvider(PackOutput output) {
        this.output = output;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        this.cache = cache;
        PackOutput.PathProvider provider = this.output.createPathProvider(
            PackOutput.Target.DATA_PACK,
            "tags/block"
        );
        for (ModItems.GeodeType type : ModItems.GEODES.values()) {
            String name = type.material().name();
            JsonArray values = new JsonArray();
            values.add("geore:" + name + "_block");
            values.add("geore:budding_" + name);
            JsonObject json = new JsonObject();
            json.add("values", values);
            Path path = provider.json(Identifier.fromNamespaceAndPath(NAMESPACE, "geodes/" + name));
            this.writes.add(DataProvider.saveStable(this.cache, json, path));
        }
        return CompletableFuture.allOf(this.writes.toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return "GeOre geode block tags";
    }
}
