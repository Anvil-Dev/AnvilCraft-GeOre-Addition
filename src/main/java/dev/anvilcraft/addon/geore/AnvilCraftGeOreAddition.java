package dev.anvilcraft.addon.geore;

import com.shynieke.geore.registry.GeOreBlockReg;
import dev.anvilcraft.addon.geore.api.GeOreIntegrationApi;
import dev.anvilcraft.addon.geore.config.AnvilCraftGeOreAdditionConfig;
import dev.anvilcraft.addon.geore.integration.AnvilCraftGeodeIntegration;
import dev.anvilcraft.addon.geore.worldgen.TitaniumGeodeChanceFilter;
import dev.anvilcraft.lib.v2.registrum.Registrum;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(AnvilCraftGeOreAddition.MOD_ID)
public class AnvilCraftGeOreAddition {
    public static final String MOD_ID = "anvilcraft_geore_addition";
    public static final String MOD_NAME = "AnvilCraft: GeOre Addition";
    public static final Registrum REGISTRUM = Registrum.create(MOD_ID);

    public static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIER_TYPES =
        DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, MOD_ID);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<TitaniumGeodeChanceFilter>>
        TITANIUM_GEODE_CHANCE = PLACEMENT_MODIFIER_TYPES.register(
            "titanium_geode_chance",
            () -> TitaniumGeodeChanceFilter.TYPE
        );

    public static final GeOreBlockReg TITANIUM_GEORE = GeOreIntegrationApi.registerGeodeType(
        "titanium",
        MapColor.COLOR_LIGHT_GRAY,
        () -> new Item(new Item.Properties()),
        0x8F9AA6
    );

    public static final TagKey<Block> BROKEN_CRYSTALS_CORNER = TagKey.create(
        Registries.BLOCK,
        ResourceLocation.fromNamespaceAndPath(MOD_ID, "broken_crystals_corner")
    );

    public AnvilCraftGeOreAddition(IEventBus modEventBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, AnvilCraftGeOreAdditionConfig.SPEC);
        PLACEMENT_MODIFIER_TYPES.register(modEventBus);
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(AnvilCraftGeodeIntegration::register);
    }
}
