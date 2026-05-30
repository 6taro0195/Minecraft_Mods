package jojobadv.Entities.Testmob;

import jojobadv.Entities.EntityStandBase;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class EntitySampleStand extends EntityStandBase{
	
	public boolean orarush = false;

	public EntitySampleStand(World world){
		super(world);
		this.setSize(1.0F, 2.7F);
	}
	
	public boolean attackEntityFrom(DamageSource par1DamageSource, float par2)
	{
	  return false;
	}

	protected boolean canDespawn()
	{
	  return false;
	}

	public void onUpdate() {
		super.onUpdate();
		if (getMaster() != null) {
			if (standOn) {
				this.fallowmaster();
			}
		}
	}
}
