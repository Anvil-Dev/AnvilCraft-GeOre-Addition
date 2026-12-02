package dev.anvilcraft.addon.geore.data;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.init.AgoaBlocks;
import dev.anvilcraft.lib.v2.registrum.providers.generators.RegistrumRecipeProvider;
import dev.dubhe.anvilcraft.init.item.ModItems;
import dev.dubhe.anvilcraft.recipe.anvil.wrap.SuperHeatingRecipe;
import dev.dubhe.anvilcraft.recipe.anvil.wrap.UnpackRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import java.util.HashMap;
import java.util.Map;

public final class AgoaRecipeHandler {
    private static final Map<String, ItemLike> SHARD_INGOTS = new HashMap<>();

    static {
        AgoaRecipeHandler.SHARD_INGOTS.put("copper", Items.COPPER_INGOT);
        AgoaRecipeHandler.SHARD_INGOTS.put("gold", Items.GOLD_INGOT);
        AgoaRecipeHandler.SHARD_INGOTS.put("iron", Items.IRON_INGOT);
        AgoaRecipeHandler.SHARD_INGOTS.put("lead", ModItems.LEAD_INGOT);
        AgoaRecipeHandler.SHARD_INGOTS.put("silver", ModItems.SILVER_INGOT);
        AgoaRecipeHandler.SHARD_INGOTS.put("tin", ModItems.TIN_INGOT);
        AgoaRecipeHandler.SHARD_INGOTS.put("titanium", ModItems.TITANIUM_INGOT);
        AgoaRecipeHandler.SHARD_INGOTS.put("tungsten", ModItems.TUNGSTEN_INGOT);
        AgoaRecipeHandler.SHARD_INGOTS.put("uranium", ModItems.URANIUM_INGOT);
        AgoaRecipeHandler.SHARD_INGOTS.put("zinc", ModItems.ZINC_INGOT);
    }

    private AgoaRecipeHandler() {
    }

    public static void init(RegistrumRecipeProvider provider) {
        AgoaRecipeHandler.superHeating(provider);
        AgoaRecipeHandler.unpack(provider);
        AgoaRecipeHandler.vanilla(provider);
    }

    private static void superHeating(RegistrumRecipeProvider provider) {
        for (GeOreBlockReg material : GeOreRegistry.getGeOres()) {
            ItemLike ingot = AgoaRecipeHandler.SHARD_INGOTS.get(material.getName());
            if (ingot == null) {
                continue;
            }
            String name = material.getName();
            SuperHeatingRecipe.builder()
                .requires(material.getShard().get())
                .result(ingot, 2)
                .save(provider, AncGeOreAddon.of("super_heating/" + name + "_shard"));
        }
    }

    private static void unpack(RegistrumRecipeProvider provider) {
        for (GeOreBlockReg material : GeOreRegistry.getGeOres()) {
            String name = material.getName();
            UnpackRecipe.builder()
                .requires(material.getBlock().get())
                .result(material.getShard().get(), 4)
                .save(provider, AncGeOreAddon.of("unpack/" + name + "_block"));
        }
    }

    private static ResourceKey<Recipe<?>> recipeKey(String path) {
        return ResourceKey.create(Registries.RECIPE, AncGeOreAddon.of(path));
    }

    private static void vanilla(RegistrumRecipeProvider provider) {
        GeOreBlockReg titanium = AgoaBlocks.TITANIUM;
        Item shard = titanium.getShard().get();

        ShapedRecipeBuilder.shaped(provider.getItems(), RecipeCategory.BUILDING_BLOCKS, titanium.getBlock().get())
            .define('S', shard)
            .pattern("SS")
            .pattern("SS")
            .unlockedBy("has_titanium_shard", provider.has(shard))
            .save(provider, AgoaRecipeHandler.recipeKey("titanium_block"));

        SimpleCookingRecipeBuilder.smelting(
                Ingredient.of(shard),
                RecipeCategory.MISC,
                CookingBookCategory.MISC,
                ModItems.TITANIUM_INGOT,
                0.7F,
                200
            )
            .unlockedBy("has_titanium_shard", provider.has(shard))
            .save(provider, AgoaRecipeHandler.recipeKey("titanium_ingot_from_smelting_titanium_shard"));

        SimpleCookingRecipeBuilder.blasting(
                Ingredient.of(shard),
                RecipeCategory.MISC,
                CookingBookCategory.MISC,
                ModItems.TITANIUM_INGOT,
                0.7F,
                100
            )
            .unlockedBy("has_titanium_shard", provider.has(shard))
            .save(provider, AgoaRecipeHandler.recipeKey("titanium_ingot_from_blasting_titanium_shard"));

        ShapedRecipeBuilder.shaped(provider.getItems(), RecipeCategory.TOOLS, titanium.getSpyglass().get())
            .define('#', shard)
            .define('X', Items.COPPER_INGOT)
            .pattern(" # ")
            .pattern(" X ")
            .pattern(" X ")
            .unlockedBy("has_titanium_shard", provider.has(shard))
            .save(provider, AgoaRecipeHandler.recipeKey("titanium_spyglass"));

        ShapedRecipeBuilder.shaped(
                provider.getItems(),
                RecipeCategory.BUILDING_BLOCKS,
                titanium.getTintedGlass().get(),
                2
            )
            .define('S', shard)
            .define('G', Items.GLASS)
            .pattern(" S ")
            .pattern("SGS")
            .pattern(" S ")
            .unlockedBy("has_titanium_shard", provider.has(shard))
            .save(provider, AgoaRecipeHandler.recipeKey("titanium_tinted_glass"));
    }
}
