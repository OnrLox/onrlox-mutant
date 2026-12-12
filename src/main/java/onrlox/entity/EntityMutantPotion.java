package onrlox.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import onrlox.network.MutantPackets;
import java.util.List;

public class EntityMutantPotion extends EntityThrowable {
    private int shakeTicks = 0;

    public EntityMutantPotion(World w) { super(w); }
    public EntityMutantPotion(World w, EntityLivingBase thrower) { super(w, thrower); }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (onGround || this.ticksExisted > 2) {
            shakeTicks++;
            this.motionX = (rand.nextFloat() - 0.5) * 0.08;
            this.motionZ = (rand.nextFloat() - 0.5) * 0.08;
        }
        if (world.isRemote) {
            for (int i = 0; i < 2; i++) {
                world.spawnParticle(EnumParticleTypes.PORTAL, posX, posY + 0.2, posZ,
                    (rand.nextDouble() - 0.5) * 0.3, rand.nextDouble() * 0.2, (rand.nextDouble() - 0.5) * 0.3);
            }
        }
        if (!world.isRemote && shakeTicks > 40) {
            AxisAlignedBB box = getEntityBoundingBox().grow(4.0);
            List<EntityPlayer> near = world.getEntitiesWithinAABB(EntityPlayer.class, box);
            for (EntityPlayer p : near) MutantPackets.openGui(p);
            this.setDead();
        }
    }

    @Override
    protected void onImpact(RayTraceResult r) { }
}
