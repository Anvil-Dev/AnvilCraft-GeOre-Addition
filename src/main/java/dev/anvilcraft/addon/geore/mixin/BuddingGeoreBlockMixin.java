package dev.anvilcraft.addon.geore.mixin;

import com.shynieke.geore.block.BuddingGeoreBlock;
import dev.dubhe.anvilcraft.api.block.IBrokenCrystalsBudding;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

@Mixin(BuddingGeoreBlock.class)
public abstract class BuddingGeoreBlockMixin implements IBrokenCrystalsBudding {
    @Shadow
    @Final
    private Supplier<? extends AmethystClusterBlock> smallSupplier;
    @Shadow
    @Final
    private Supplier<? extends AmethystClusterBlock> mediumSupplier;
    @Shadow
    @Final
    private Supplier<? extends AmethystClusterBlock> largeSupplier;
    @Shadow
    @Final
    private Supplier<? extends AmethystClusterBlock> clusterSupplier;

    @Override
    public void anvilcraft$tryGrowBuds(Level level, BlockPos pos, BlockState state) {
        IBrokenCrystalsBudding.anvilcraft$tryGrowBuds(
            level,
            pos,
            BuddingGeoreBlock.DIRECTIONS,
            AmethystClusterBlock.FACING,
            this.smallSupplier.get(),
            this.mediumSupplier.get(),
            this.largeSupplier.get(),
            this.clusterSupplier.get()
        );
    }

    @Override
    public void anvilcraft$tryBreakClusters(
        Level level,
        BlockPos pos,
        BlockState state,
        BiConsumer<BlockPos, BlockState> breaker
    ) {
        IBrokenCrystalsBudding.anvilcraft$tryBreakClusters(
            level,
            pos,
            breaker,
            BuddingGeoreBlock.DIRECTIONS,
            AmethystClusterBlock.FACING,
            this.clusterSupplier.get()
        );
    }
}
