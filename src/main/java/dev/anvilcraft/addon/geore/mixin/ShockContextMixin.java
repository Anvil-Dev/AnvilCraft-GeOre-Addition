package dev.anvilcraft.addon.geore.mixin;

import dev.anvilcraft.addon.geore.AnvilCraftGeOreAddition;
import dev.dubhe.anvilcraft.event.giantanvil.shock.ShockContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShockContext.class)
public abstract class ShockContextMixin {
    @Inject(
        method = "testCorner(Lnet/minecraft/world/level/block/Block;)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private void anvilcraft_geore_addition$testGeoreCorner(Block block, CallbackInfoReturnable<Boolean> cir) {
        if (block != Blocks.AMETHYST_BLOCK) {
            return;
        }
        ShockContext context = (ShockContext) (Object) this;
        if (context.testCorner(AnvilCraftGeOreAddition.BROKEN_CRYSTALS_CORNER)) {
            cir.setReturnValue(true);
        }
    }
}
