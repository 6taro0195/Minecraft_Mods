package jojobadv.Entities.Testmob;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityTimer extends Entity {
	
	public EntityLivingBase user;
	private int count;
	private float watchRotation;
	
    public EntityTimer( World world )
    {
    	super(world);
    	
        ignoreFrustumCheck = true;		// 中心が画面から外れても描画される
        preventEntitySpawning = true;
        setSize(0.2F, 0.2F);			// サイズを設定　平面上の横と奥行きサイズ、高さ
        yOffset = 0.0F;					// 高さを設定
    	this.shouldRenderInPass(-2);
    }
    
    /** ストップウォッチのコンストラクタ */
    public EntityTimer( World world, EntityLivingBase userLiving )
    {
        this(world);
        
        user = userLiving;
        itemEffectFollowUser(this, user, 1.2D, 0F);
    }
    
    @Override
    public void onUpdate()
    {
    	if( ticksExisted > 100 )
    	{
    		// 消滅させる
    		if( !worldObj.isRemote )
    		{
    			setDead();
    		}
    		return;
    	}
    	
    	// 使用者がいない場合
    	if( user == null )
    	{
    		// 消滅させる
    		if( !worldObj.isRemote )
    		{
    			setDead();
    		}
    		return;
    	}
    	
    	itemEffectFollowUser(this, user, 1.2D, 0F);
    }
    
	public static void itemEffectFollowUser(Entity itemEntity, Entity userEntity, double lengthToUser, float positionAngle)
	{
		if(userEntity != null)
		{
			double posX, posY, posZ;

				//yawが90度の場合は1を出すためlengthToUserがかけられる
				posX = userEntity.posX - Math.sin((userEntity.rotationYaw + positionAngle) / 180F * 3.141593F) * Math.cos(userEntity.rotationPitch / 180F * 3.141593F) * lengthToUser;
				posY = userEntity.posY - Math.sin(userEntity.rotationPitch / 180F * 3.141593F) * lengthToUser +  (double)userEntity.getEyeHeight() - 0.5D;//若干目の高さより下に設置
    			posZ = userEntity.posZ + Math.cos((userEntity.rotationYaw + positionAngle) / 180F * 3.141593F) * Math.cos(userEntity.rotationPitch / 180F * 3.141593F) * lengthToUser;
				
			
    		itemEntity.motionX = userEntity.motionX + (posX - itemEntity.posX);
    		itemEntity.motionY = userEntity.motionY + (posY - itemEntity.posY);
    		itemEntity.motionZ = userEntity.motionZ + (posZ - itemEntity.posZ);
    		itemEntity.setPosition(posX, posY, posZ);
		}
	}
    
	@Override
	protected void entityInit() {		
	}

	@Override
	protected void readEntityFromNBT(NBTTagCompound p_70037_1_) {	
	}

	@Override
	protected void writeEntityToNBT(NBTTagCompound p_70014_1_) {
	}
	
	
}
