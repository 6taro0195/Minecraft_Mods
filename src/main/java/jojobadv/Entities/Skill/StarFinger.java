package jojobadv.Entities.Skill;

import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class StarFinger extends Entity {
	
    public StarFinger(World world, Vec3 pos, Vec3 angle)
    {
        super(world);
        setSize(0.1F, 0.1F);
        
    	//初期位置
    	setPosition(pos.xCoord, pos.yCoord, pos.zCoord);
    	
    	//初期角度
    	this.angle = angle;
    	setAngleZ(slope);
    }    
    
	@Override
	protected void entityInit() {
		// TODO 自動生成されたメソッド・スタブ
	}
	
	public void onUpdate() {
		
	}
	
	/**
	 * 角度の更新処理
	 */
	public void updateAngle()
	{
    	float f = MathHelper.sqrt_double(motionX * motionX + motionZ * motionZ);
    	
    	if(!worldObj.isRemote)
    	{
    		rotationYaw = (float)((Math.atan2(motionX, motionZ) * 180D) / 3.1415927410125732D);
			for (rotationPitch = (float)((Math.atan2(motionY, f) * 180D) / 3.1415927410125732D); rotationPitch - prevRotationPitch < -180F; prevRotationPitch -= 360F) { }
			for (rotationPitch = (float)((Math.atan2(motionY, f) * 180D) / 3.1415927410125732D); rotationPitch - prevRotationPitch < -180F; prevRotationPitch -= 360F) { }
        }
        if(rotationYaw - prevRotationYaw > 180F)
        for (; rotationPitch - prevRotationPitch >= 180F; prevRotationPitch += 360F) { }
        for (; rotationYaw - prevRotationYaw < -180F; prevRotationYaw -= 360F) { }
        for (; rotationYaw - prevRotationYaw >= 180F; prevRotationYaw += 360F) { }
        rotationPitch = prevRotationPitch + (rotationPitch - prevRotationPitch) * 1.0F;
	}

	@Override
	protected void readEntityFromNBT(NBTTagCompound p_70037_1_) {
		// TODO 自動生成されたメソッド・スタブ
		
	}
	@Override
	protected void writeEntityToNBT(NBTTagCompound p_70014_1_) {
		// TODO 自動生成されたメソッド・スタブ
		
	}
}
