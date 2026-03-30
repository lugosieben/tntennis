package net.lugo.tntennis.mixin;

import com.knarfy.ruined_mclive_fabric.entity.SulfurCubeEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SulfurCubeEntity.class)
public abstract class SulfurCubeEntityMixin {

	@Shadow
	private int oldSwellTicks;

	@Shadow
	protected abstract void setSwellTicks(int ticks);

	@Shadow
	private boolean ignited;
	@Shadow
	private SulfurCubeEntity.VariantType cachedVariant;

	@Unique
    private final SulfurCubeEntity me = (SulfurCubeEntity) (Object) this;

	@Inject(at = @At("HEAD"), method = "isSportVariant", cancellable = true)
	private void init(CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(this.cachedVariant != SulfurCubeEntity.VariantType.BASE);
	}

	@Inject(at = @At("HEAD"), method = "tick")
	private void tick(CallbackInfo ci) {
		if (me.isTNTVariant()) {
			this.oldSwellTicks = me.getSwellTicks();
			int swell = me.getSwellTicks();
			if (swell >= 30) {
				me.level().explode(me, me.getX(), me.getY(), me.getZ(), 3.0F + (me.getSize() - 1) * 2.0F, Level.ExplosionInteraction.MOB);
				me.discard();
				return;
			}

			if (this.ignited) {
				if (swell == 0) {
					me.playSound(SoundEvents.CREEPER_PRIMED, 1.0F, 0.5F);
				}

				++swell;
			}

			this.setSwellTicks(swell);
		}
	}
}