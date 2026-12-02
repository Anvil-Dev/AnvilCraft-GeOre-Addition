package dev.anvilcraft.addon.geore.mixin;

import com.shynieke.geore.block.BuddingGeoreBlock;
import dev.dubhe.anvilcraft.api.block.IBrokenCrystalsBudding;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BuddingAmethystBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.ArrayList;
import java.util.List;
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
        AmethystClusterBlock smallBud = this.smallSupplier.get();
        AmethystClusterBlock mediumBud = this.mediumSupplier.get();
        AmethystClusterBlock largeBud = this.largeSupplier.get();
        AmethystClusterBlock cluster = this.clusterSupplier.get();

        List<Direction> budDirs = new ArrayList<>();
        for (Direction dir : Direction.values()) {
            BlockPos neighborPos = pos.relative(dir);
            BlockState neighborState = level.getBlockState(neighborPos);
            if (
                BuddingAmethystBlock.canClusterGrowAtState(neighborState)
                || (neighborState.getBlock() instanceof AmethystClusterBlock
                    && neighborState.getValue(AmethystClusterBlock.FACING) == dir
                    && (neighborState.is(smallBud)
                        || neighborState.is(mediumBud)
                        || neighborState.is(largeBud)))
            ) {
                budDirs.add(dir);
            }
        }
        if (budDirs.isEmpty()) {
            return;
        }
        RandomSource random = level.getRandom();
        Direction chosen = budDirs.get(random.nextInt(budDirs.size()));
        BlockPos budPos = pos.relative(chosen);
        BlockState budState = level.getBlockState(budPos);

        @Nullable Block advancedBud = null;
        if (budState.getBlock() instanceof AmethystClusterBlock) {
            if (budState.is(smallBud)) {
                advancedBud = mediumBud;
            } else if (budState.is(mediumBud)) {
                advancedBud = largeBud;
            } else if (budState.is(largeBud)) {
                advancedBud = cluster;
            }
        } else if (BuddingAmethystBlock.canClusterGrowAtState(budState)) {
            advancedBud = smallBud;
        }
        if (advancedBud == null) {
            return;
        }
        level.setBlockAndUpdate(
            budPos,
            advancedBud.defaultBlockState()
                .setValue(AmethystClusterBlock.FACING, chosen)
                .setValue(
                    AmethystClusterBlock.WATERLOGGED,
                    budState.getFluidState().getType() == Fluids.WATER
                )
        );
    }

    @Override
    public void anvilcraft$tryBreakClusters(
        Level level,
        BlockPos pos,
        BlockState state,
        BiConsumer<BlockPos, BlockState> breaker
    ) {
        AmethystClusterBlock cluster = this.clusterSupplier.get();
        for (Direction dir : Direction.values()) {
            BlockPos neighborPos = pos.relative(dir);
            BlockState neighborState = level.getBlockState(neighborPos);
            if (
                neighborState.getBlock() instanceof AmethystClusterBlock
                && neighborState.getValue(AmethystClusterBlock.FACING) == dir
                && neighborState.is(cluster)
            ) {
                breaker.accept(neighborPos, neighborState);
            }
        }
    }
}
