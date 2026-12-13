package onrlox.client;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraft.client.renderer.entity.RenderSnowball;
import onrlox.RegistryHandler;
import onrlox.entity.EntityMutantPotion;

// Fırlatılan iksir için çizici (renderer). Sadece client'ta çalışır.
public final class ClientSetup {
    public static void register() {
        RenderingRegistry.registerEntityRenderingHandler(onrlox.entity.EntityMutantMount.class,
            RenderMutantMount::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityMutantPotion.class,
            manager -> new RenderSnowball<>(manager, RegistryHandler.MUTANT_POTION,
                Minecraft.getMinecraft().getRenderItem()));
    }
    private ClientSetup() { }
}
