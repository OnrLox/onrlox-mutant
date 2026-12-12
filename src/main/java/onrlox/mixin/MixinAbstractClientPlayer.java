package onrlox.mixin;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.util.ResourceLocation;
import onrlox.potion.MutantEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Mutant iken oyuncunun skinini mutant skinine çevirir
@Mixin(AbstractClientPlayer.class)
public abstract class MixinAbstractClientPlayer {
    @Inject(method = "getLocationSkin", at = @At("HEAD"), cancellable = true)
    private void onrlox$mutantSkin(CallbackInfoReturnable<ResourceLocation> cir) {
        AbstractClientPlayer self = (AbstractClientPlayer) (Object) this;
        if (self.isPotionActive(MutantEffect.INSTANCE)) {
            String name = self.getName().toLowerCase();
            if (name.contains(" ")) {
                name = name.replace(" ", "");
            }
            if (name.equals("greatmaster") || name.equals("bobby1545") ||
                name.equals("chris1545") || name.equals("catalina") ||
                name.equals("boralo") || name.equals("onrlox")) {
                cir.setReturnValue(new ResourceLocation("onrlox_mutant",
                    "textures/entity/mutant/" + name + ".png"));
            }
        }
    }
}
