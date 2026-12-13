package onrlox.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;
import onrlox.MutantMod;
import onrlox.potion.MutantEffect;

public class MutantPackets {
    // Mutant süresi: 15 dakika (20 tick * 60 sn * 15 dk)
    public static final int MUTANT_DURATION_TICKS = 20 * 60 * 15;

    public static void register(SimpleNetworkWrapper net) {
        net.registerMessage(OpenGuiHandler.class, OpenGui.class, 0, Side.CLIENT);
        net.registerMessage(SelectHandler.class, Select.class, 1, Side.SERVER);
    }

    public static void openGui(EntityPlayer p) {
        MutantMod.NET.sendTo(new OpenGui(), (EntityPlayerMP) p);
    }

    public static void sendSelect(String name) {
        MutantMod.NET.sendToServer(new Select(name));
    }

    public static class OpenGui implements IMessage {
        public void fromBytes(ByteBuf b) { }
        public void toBytes(ByteBuf b) { }
    }

    public static class OpenGuiHandler implements IMessageHandler<OpenGui, IMessage> {
        public IMessage onMessage(OpenGui m, MessageContext ctx) {
            Minecraft.getMinecraft().addScheduledTask(() ->
                Minecraft.getMinecraft().player.openGui(MutantMod.INSTANCE, MutantMod.GUI_MUTANT,
                    Minecraft.getMinecraft().world, 0, 0, 0));
            return null;
        }
    }

    public static class Select implements IMessage {
        public String name = "";
        public Select() { }
        public Select(String n) { name = n; }
        public void fromBytes(ByteBuf b) { name = ByteBufUtils.readUTF8String(b); }
        public void toBytes(ByteBuf b) { ByteBufUtils.writeUTF8String(b, name); }
    }

    public static class SelectHandler implements IMessageHandler<Select, IMessage> {
        public IMessage onMessage(Select m, MessageContext ctx) {
            EntityPlayerMP p = ctx.getServerHandler().player;
            p.getServerWorld().addScheduledTask(() -> {
                EntityPlayerMP target = p.getServer().getPlayerList().getPlayerByUsername(m.name);
                if (target != null) {
                    target.getEntityData().setString("onrlox_skin",
                        m.name.toLowerCase().replace(" ", ""));
                    target.addPotionEffect(new PotionEffect(MutantEffect.INSTANCE, MUTANT_DURATION_TICKS, 0));
                    target.sendMessage(new net.minecraft.util.text.TextComponentString("[Mutant] Efekt alindi"));
                }
            });
            return null;
        }
    }
}
