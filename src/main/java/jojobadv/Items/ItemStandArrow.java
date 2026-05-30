package jojobadv.Items;

import java.util.List;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import jojobadv.Entities.EntityStandBase;
import jojobadv.ModBase.ExtendedPlayerJojoBAdvProperties;
import jojobadv.ModBase.JojoBAdv;
import jojobadv.Reference.StandSet;
import jojobadv.Reference.Statics;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;


public class ItemStandArrow extends Item{

	private IIcon[] iconEgg = new IIcon[3];

	private boolean getpower = false;

    private EntityStandBase entityToSpawn = null;
    private String entityToSpawnName = null;

    public ItemStandArrow(){
    this.setHasSubtypes(true);
      this.maxStackSize = 1;
      //テクスチャの登録
      setTextureName("jojobadv:arrow_stand");
      //タブの登録
      setCreativeTab(JojoBAdv.tabJojoBAdvMain);
    }

  	@Override
  	public String getUnlocalizedName(ItemStack itemstack) {
  		int metaid = itemstack.getItemDamage();

  		switch(metaid) {
  		default:
  			return String.format("item.jojobadv:StandArrow"+metaid);
  		}
  	}

  	@Override
  	public void getSubItems(Item item, CreativeTabs tab, List list) {
  		list.add(new ItemStack(item, 1, Statics.Stand.SampleStand+2));
  		list.add(new ItemStack(item, 1, Statics.Stand.Starplatinum+2));
  	}

	@Override
	public void onPlayerStoppedUsing(ItemStack ItemStack, World par2world, EntityPlayer player, int par4) {

		if(!player.worldObj.isRemote) {
			spawnStand(player, ItemStack);
		}
	}

    @Override
	public ItemStack onItemRightClick(ItemStack itemstack, World par2World, EntityPlayer player)
    {
    	player.setItemInUse(itemstack, this.getMaxItemUseDuration(itemstack));
        return itemstack;
    }

	private void spawnStand(EntityPlayer player, ItemStack ItemStack) {
		int entityType = 0;

		if(!player.worldObj.isRemote) {
	    	this.getpower = true;

	    	if(player != null) {
	    		ExtendedPlayerJojoBAdvProperties JojoPro = ExtendedPlayerJojoBAdvProperties.get(player);
	    		if(JojoPro != null) {

	    			if(JojoPro.getPlayerStandID() != 0) {
	    				this.getpower = false;
	    			}

	    			if(this.getpower) {

	    				entityType = StandSet.StandType(ItemStack);

	    				if(entityType != 0) {

							entityToSpawnName = StandSet.getEntityToSpawnName(entityType);

							if(EntityList.stringToClassMapping.containsKey(entityToSpawnName)) {
								entityToSpawn = (EntityStandBase) EntityList.createEntityByName(entityToSpawnName, player.worldObj);

								JojoPro.setPlayerStandID(entityType);
								JojoPro.setStandOn(true);

								entityToSpawn.setLocationAndAngles(player.posX + 0.1D, player.posY, player.posZ, player.rotationYaw, player.rotationPitch);
								entityToSpawn.setMaster(player.getCommandSenderName());
								entityToSpawn.setMastername(player.getDisplayName());

								player.worldObj.spawnEntityInWorld(entityToSpawn);

							}
	    				}
	    			}
	    		}
	    	}
		}
	}

    @Override
	public ItemStack onEaten(ItemStack par1ItemStack, World par2World, EntityPlayer par3EntityPlayer)
    {
        return par1ItemStack;
    }

    @Override
	public int getMaxItemUseDuration(ItemStack par1ItemStack)
    {
        return 72000;
    }

    @Override
	public EnumAction getItemUseAction(ItemStack par1ItemStack)
    {
        return EnumAction.bow;
    }

    @Override
	public int getItemEnchantability()
    {
        return 1;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerIcons(IIconRegister iconRegister) {
	    for (int i=0; i<3; i++) {
	    iconEgg[i] = iconRegister.registerIcon("jojobadv:shipegg_" + i);
	    	}
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIconFromDamage(int meta) {
	    if (meta > 2) meta = 2;
	    return iconEgg[meta];
    }
}
