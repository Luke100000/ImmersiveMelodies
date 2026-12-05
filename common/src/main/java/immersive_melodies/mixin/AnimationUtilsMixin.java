package immersive_melodies.mixin;

import immersive_melodies.client.animation.EntityModelAnimator;
import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.UndeadRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnimationUtils.class)
public abstract class AnimationUtilsMixin {
    // Since 26.3, zombie-like models raise their arms here instead of in a shared AbstractZombieModel
    @Inject(method = "animateZombieArms", at = @At("HEAD"), cancellable = true)
    private static <T extends UndeadRenderState> void immersiveMelodies$injectAnimateZombieArms(ModelPart leftArm, ModelPart rightArm, boolean aggressive, T state, CallbackInfo ci) {
        if (EntityModelAnimator.getInstrument(state) != null) {
            ci.cancel();
        }
    }
}
