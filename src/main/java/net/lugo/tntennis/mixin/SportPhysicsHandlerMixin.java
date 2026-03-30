package net.lugo.tntennis.mixin;

import com.knarfy.ruined_mclive_fabric.entity.SulfurCubeEntity;
import com.knarfy.ruined_mclive_fabric.entity.physics.SportPhysicsHandler;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SportPhysicsHandler.class)
public interface SportPhysicsHandlerMixin {
    @Shadow
    static @Nullable SportPhysicsHandler forVariant(SulfurCubeEntity.VariantType type) {
        return null;
    }

    @Inject(at = @At("HEAD"), method = "forVariant", cancellable = true)
	private static void init(SulfurCubeEntity.VariantType type, CallbackInfoReturnable<SportPhysicsHandler> cir) {
		if (type == SulfurCubeEntity.VariantType.TNT) cir.setReturnValue(forVariant(SulfurCubeEntity.VariantType.TENNIS));
	}
}