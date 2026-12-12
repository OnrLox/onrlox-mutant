package onrlox.potion;

import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;

public class MutantEffect extends Potion {
    public static final MutantEffect INSTANCE = new MutantEffect();

    private MutantEffect() {
        super(false, 0x5A00A0);
        setRegistryName(new ResourceLocation("onrlox_mutant", "mutant"));
        setPotionName("effect.onrlox_mutant.mutant");
    }
}
