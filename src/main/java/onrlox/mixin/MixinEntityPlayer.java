package onrlox.mixin;

import net.minecraft.entity.player.EntityPlayer;
import onrlox.potion.MutantEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Mutant iken göz yüksekliğini 5 blok artırır -> kamera kafanın 5 blok üstünde olur
@Mixin(EntityPlayer.class)
public abstract class MixinEntityPlayer {
    @Inject(method = "getEyeHeight", at = @At("RETURN"), cancellable = true)
    private void onrlox$mutantEyeHeight(CallbackInfoReturnable<Float> cir) {
        EntityPlayer self = (EntityPlayer) (Object) this;
        if (self.isPotionActive(MutantEffect.INSTANCE)) {
            cir.setReturnValue(cir.getReturnValue() + 5.0F);
        }
    }
}
