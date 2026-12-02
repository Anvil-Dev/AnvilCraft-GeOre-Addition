package dev.anvilcraft.addon.geore.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public final class TitaniumGeodeChanceFilter extends PlacementFilter {
    public static final MapCodec<TitaniumGeodeChanceFilter> CODEC = RecordCodecBuilder.mapCodec(
        instance -> instance.group(
            Codec.floatRange(0.0F, 1.0F).fieldOf("chance").forGetter(TitaniumGeodeChanceFilter::chance)
        ).apply(instance, TitaniumGeodeChanceFilter::new)
    );
    public static final PlacementModifierType<TitaniumGeodeChanceFilter> TYPE = () -> TitaniumGeodeChanceFilter.CODEC;

    private final float chance;

    public TitaniumGeodeChanceFilter(float chance) {
        this.chance = chance;
    }

    public float chance() {
        return this.chance;
    }

    @Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        return random.nextFloat() < this.chance;
    }

    @Override
    public PlacementModifierType<?> type() {
        return TitaniumGeodeChanceFilter.TYPE;
    }
}
