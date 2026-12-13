package onrlox;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import onrlox.entity.EntityMutantMount;
import onrlox.potion.MutantEffect;

@Mod.EventBusSubscriber(modid = MutantMod.MODID)
public class MutantEvents {
    private static final String MOUNT_KEY = "onrlox_mount";

    @SubscribeEvent
    public static void onUpdate(LivingEvent.LivingUpdateEvent e) {
        if (!(e.getEntityLiving() instanceof EntityPlayerMP)) return;
        EntityPlayerMP p = (EntityPlayerMP) e.getEntityLiving();
        if (p.world.isRemote) return;

        boolean active = p.isPotionActive(MutantEffect.INSTANCE);
        int mountId = p.getEntityData().getInteger(MOUNT_KEY);
        EntityMutantMount mount = mountId != 0 && p.world.getEntityByID(mountId) instanceof EntityMutantMount
            ? (EntityMutantMount) p.world.getEntityByID(mountId) : null;

        if (active) {
            // Oyuncuyu gizle (vanilla gorunmezlik, kisa sureli yenilenir)
            p.addPotionEffect(new PotionEffect(MobEffects.INVISIBILITY, 40, 0, false, false));

            if (mount == null || mount.isDead) {
                mount = new EntityMutantMount(p.world);
                String skin = p.getEntityData().getString("onrlox_skin");
                mount.setSkinKey(skin.isEmpty() ? "onrlox" : skin);
                mount.setPositionAndRotation(p.posX, p.posY, p.posZ, p.rotationYaw, 0);
                p.world.spawnEntity(mount);
                p.getEntityData().setInteger(MOUNT_KEY, mount.getEntityId());
            }
            // Canliyi oyuncunun konumuna tasi ve ona bindir
            mount.setPositionAndRotation(p.posX, p.posY, p.posZ, p.rotationYaw, 0);
            mount.rotationYawHead = p.rotationYawHead;
            if (p.getRidingEntity() != mount) p.startRiding(mount, true);
        } else if (mount != null) {
            // Efekt bitti: insin, canliyi kaldir
            p.dismountRidingEntity();
            mount.setDead();
            p.getEntityData().removeTag(MOUNT_KEY);
        }
    }
}
