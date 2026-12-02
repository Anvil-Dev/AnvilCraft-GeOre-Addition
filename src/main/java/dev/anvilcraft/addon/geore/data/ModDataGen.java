package dev.anvilcraft.addon.geore.data;

import com.shynieke.geore.registry.GeOreBlockReg;
import dev.anvilcraft.addon.geore.AnvilCraftGeOreAddition;
import dev.anvilcraft.addon.geore.registry.ModGeodes;
import dev.anvilcraft.addon.geore.registry.ModItems;
import dev.anvilcraft.addon.geore.registry.ModRegistries;
import dev.anvilcraft.lib.v2.registrum.providers.ProviderType;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = AnvilCraftGeOreAddition.MOD_ID)
public final class ModDataGen {
    private ModDataGen() {
    }

    public static void init() {
        ModRegistries.REGISTRUM.addDataGenerator(ProviderType.BLOCK_TAGS, ModDataGen::blockTags);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        event.getGenerator().addProvider(
            event.includeClient(),
            new GeOreModelProvider(event.getGenerator().getPackOutput())
        );
    }

    private static void blockTags(RegistrumTagsProvider.IntrinsicImpl<Block> provider) {
        for (ModItems.GeodeType type : ModItems.GEODES.values()) {
            GeOreBlockReg reg = ModGeodes.geore(type.material().name());
            provider.addTag(type.blocks()).add(reg.getBlock().get(), reg.getBudding().get());
        }
    }
}
