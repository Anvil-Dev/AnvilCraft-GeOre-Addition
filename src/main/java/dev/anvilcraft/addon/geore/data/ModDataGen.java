package dev.anvilcraft.addon.geore.data;

import dev.anvilcraft.addon.geore.AnvilCraftGeOreAddition;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = AnvilCraftGeOreAddition.MOD_ID)
public final class ModDataGen {
    private ModDataGen() {
    }

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.addProvider(new GeOreModelProvider(event.getGenerator().getPackOutput()));
        event.addProvider(new GeOreTagProvider(event.getGenerator().getPackOutput()));
    }
}
