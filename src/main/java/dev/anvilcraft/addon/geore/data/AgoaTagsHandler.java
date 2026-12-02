package dev.anvilcraft.addon.geore.data;

import com.shynieke.geore.registry.GeOreBlockReg;
import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.addon.geore.init.AgoaGeodes;
import dev.anvilcraft.addon.geore.init.AgoaItems;
import dev.anvilcraft.addon.geore.item.GeodeItem;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumTagsProvider;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import java.util.Map;

public class AgoaTagsHandler {
    public static void initBlock(RegistrumTagsProvider<Block> provider) {
        for (Map.Entry<String, ItemEntry<GeodeItem>> type : AgoaItems.GEODES.entrySet()) {
            String name = type.getKey();
            GeOreBlockReg reg = AgoaGeodes.geore(name);
            TagKey<Block> blocks = TagKey.create(Registries.BLOCK, AncGeOreAddon.of("geores/" + name));
            provider.rawBuilder(blocks)
                .addElement(reg.getBlock().getId())
                .addElement(reg.getBudding().getId());
        }
    }
}
