package dev.anvilcraft.addon.geore.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * 为 GeOre 命名空间生成钛晶相关方块、物品模型。
 *
 * <p>GeOre 的数据生成器只认识内置材料，运行时追加的钛晶无法由 GeOre 自己生成资源，因此由本模组补齐。
 */
public final class GeOreModelProvider implements DataProvider {
    private static final String NAMESPACE = "geore";
    private final PackOutput output;
    private final List<CompletableFuture<?>> writes = new ArrayList<>();
    private CachedOutput cache;

    public GeOreModelProvider(PackOutput output) {
        this.output = output;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        this.cache = cache;
        this.generateBlockstates();
        this.generateBlockModels();
        this.generateItemModels();
        return CompletableFuture.allOf(this.writes.toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return "GeOre titanium models";
    }

    private void generateBlockstates() {
        this.save("blockstates", "titanium_block", simpleBlockstate("titanium_block"));
        this.save("blockstates", "budding_titanium", simpleBlockstate("budding_titanium"));
        this.save("blockstates", "titanium_tinted_glass", simpleBlockstate("titanium_tinted_glass"));
        this.save("blockstates", "small_titanium_bud", facingBlockstate("small_titanium_bud"));
        this.save("blockstates", "medium_titanium_bud", facingBlockstate("medium_titanium_bud"));
        this.save("blockstates", "large_titanium_bud", facingBlockstate("large_titanium_bud"));
        this.save("blockstates", "titanium_cluster", facingBlockstate("titanium_cluster"));
    }

    private void generateBlockModels() {
        this.save("models/block", "titanium_block", cubeAll("titanium_block"));
        this.save("models/block", "budding_titanium", cubeAll("budding_titanium"));
        this.save("models/block", "small_titanium_bud", cross("small_titanium_bud"));
        this.save("models/block", "medium_titanium_bud", cross("medium_titanium_bud"));
        this.save("models/block", "large_titanium_bud", cross("large_titanium_bud"));
        this.save("models/block", "titanium_cluster", cross("titanium_cluster"));
        JsonObject tintedGlass = cubeAll("titanium_tinted_glass");
        tintedGlass.addProperty("render_type", "minecraft:translucent");
        this.save("models/block", "titanium_tinted_glass", tintedGlass);
    }

    private void generateItemModels() {
        this.save("models/item", "titanium_block", parent("geore:block/titanium_block"));
        this.save("models/item", "budding_titanium", parent("geore:block/budding_titanium"));
        this.save("models/item", "titanium_tinted_glass", parent("geore:block/titanium_tinted_glass"));
        this.save("models/item", "small_titanium_bud", budItem("small_titanium_bud", 7, true));
        this.save("models/item", "medium_titanium_bud", budItem("medium_titanium_bud", 6, false));
        this.save("models/item", "large_titanium_bud", budItem("large_titanium_bud", 4, false));
        this.save("models/item", "titanium_cluster", clusterItem());
        this.save("models/item", "titanium_shard", generated("geore:item/titanium_shard"));
        this.save("models/item", "titanium_spyglass_gui", spyglassGui());
        this.save("models/item", "titanium_spyglass_in_hand", spyglassInHand());
        this.save("models/item", "titanium_spyglass", spyglass());
    }

    private JsonObject simpleBlockstate(String model) {
        JsonObject variants = new JsonObject();
        JsonObject variant = new JsonObject();
        variant.addProperty("model", NAMESPACE + ":block/" + model);
        variants.add("", variant);
        JsonObject json = new JsonObject();
        json.add("variants", variants);
        return json;
    }

    private JsonObject facingBlockstate(String model) {
        JsonObject variants = new JsonObject();
        variants.add("facing=down", facingVariant(model, 180, 0));
        variants.add("facing=east", facingVariant(model, 90, 90));
        variants.add("facing=north", facingVariant(model, 90, 0));
        variants.add("facing=south", facingVariant(model, 90, 180));
        variants.add("facing=up", facingVariant(model, 0, 0));
        variants.add("facing=west", facingVariant(model, 90, 270));
        JsonObject json = new JsonObject();
        json.add("variants", variants);
        return json;
    }

    private JsonObject facingVariant(String model, int x, int y) {
        JsonObject variant = new JsonObject();
        variant.addProperty("model", NAMESPACE + ":block/" + model);
        if (x != 0) {
            variant.addProperty("x", x);
        }
        if (y != 0) {
            variant.addProperty("y", y);
        }
        return variant;
    }

    private JsonObject cubeAll(String texture) {
        JsonObject textures = new JsonObject();
        textures.addProperty("all", NAMESPACE + ":block/" + texture);
        JsonObject json = parent("minecraft:block/cube_all");
        json.add("textures", textures);
        return json;
    }

    private JsonObject cross(String texture) {
        JsonObject textures = new JsonObject();
        textures.addProperty("cross", NAMESPACE + ":block/" + texture);
        JsonObject json = parent("minecraft:block/cross");
        json.addProperty("render_type", "minecraft:cutout");
        json.add("textures", textures);
        return json;
    }

    private JsonObject budItem(String texture, int fixedY, boolean thirdPerson) {
        JsonObject textures = new JsonObject();
        textures.addProperty("layer0", NAMESPACE + ":block/" + texture);
        JsonObject json = parent("minecraft:item/amethyst_bud");
        json.add("textures", textures);
        JsonObject display = new JsonObject();
        display.add("fixed", translation(0, fixedY, 0));
        if (thirdPerson) {
            JsonObject third = new JsonObject();
            third.add("rotation", array(0, -90, 25));
            third.add("translation", array(0, 6, 0));
            third.add("scale", array(0.68, 0.68, 0.68));
            display.add("thirdperson_righthand", third);
        }
        json.add("display", display);
        return json;
    }

    private JsonObject clusterItem() {
        JsonObject textures = new JsonObject();
        textures.addProperty("layer0", NAMESPACE + ":block/titanium_cluster");
        JsonObject display = new JsonObject();
        display.add("head", translation(0, 14, -5));
        JsonObject json = parent("minecraft:item/generated");
        json.add("display", display);
        json.add("textures", textures);
        return json;
    }

    private JsonObject generated(String texture) {
        JsonObject textures = new JsonObject();
        textures.addProperty("layer0", texture);
        JsonObject json = parent("minecraft:item/generated");
        json.add("textures", textures);
        return json;
    }

    private JsonObject spyglassGui() {
        JsonObject textures = new JsonObject();
        textures.addProperty("layer0", NAMESPACE + ":item/titanium_spyglass");
        JsonObject json = parent("minecraft:item/spyglass");
        json.add("textures", textures);
        return json;
    }

    private JsonObject spyglassInHand() {
        JsonObject textures = new JsonObject();
        textures.addProperty("spyglass", NAMESPACE + ":item/titanium_spyglass_model");
        JsonObject json = parent("minecraft:item/spyglass_in_hand");
        json.add("textures", textures);
        return json;
    }

    private JsonObject spyglass() {
        JsonObject base = parent("geore:item/titanium_spyglass_in_hand");
        JsonObject gui = parent("geore:item/titanium_spyglass_gui");
        JsonObject perspectives = new JsonObject();
        perspectives.add("fixed", gui);
        perspectives.add("ground", gui);
        perspectives.add("gui", gui);
        JsonObject json = parent("neoforge:item/default");
        json.add("base", base);
        json.addProperty("loader", "neoforge:separate_transforms");
        json.add("perspectives", perspectives);
        return json;
    }

    private JsonObject translation(int x, int y, int z) {
        JsonObject json = new JsonObject();
        json.add("translation", array(x, y, z));
        return json;
    }

    private JsonArray array(Number... values) {
        JsonArray array = new JsonArray();
        for (Number value : values) {
            array.add(value);
        }
        return array;
    }

    private JsonObject parent(String parent) {
        JsonObject json = new JsonObject();
        json.addProperty("parent", parent);
        return json;
    }

    private void save(String kind, String name, JsonObject json) {
        Path path = this.output.createPathProvider(PackOutput.Target.RESOURCE_PACK, kind)
            .json(ResourceLocation.fromNamespaceAndPath(NAMESPACE, name));
        this.writes.add(DataProvider.saveStable(this.cache, json, path));
    }
}
