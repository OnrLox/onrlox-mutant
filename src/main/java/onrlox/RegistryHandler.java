package onrlox;

import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import onrlox.item.ItemMutantPotion;
import onrlox.potion.MutantEffect;

@Mod.EventBusSubscriber(modid = MutantMod.MODID)
public class RegistryHandler {
    public static final Item MUTANT_POTION = new ItemMutantPotion();

    @net.minecraftforge.fml.common.eventhandler.SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> e) {
        e.getRegistry().register(MUTANT_POTION);
    }

    @net.minecraftforge.fml.common.eventhandler.SubscribeEvent
    public static void registerPotions(RegistryEvent.Register<Potion> e) {
        e.getRegistry().register(MutantEffect.INSTANCE);
    }
}
