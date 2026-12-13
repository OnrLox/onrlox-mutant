package onrlox;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraft.util.ResourceLocation;
import onrlox.gui.GuiMutantSelect;
import onrlox.network.MutantPackets;

@Mod(modid = MutantMod.MODID, name = "OnrLox Mutant", version = "1.0", acceptedMinecraftVersions = "[1.12.2]")
public class MutantMod {
    public static final String MODID = "onrlox_mutant";
    public static final int GUI_MUTANT = 0;
    public static SimpleNetworkWrapper NET;

    @Mod.Instance(MODID)
    public static MutantMod INSTANCE;

    @Mod.EventHandler
    public void init(FMLInitializationEvent e) {
        NET = NetworkRegistry.INSTANCE.newSimpleChannel(MODID);
        MutantPackets.register(NET);
        NetworkRegistry.INSTANCE.registerGuiHandler(this, new IGuiHandler() {
            public Object getServerGuiElement(int id, EntityPlayer p, World w, int x, int y, int z) { return null; }
            public Object getClientGuiElement(int id, EntityPlayer p, World w, int x, int y, int z) {
                return id == GUI_MUTANT ? new GuiMutantSelect() : null;
            }
        });
        if (net.minecraftforge.fml.common.FMLCommonHandler.instance().getSide()
                == net.minecraftforge.fml.relauncher.Side.CLIENT) {
            onrlox.client.ClientSetup.register();
        }
        EntityRegistry.registerModEntity(new ResourceLocation(MODID, "mutant_mount"),
            onrlox.entity.EntityMutantMount.class, "mutant_mount", 1, this, 64, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation(MODID, "mutant_potion"),
            onrlox.entity.EntityMutantPotion.class, "mutant_potion", 0, this, 64, 10, true);
    }
}
