package onrlox.entity;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.world.World;

// Mutant canlisi: AI yok, sadece oyuncunun uzerinde durur. Skin key'i DataManager ile tasinir.
public class EntityMutantMount extends EntityZombie {
    private static final DataParameter<String> SKIN =
        EntityDataManager.createKey(EntityMutantMount.class, DataSerializers.STRING);

    public EntityMutantMount(World w) {
        super(w);
        this.setNoAI(true);
        this.setSilent(true);
        this.setInvisible(false);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataManager.register(SKIN, "onrlox");
    }

    @Override
    protected void initEntityAI() {
        // Hic AI yok, canli hareket etmez
    }

    public String getSkinKey() { return this.dataManager.get(SKIN); }
    public void setSkinKey(String k) { this.dataManager.set(SKIN, k); }

    // Binen oyuncunun kamerasi 5 blok yukari
    @Override
    public double getMountedYOffset() { return 5.0D; }

    @Override
    public boolean canBeCollidedWith() { return false; }

    @Override
    public boolean isEntityInvulnerable(net.minecraft.util.DamageSource s) { return true; }

    @Override
    public void knockBack(net.minecraft.entity.Entity e, float f, double x, double z) { }
}
