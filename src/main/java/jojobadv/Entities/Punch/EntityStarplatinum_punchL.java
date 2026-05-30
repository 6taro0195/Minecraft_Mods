package jojobadv.Entities.Punch;

import java.util.HashMap;

import jojobadv.Entities.EntityStandBase_punch;
import jojobadv.Entities.Stand.EntityStarplatinum;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityStarplatinum_punchL extends EntityStandBase_punch {

	public EntityStarplatinum_punchL(World world) {
		super(world);
		this.renderDistanceWeight = 10.0D;
		setSize(0.5F,0.5F);
	}

	/*
	public EntityStarplatinum_punchL(World par1World, double par2, double par4, double par6)
	{
	  super(par1World);
	  this.renderDistanceWeight = 10.0D;
	  setSize(0.5F, 0.5F);
	  setPosition(par2, par4, par6);
	  this.yOffset = 0.0F;
	}
	*/

	public EntityStarplatinum_punchL(World par1World, EntityLivingBase par2EntityLivingBase, float par3)
	{
	  super(par1World);
	  this.renderDistanceWeight = 10.0D;
	  this.shootingEntity = par2EntityLivingBase;
	  this.shootingStand = ((EntityStarplatinum)par2EntityLivingBase);
	  this.timestop = this.shootingStand.skill[3];
	  this.entityPos = new HashMap();
	  this.mobTime = new HashMap();
	  this.groundList = new HashMap();
	  this.blockdestroy = this.shootingStand.blockdestroy();

	  if ((par2EntityLivingBase instanceof EntityPlayer))
	  {
	    this.canBePickedUp = 1;
	  }

	  setSize(0.5F, 0.5F);

	  //ラッシュ時
	  if (this.shootingStand.skill[0])
	  {
		float randp = this.rand.nextInt(2) - this.rand.nextInt(2) * this.rand.nextFloat();
		float randp2 = this.rand.nextInt(2) - this.rand.nextInt(2) * this.rand.nextFloat();
		float randp3 = this.rand.nextInt(2) - this.rand.nextInt(2) * this.rand.nextFloat();
	    //スポーンするYaw、Pitchの位置
	    setLocationAndAngles(par2EntityLivingBase.posX + randp, par2EntityLivingBase.posY + par2EntityLivingBase.getEyeHeight() + randp2, par2EntityLivingBase.posZ + randp3, par2EntityLivingBase.rotationYaw, par2EntityLivingBase.rotationPitch);
	  }
	  //八方オラオラ
	  else if(this.shootingStand.skill[1]) {
		int randp = this.rand.nextInt(2) - this.rand.nextInt(2);
		int randp2 = this.rand.nextInt(2) - this.rand.nextInt(2);
		int randp3 = this.rand.nextInt(2) - this.rand.nextInt(2);
		int randp4 = this.rand.nextInt(180) - this.rand.nextInt(180);
		float randp5 = this.rand.nextInt(20) + 180;

		//スポーンするYaw、Pitchの位置
		setLocationAndAngles(this.shootingStand.getMaster().posX + randp, this.shootingStand.getMaster().posY + this.shootingStand.getMaster().getEyeHeight() + randp2, this.shootingStand.getMaster().posZ + randp3, this.shootingStand.getMaster().rotationYaw  + randp4, randp5);
	  }
	  //パンチ時
	  else
	  {
	    int randp = 0;
	    int randp2 = 0;
	    int randp3 = 0;
	    //スポーンするYaw、Pitchの位置
	    setLocationAndAngles(this.shootingStand.getMaster().posX + randp, this.shootingStand.getMaster().posY + this.shootingStand.getMaster().getEyeHeight() + randp2, this.shootingStand.getMaster().posZ + randp3, this.shootingStand.getMaster().rotationYaw, this.shootingStand.getMaster().rotationPitch);
	  }
	  //x,z設定で人体より少し前、y設定で頭より少し下にスポーンさせる
	  this.posX -= MathHelper.cos(this.rotationYaw / 180.0F * 3.1415927F) * 0.16F;
	  this.posY -= 0.10000000149011612D;
	  this.posZ -= MathHelper.sin(this.rotationYaw / 180.0F * 3.1415927F) * 0.16F;
	  //スポーンする座標
	  setPosition(this.posX, this.posY, this.posZ);

	  this.yOffset = 0.0F;
	  this.motionX = (-MathHelper.sin(this.rotationYaw / 180.0F * 3.1415927F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.1415927F));
	  this.motionZ = (MathHelper.cos(this.rotationYaw / 180.0F * 3.1415927F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.1415927F));
	  this.motionY = (-MathHelper.sin(this.rotationPitch / 180.0F * 3.1415927F));

	  setThrowableHeading(this.motionX, this.motionY, this.motionZ, par3 * 1.5F, 1.0F);
	}

	@Override
	public void onUpdate()
	{
	  super.onUpdate();
	}
}
