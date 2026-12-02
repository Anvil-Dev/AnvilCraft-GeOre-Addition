package dev.anvilcraft.addon.geore.config;

import com.google.gson.annotations.SerializedName;
import dev.anvilcraft.addon.geore.AncGeOreAddon;
import dev.anvilcraft.lib.v2.config.BoundedDiscrete;
import dev.anvilcraft.lib.v2.config.Comment;
import dev.anvilcraft.lib.v2.config.Config;
import net.neoforged.fml.config.ModConfig;

@Config(name = AncGeOreAddon.MOD_ID, type = ModConfig.Type.SERVER)
public final class AncGeOreAddonConfig {
    @SerializedName("Geode Search Radius")
    @Comment("Controls the maximum search radius of GeOre geode items, in blocks")
    @BoundedDiscrete(min = 8, max = 128)
    public int geodeSearchRadius = 64;

    @SerializedName("Geode Search Interval")
    @Comment("Controls the step between checked positions of GeOre geode items, in blocks")
    @BoundedDiscrete(min = 1, max = 16)
    public int geodeSearchInterval = 4;

    @SerializedName("Geode Search Cooldown")
    @Comment("Controls the cooldown of GeOre geode items, in seconds")
    @BoundedDiscrete(min = 0, max = 60)
    public int geodeSearchCooldown = 5;
}
