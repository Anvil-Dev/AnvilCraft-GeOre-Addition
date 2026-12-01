package dev.anvilcraft.addon.geore.mixin;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import dev.anvilcraft.addon.geore.api.GeOreIntegrationApi;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Mixin(GeOreRegistry.class)
public abstract class GeOreRegistryMixin {
    @Inject(method = "getGeOres", at = @At("RETURN"), cancellable = true)
    private static void anvilcraft_geore_addition$appendExtraGeodes(
        CallbackInfoReturnable<List<GeOreBlockReg>> cir
    ) {
        List<GeOreBlockReg> extra = GeOreIntegrationApi.getExtraGeodeTypes();
        if (extra.isEmpty()) {
            return;
        }
        List<GeOreBlockReg> combined = new ArrayList<>(cir.getReturnValue());
        combined.addAll(extra);
        cir.setReturnValue(Collections.unmodifiableList(combined));
    }
}
