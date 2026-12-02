package dev.anvilcraft.addon.geore.registry;

import dev.anvilcraft.addon.geore.AnvilCraftGeOreAddition;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class ModTags {
    public static final TagKey<Block> BROKEN_CRYSTALS_CORNER = create("broken_crystals_corner");

    private ModTags() {
    }

    public static TagKey<Block> geode(String name) {
        return create("geodes/" + name);
    }

    private static TagKey<Block> create(String path) {
        return TagKey.create(
            Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(AnvilCraftGeOreAddition.MOD_ID, path)
        );
    }
}
