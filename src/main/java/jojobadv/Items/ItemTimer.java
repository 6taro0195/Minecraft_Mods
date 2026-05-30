package jojobadv.Items;

import jojobadv.Entities.Testmob.EntityTimer;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemTimer extends Item{

	public ItemTimer()
	{
		super();
		maxStackSize = 1;								//最大スタック
		setCreativeTab(CreativeTabs.tabMisc);			//クリエイティブのその他タブに登録
		setUnlocalizedName("ItemTimer");				//システム名の登録
	}

	@Override
   	public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer player)
    {
		EntityTimer stopWatch = new EntityTimer(world, player);
   		if(!world.isRemote)
   		{
     		world.spawnEntityInWorld(stopWatch);
   		}

		return itemStack;
    }
}
