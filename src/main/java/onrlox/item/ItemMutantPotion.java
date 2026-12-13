package onrlox.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import onrlox.entity.EntityMutantPotion;

public class ItemMutantPotion extends Item {
    public ItemMutantPotion() {
        setTranslationKey("mutant_potion");
        setRegistryName("onrlox_mutant", "mutant_potion");
        setCreativeTab(CreativeTabs.MISC);
        setMaxStackSize(16);
    }

    // Büyülü parıltı (enchant glint) efekti
    @Override
    public boolean hasEffect(ItemStack stack) { return true; }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer p, EnumHand hand) {
        ItemStack stack = p.getHeldItem(hand);
        if (!world.isRemote) {
            EntityMutantPotion potion = new EntityMutantPotion(world, p);
            potion.shoot(p, p.rotationPitch, p.rotationYaw, -20.0F, 0.6F, 1.0F);
            world.spawnEntity(potion);
        }
        if (!p.capabilities.isCreativeMode) stack.shrink(1);
        return new ActionResult<>(EnumActionResult.SUCCESS, stack);
    }
}
