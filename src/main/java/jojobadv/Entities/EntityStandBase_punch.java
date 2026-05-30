package jojobadv.Entities;

import java.util.HashMap;
import java.util.List;

import jojobadv.Entities.Stand.EntityStarplatinum;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityStandBase_punch extends Entity{

	protected int xTile = -1;
	protected int yTile = -1;
	protected int zTile = -1;

	protected int inTile;
	protected int inData;

	protected boolean inGround;
	protected int ticksInAir;
	public int canBePickedUp;
	public int arrowShake;

	protected Entity shootingEntity;
	public EntityStarplatinum shootingStand;
	protected int ticksInGround;

	protected boolean blockdestroy = true;
	protected boolean timestop = false;
	protected HashMap entityPos;
	protected HashMap mobTime;
	protected HashMap groundList;

	public EntityStandBase_punch(World world) {
		super(world);
	}

	public void setThrowableHeading(double par1, double par3, double par5, float par7, float par8)
	{
	  float f2 = MathHelper.sqrt_double(par1 * par1 + par3 * par3 + par5 * par5);
	  par1 /= f2;
	  par3 /= f2;
	  par5 /= f2;
	  par1 += this.rand.nextGaussian() * (this.rand.nextBoolean() ? -1 : 1) * 0.007499999832361937D * par8;
	  par3 += this.rand.nextGaussian() * (this.rand.nextBoolean() ? -1 : 1) * 0.007499999832361937D * par8;
	  par5 += this.rand.nextGaussian() * (this.rand.nextBoolean() ? -1 : 1) * 0.007499999832361937D * par8;
	  par1 *= par7;
	  par3 *= par7;
	  par5 *= par7;
	  this.motionX = par1;
	  this.motionY = par3;
	  this.motionZ = par5;
	  float f3 = MathHelper.sqrt_double(par1 * par1 + par5 * par5);
	  this.prevRotationYaw = (this.rotationYaw = (float)(Math.atan2(par1, par5) * 180.0D / 3.141592653589793D));
	  this.prevRotationPitch = (this.rotationPitch = (float)(Math.atan2(par3, f3) * 180.0D / 3.141592653589793D));
	  this.ticksInGround = 0;
	}

	public void onUpdate()
	{
	  super.onUpdate();

	  if ((this.prevRotationPitch == 0.0F) && (this.prevRotationYaw == 0.0F))
	  {
	    float f = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
	    this.prevRotationYaw = (this.rotationYaw = (float)(Math.atan2(this.motionX, this.motionZ) * 180.0D / 3.141592653589793D));
	    this.prevRotationPitch = (this.rotationPitch = (float)(Math.atan2(this.motionY, f) * 180.0D / 3.141592653589793D));
	  }

	  Block blockA = this.worldObj.getBlock(this.xTile, this.yTile, this.zTile);

	  //地面にentityが当たったことを知らせる
	  if (blockA != net.minecraft.init.Blocks.air)
	  {
	    blockA.setBlockBoundsBasedOnState(this.worldObj, this.xTile, this.yTile, this.zTile);
	    AxisAlignedBB axisalignedbb = blockA.getCollisionBoundingBoxFromPool(this.worldObj, this.xTile, this.yTile, this.zTile);

	    if ((axisalignedbb != null) && (axisalignedbb.isVecInside(Vec3.createVectorHelper(this.posX, this.posY, this.posZ))))
	    {
	      this.inGround = true;
	    }
	  }

	  if (this.arrowShake > 0)
	  {
	    this.arrowShake -= 1;
	  }
	  //地面に当たっていなければ
	  if (!this.inGround)
	  {
	    this.ticksInAir += 1;
	    //3tick後にentityが消える
	    if (this.ticksInAir >= 2)
	    {
	      setDead();
	    }

	    /*初期のRay(?)の位置の指定
	     * ※Rayは例えば矢がある地点に向けて飛んでるその途中の地点
	     */
	    Vec3 vec3 = Vec3.createVectorHelper(this.posX, this.posY, this.posZ);
	    Vec3 vec31 = Vec3.createVectorHelper(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
	    //その時のRay位置にあるブロック
	    MovingObjectPosition movingobjectposition = this.worldObj.rayTraceBlocks(vec3, vec31, false);
	    //Ray位置の更新
	    vec3 = Vec3.createVectorHelper(this.posX, this.posY, this.posZ);
	    vec31 = Vec3.createVectorHelper(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);

	    //ブロックに刺さった場合？
	    if (movingobjectposition != null)
	    {
	      vec31 = Vec3.createVectorHelper(movingobjectposition.hitVec.xCoord, movingobjectposition.hitVec.yCoord, movingobjectposition.hitVec.zCoord);
	    }

	    Entity entity = null;
	    List list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.addCoord(this.motionX, this.motionY, this.motionZ).expand(1.0D, 1.0D, 1.0D));
	    double d0 = 0.0D;

	    for (int l = 0; l < list.size(); l++)
	    {
	      Entity entity1 = (Entity)list.get(l);

	      if ((entity1.canBeCollidedWith()) && ((entity1 != this.shootingEntity) || (this.ticksInAir >= 5)))
	      {
	        float f1 = 0.3F;
	        AxisAlignedBB axisalignedbb1 = entity1.boundingBox.expand(f1, f1, f1);
	        MovingObjectPosition movingobjectposition1 = axisalignedbb1.calculateIntercept(vec3, vec31);

	        if (movingobjectposition1 != null)
	        {
	          double d1 = vec3.distanceTo(movingobjectposition1.hitVec);

	          if ((d1 < d0) || (d0 == 0.0D))
	          {
	            entity = entity1;
	            d0 = d1;
	          }
	        }
	      }
	    }

	    if (entity != null)
	    {
	      movingobjectposition = new MovingObjectPosition(entity);
	    }

	    if ((movingobjectposition != null) && (movingobjectposition.entityHit != null) && ((movingobjectposition.entityHit instanceof EntityPlayer)))
	    {
	      EntityPlayer entityplayer = (EntityPlayer)movingobjectposition.entityHit;

	      if ((entityplayer.capabilities.disableDamage) || (((this.shootingEntity instanceof EntityPlayer)) && (!((EntityPlayer)this.shootingEntity).canAttackPlayer(entityplayer))))
	      {
	        movingobjectposition = null;
	      }
	    }

	    if (movingobjectposition != null)
	    {
	      if (movingobjectposition.entityHit != null)
	      {
	        if (!this.worldObj.isRemote)
	        {
	          if ((this.shootingStand.getMaster() != null) && (movingobjectposition.entityHit == this.shootingStand.getMaster()))
	          {
	            movingobjectposition = null;
	          }
	          else
	          {
	            this.worldObj.spawnParticle("largeexplode", this.posX, this.posY, this.posZ, 1.0D, 0.0D, 0.0D);
	            float p = 0.2F;
	            float p2 = 0.4F;
	              //ダメージを与えたentityの設定とダメージの力
	              movingobjectposition.entityHit.attackEntityFrom(DamageSource.causeMobDamage(this.shootingStand.getMaster()), 1.0F);
	              movingobjectposition.entityHit.hurtResistantTime = 0;
	              movingobjectposition.entityHit.motionX = 0.0D;
	              if (movingobjectposition.entityHit.posY > this.shootingStand.posY + 1.5D)
	              {
	                movingobjectposition.entityHit.motionY -= p2;
	              }
	              else
	              {
	                movingobjectposition.entityHit.motionY -= p;
	              }
	              movingobjectposition.entityHit.motionZ = 0.0D;
	            setDead();
	           /* } */

	          }
	        }
	      }
	      else
	      {
	        this.worldObj.spawnParticle("largeexplode", this.posX, this.posY, this.posZ, 1.0D, 0.0D, 0.0D);
	        this.xTile = movingobjectposition.blockX;
	        this.yTile = movingobjectposition.blockY;
	        this.zTile = movingobjectposition.blockZ;
	        this.inTile = Block.getIdFromBlock(this.worldObj.getBlock(this.xTile, this.yTile, this.zTile));
	        this.inData = this.worldObj.getBlockMetadata(this.xTile, this.yTile, this.zTile);
	        this.motionX = ((float)(movingobjectposition.hitVec.xCoord - this.posX));
	        this.motionY = ((float)(movingobjectposition.hitVec.yCoord - this.posY));
	        this.motionZ = ((float)(movingobjectposition.hitVec.zCoord - this.posZ));
	        float f2 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ);
	        this.posX -= this.motionX / f2 * 0.05000000074505806D;
	        this.posY -= this.motionY / f2 * 0.05000000074505806D;
	        this.posZ -= this.motionZ / f2 * 0.05000000074505806D;
	        this.inGround = true;
	        this.arrowShake = 7;
	        setIsCritical(false);
	        int p = 3;
	        Block blockB = Block.getBlockById(this.inTile);

	        //ぶつかった位置にあるブロックの硬度
	        float hardness = blockB.getBlockHardness(this.worldObj, this.xTile, this.yTile, this.zTile);
	        if ((hardness != -1.0F) && (hardness <= 50.0F))
	        {
	          if (!this.worldObj.isRemote)
	          {
	        	//ブロックの破壊のon/off
	        	  if(this.blockdestroy) {
	            //ブロックのドロップ
	            blockB.dropBlockAsItemWithChance(this.worldObj, this.xTile, this.yTile, this.zTile, this.worldObj.getBlockMetadata(this.xTile, this.yTile, this.zTile), 1.0F, 0);
	            //空気への置き換え
	            this.worldObj.setBlockToAir(this.xTile, this.yTile, this.zTile);
	            setDead();
	        	  }
	        	  else {
	        		  setDead();
	        	  }
	          }
	        }

	        else {
	          setDead();
	        }

	        if (this.inTile != 0)
	        {
	          Block.getBlockById(this.inTile).onEntityCollidedWithBlock(this.worldObj, this.xTile, this.yTile, this.zTile, this);
	        }
	      }
	    }

	    //クリティカルパーティクル
	    if (getIsCritical())
	    {
	      for (int l = 0; l < 4; l++)
	      {
	        this.worldObj.spawnParticle("crit", this.posX + this.motionX * l / 4.0D, this.posY + this.motionY * l / 4.0D, this.posZ + this.motionZ * l / 4.0D, -this.motionX, -this.motionY + 0.2D, -this.motionZ);
	      }
	    }

	    this.posX += this.motionX;
	    this.posY += this.motionY;
	    this.posZ += this.motionZ;
	    float f2 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
	    this.rotationYaw = ((float)(Math.atan2(this.motionX, this.motionZ) * 180.0D / 3.141592653589793D));

	    for (this.rotationPitch = ((float)(Math.atan2(this.motionY, f2) * 180.0D / 3.141592653589793D)); this.rotationPitch - this.prevRotationPitch < -180.0F; this.prevRotationPitch -= 360.0F) {}

	    while (this.rotationPitch - this.prevRotationPitch >= 180.0F)
	    {
	      this.prevRotationPitch += 360.0F;
	    }

	    while (this.rotationYaw - this.prevRotationYaw < -180.0F)
	    {
	      this.prevRotationYaw -= 360.0F;
	    }

	    while (this.rotationYaw - this.prevRotationYaw >= 180.0F)
	    {
	      this.prevRotationYaw += 360.0F;
	    }

	    this.rotationPitch = (this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * 0.2F);
	    this.rotationYaw = (this.prevRotationYaw + (this.rotationYaw - this.prevRotationYaw) * 0.2F);
	    float f4 = 0.99F;
	    float f1 = 0.05F;

	    if (isInWater())
	    {
	      for (int j1 = 0; j1 < 4; j1++)
	      {
	        float f3 = 0.25F;
	        this.worldObj.spawnParticle("bubble", this.posX - this.motionX * f3, this.posY - this.motionY * f3, this.posZ - this.motionZ * f3, this.motionX, this.motionY, this.motionZ);
	      }

	      f4 = 0.8F;
	    }

	    this.motionX *= f4;
	    this.motionY *= f4;
	    this.motionZ *= f4;
	    this.motionY -= f1;
	    setPosition(this.posX, this.posY, this.posZ);
	  }
	}

	//パンチ用入門
	public void TimeStop_p() {

		 int ticks = this.ticksExisted;

		 double[] tempPos = { this.posX, this.posY, this.posZ, this.rotationPitch, this.rotationYaw, this.fallDistance };
		 double[] tempVelocity = { this.motionX, this.motionY, this.motionZ };

	        if (!this.entityPos.containsKey(Integer.valueOf(1))) {
	        	//キーを設定
	            this.entityPos.put(Integer.valueOf(1), tempPos);
	          }
	        tempPos = (double[])this.entityPos.get(Integer.valueOf(1));

	        if (!this.mobTime.containsKey(Integer.valueOf(1))) {
	            this.mobTime.put(Integer.valueOf(1), Integer.valueOf(ticks));
	          }

	        	boolean inGround = false;
	            if (this.motionY == 0.0D) {
	                inGround = true;
	                if (!this.groundList.containsKey(Integer.valueOf(1))) {
	                  this.groundList.put(Integer.valueOf(1), Boolean.valueOf(inGround));
	                  if (this.ticksExisted > 3) {
	                    tempVelocity[0] *= this.rand.nextFloat() * 0.2F;
	                    tempVelocity[1] *= this.rand.nextFloat() * 0.2F;
	                    tempVelocity[2] *= this.rand.nextFloat() * 0.2F;
	                  }
	                }
	              }


	        this.ticksExisted = ((Integer)this.mobTime.get(Integer.valueOf(1))).intValue();
	        this.lastTickPosX = tempPos[0];
	        this.lastTickPosY = tempPos[1];
	        this.lastTickPosZ = tempPos[2];
	        this.prevPosX = tempPos[0];
	        this.prevPosY = tempPos[1];
	        this.prevPosZ = tempPos[2];
	        this.setPosition(tempPos[0], tempPos[1], tempPos[2]);
	        this.prevRotationPitch = ((float)tempPos[3]);
	        this.prevRotationYaw = ((float)tempPos[4]);
	        this.rotationPitch = ((float)tempPos[3]);
	        this.rotationYaw = ((float)tempPos[4]);
	        this.fallDistance = ((float)tempPos[5]);
	        this.setVelocity(0.0D, 0.0D, 0.0D);
	}

	public void entityInit() {
		this.dataWatcher.addObject(16, Byte.valueOf((byte)0));
	}

	public boolean getIsCritical()
	{
	  byte b0 = this.dataWatcher.getWatchableObjectByte(16);
	  return (b0 & 0x1) != 0;
	}

	public void setIsCritical(boolean par1)
	{
	  byte b0 = this.dataWatcher.getWatchableObjectByte(16);

	  if (par1)
	  {
	    this.dataWatcher.updateObject(16, Byte.valueOf((byte)(b0 | 0x1)));
	  }
	  else
	  {
	    this.dataWatcher.updateObject(16, Byte.valueOf((byte)(b0 & 0xFFFFFFFE)));
	  }
	}

	public void writeEntityToNBT(NBTTagCompound NBT) {
		NBT.setShort("xTile", (short)this.xTile);
		NBT.setShort("yTile", (short)this.yTile);
		NBT.setShort("zTile", (short)this.zTile);
		NBT.setByte("inTile", (byte)this.inTile);
		NBT.setByte("inData", (byte)this.inData);
		NBT.setByte("shake", (byte)this.arrowShake);
		NBT.setByte("inGround", (byte)(this.inGround ? 1 : 0));
		NBT.setByte("pickup", (byte)this.canBePickedUp);
	}

	public void readEntityFromNBT(NBTTagCompound NBT) {
		this.xTile = NBT.getShort("xTile");
		this.yTile = NBT.getShort("yTile");
		this.zTile = NBT.getShort("zTile");
		this.inTile = (NBT.getByte("inTile") & 0xFF);
		this.inData = (NBT.getByte("inData") & 0xFF);
		this.arrowShake = (NBT.getByte("shake") & 0xFF);
		this.inGround = (NBT.getByte("inGround") == 1);
		if (NBT.hasKey("pickup"))
		{
		  this.canBePickedUp = NBT.getByte("pickup");
		}
		else if (NBT.hasKey("player"))
		{
		  this.canBePickedUp = (NBT.getBoolean("player") ? 1 : 0);
		}
	}
}
