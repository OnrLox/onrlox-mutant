package onrlox.client;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import onrlox.MutantMod;
import onrlox.entity.EntityMutantMount;

// Mutant canlisinin cizicisi: secilen mutantin skinini kullanir
public class RenderMutantMount extends RenderBiped<EntityMutantMount> {
    public RenderMutantMount(RenderManager m) {
        super(m, new ModelBiped(), 0.5F);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityMutantMount e) {
        return new ResourceLocation(MutantMod.MODID, "textures/entity/mutant/" + e.getSkinKey() + ".png");
    }
}
