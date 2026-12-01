package dev.anvilcraft.addon.geore.mixin;

import dev.anvilcraft.addon.geore.api.GeOreIntegrationApi;
import dev.dubhe.anvilcraft.item.utility.GeodeItem;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(GeodeItem.class)
public abstract class GeodeItemMixin {
    @Redirect(
        method = "use",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/tags/TagKey;)Z"
        )
    )
    private boolean anvilcraft_geore_addition$detectRegisteredGeode(BlockState state, TagKey<Block> tag) {
        if (tag == BlockTags.CRYSTAL_SOUND_BLOCKS && GeOreIntegrationApi.isDetectableBlock(state)) {
            return true;
        }
        return state.is(tag);
    }
}
