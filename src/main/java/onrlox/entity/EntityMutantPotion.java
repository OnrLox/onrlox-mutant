package onrlox.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import onrlox.network.MutantPackets;
import java.util.List;

public class EntityMutantPotion extends EntityThrowable {
    private int shakeTicks = 0;
    // İksir havadayken son kaldığı nokta (yere değmeden hemen önce)
    private double lastAirX, lastAirY, lastAirZ;
    private boolean landed = false;

    public EntityMutantPotion(World w) { super(w); }
    public EntityMutantPotion(World w, EntityLivingBase thrower) { super(w, thrower); }

    @Override
    public void onUpdate() {
        super.onUpdate();
        // Havadayken konumunu kaydet (yere değmeden önceki nokta)
        if (!onGround && !landed) {
            lastAirX = posX; lastAirY = posY; lastAirZ = posZ;
        }
        // Sadece yere değince titrer (havadayken titremez)
        // Fırlatıldıktan 3 saniye sonra atan oyuncuya GUI aç
        if (!world.isRemote && ticksExisted == 60 && getThrower() instanceof EntityPlayerMP) {
            MutantPackets.openGui((EntityPlayer) getThrower());
            ((EntityPlayer) getThrower()).sendMessage(
                new net.minecraft.util.text.TextComponentString("[Mutant] GUI aciliyor"));
        }
        // Yere değme: onGround veya dikey çarpışma (ikisinden biri olursa yere inmiş sayılır)
        boolean ground = onGround || collidedVertically;
        if (ground && !landed && !world.isRemote) {
            landed = true;
            if (getThrower() instanceof net.minecraft.entity.player.EntityPlayer)
                ((net.minecraft.entity.player.EntityPlayer) getThrower()).sendMessage(
                    new net.minecraft.util.text.TextComponentString("[Mutant] Iksir yere indi"));
        }
        if (landed) {
            shakeTicks++;
            if (ground) {
                this.motionX = (rand.nextFloat() - 0.5) * 0.08;
                this.motionZ = (rand.nextFloat() - 0.5) * 0.08;
            }
        }
        if (world.isRemote) {
            for (int i = 0; i < 2; i++) {
                world.spawnParticle(EnumParticleTypes.PORTAL, posX, posY + 0.2, posZ,
                    (rand.nextDouble() - 0.5) * 0.3, rand.nextDouble() * 0.2, (rand.nextDouble() - 0.5) * 0.3);
            }
        }
        // Yere inip 2 saniye titredikten sonra yakındaki oyunculara GUI aç
        // Yere inmezse (asılı kalırsa) 4 saniye sonra da GUI aç
        if (!landed && ticksExisted > 80) {
            landed = true;
            lastAirX = posX; lastAirY = posY; lastAirZ = posZ;
        }
        if (!world.isRemote && shakeTicks > 40) {
            // Yere düşmeden önceki konumun 5 blok içindeki oyunculara GUI aç
            AxisAlignedBB box = new AxisAlignedBB(lastAirX, lastAirY, lastAirZ, lastAirX, lastAirY, lastAirZ).grow(5.0);
            List<EntityPlayer> near = world.getEntitiesWithinAABB(EntityPlayer.class, box);
            for (EntityPlayer p : near) {
                if (p.getDistance(lastAirX, lastAirY, lastAirZ) <= 5.0) MutantPackets.openGui(p);
            }
            if (getThrower() instanceof EntityPlayer)
                ((EntityPlayer) getThrower()).sendMessage(
                    new net.minecraft.util.text.TextComponentString("[Mutant] GUI aciliyor"));

            this.setDead();
        }
    }

    @Override
    protected void onImpact(RayTraceResult r) {
        // Blok ya da entity'ye çarpınca yere düşmesi için hız sıfırla
        // Boş bırakıldı: iksir fizikle yere düşsün (hız sıfırlamak asılı kalmasına sebep oluyordu)
    }
}
