package jojobadv.Entities;

import java.util.HashMap;
import java.util.List;

import jojobadv.Entities.Stand.EntityStarplatinum;
import jojobadv.ModBase.CommonProxy;
import jojobadv.ModBase.ExtendedPlayerJojoBAdvProperties;
import jojobadv.ModBase.JojoBAdv;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class EntityTimeStop extends EntityLiving {

	public static boolean worldST;
	public static boolean attacktime;

	private HashMap entityPos;
	private HashMap entityVelocity;
	private HashMap livingData;
	private HashMap targetList;
	private HashMap ignitedList;
	private HashMap healthList;
	private HashMap TNTList;
	private HashMap mobTime;
	public HashMap totalDamageList;
	private long worldTime;

	private double worldScale = 1000.0D;
	private int entListLength = 0;

	private CommonProxy ComPro = JojoBAdv.proxy;

	public EntityTimeStop(World par1World) {
		super(par1World);
		setSize(0.0F, 0.0F);

		this.entityPos = new HashMap();
		this.entityVelocity = new HashMap();
		this.livingData = new HashMap();
		this.targetList = new HashMap();
		this.ignitedList = new HashMap();
		this.healthList = new HashMap();
		this.TNTList = new HashMap();
		this.mobTime = new HashMap();

		this.worldTime = par1World.getWorldInfo().getWorldTime();
		this.totalDamageList = new HashMap();

		this.worldST = true;
	}

	@Override
	public void entityInit() {
		super.entityInit();
		dataWatcher.addObject(2, Integer.valueOf(0));
	}

	@Override
	public void onUpdate() {
		super.onUpdate();
		this.fallDistance = 0.0F;

		stoptrigger();
		//飛び道具用
		stoparrow();
		if (getSpawnedBy() != null) {
			if ((getSpawnedBy().isDead) || (this.ticksExisted > getStopLength())) {
				gotime();
			}
		}
	}

	public void stoptrigger() {
		for (int i = 0; i < this.worldObj.loadedEntityList.size(); i++) {
			Entity entity = (Entity) this.worldObj.loadedEntityList.get(i);

			if (entity instanceof EntityPlayer) {
				boolean isMoveSpeed = ((EntityLivingBase) entity).isPotionActive(Potion.blindness.getId());
				if (isMoveSpeed) {
					timestop(entity);
				}
			}

			if (entity instanceof EntityStarplatinum) {
				EntityStarplatinum SP = (EntityStarplatinum) entity;
				boolean N = SP.getSkill(3);
				if (!N) {
					timestop(entity);
				}
			}

			if (noStop(entity)) {
				timestop(entity);
			}
		}
	}

	public void gotime() {
		if (!this.worldObj.isRemote) {
			attacktime = true;
			worldST = false;
			setDead();
		}
		for (int i = 0; i < this.worldObj.loadedEntityList.size(); i++) {
			Entity entity = (Entity) this.worldObj.loadedEntityList.get(i);

			int id = entity.getEntityId();

			double[] tempVelocity = new double[3];

			if (!this.entityVelocity.containsKey(Integer.valueOf(id))) {
				this.entityVelocity.put(Integer.valueOf(id), tempVelocity);
			}
			tempVelocity = (double[]) this.entityVelocity.get(Integer.valueOf(id));

			if (this.ComPro.cors()) {
				entity.setVelocity(tempVelocity[0], tempVelocity[1], tempVelocity[2]);
			} else {
				entity.addVelocity(tempVelocity[0], tempVelocity[1], tempVelocity[2]);
			}

			if (entity instanceof EntityArrow) {
				EntityArrow entity2 = (EntityArrow) entity;

				double[] AtempVelocity = new double[3];

				if (this.entityVelocity.containsKey(Integer.valueOf(id))) {
					AtempVelocity = (double[]) this.entityVelocity.get(Integer.valueOf(id));
				}

				entity2.setVelocity(AtempVelocity[0], AtempVelocity[1], AtempVelocity[2]);
			}

			if ((entity instanceof EntityCreeper)) {
				EntityCreeper ec = (EntityCreeper) entity;
				int time = ec.getCreeperState();
				if (!this.ignitedList.containsKey(Integer.valueOf(id)))
					this.ignitedList.put(Integer.valueOf(id), Integer.valueOf(time));
				time = ((Integer) this.ignitedList.get(Integer.valueOf(id))).intValue();
				ec.setCreeperState(time);
				entity = ec;
			}

			if ((entity instanceof EntityLiving)) {
				EntityLiving el = (EntityLiving) entity;
				float[] health = new float[2];

				if ((this.totalDamageList != null) && (this.totalDamageList.containsKey(Integer.valueOf(id)))) {

					Object[] damage = (Object[]) this.totalDamageList.get(Integer.valueOf(id));
					DamageSource source = (DamageSource) damage[0];
					float totalDamage = ((Float) damage[1]).floatValue();

					el.attackEntityFrom(source, totalDamage);
				}
			}
		}
	}

	public void timestop(Entity entity) {

		this.lastTickPosX = this.posX;
		this.lastTickPosY = this.posY;
		this.lastTickPosZ = this.posZ;
		this.posX += this.motionX;
		this.posY += this.motionY;
		this.posZ += this.motionZ;
		this.motionX *= 0.7D;
		this.motionY *= 0.7D;
		this.motionZ *= 0.7D;

		setPosition(this.posX, this.posY, this.posZ);

		//時間を設定(時間を止める)
		this.worldObj.getWorldInfo().setWorldTime(this.worldTime);

		if ((entity instanceof EntityArrow)) {
			return;
		}

		int id = entity.getEntityId();

		//Entityのそれぞれのボジションを取得
		double[] tempPos = { entity.posX, entity.posY, entity.posZ, entity.rotationPitch, entity.rotationYaw,
				entity.fallDistance };
		double[] tempVelocity = { entity.motionX, entity.motionY, entity.motionZ };
		//スポーンしてからいくらtickがたっているか(?)
		int ticks = entity.ticksExisted;

		//キーが存在するか(存在しなかったらfalse)
		if (!this.entityPos.containsKey(Integer.valueOf(id))) {
			//キーを設定
			this.entityPos.put(Integer.valueOf(id), tempPos);
		}
		tempPos = (double[]) this.entityPos.get(Integer.valueOf(id));

		if (!this.entityVelocity.containsKey(Integer.valueOf(id))) {
			this.entityVelocity.put(Integer.valueOf(id), tempVelocity);
		}

		tempVelocity = (double[]) this.entityVelocity.get(Integer.valueOf(id));

		if (!this.mobTime.containsKey(Integer.valueOf(id))) {
			this.mobTime.put(Integer.valueOf(id), Integer.valueOf(ticks));
		}

		//Entityの位置の設定(つまりEntityのすべての動きが止まる)
		entity.ticksExisted = ((Integer) this.mobTime.get(Integer.valueOf(id))).intValue();
		entity.lastTickPosX = tempPos[0];
		entity.lastTickPosY = tempPos[1];
		entity.lastTickPosZ = tempPos[2];
		entity.prevPosX = tempPos[0];
		entity.prevPosY = tempPos[1];
		entity.prevPosZ = tempPos[2];
		entity.setPosition(tempPos[0], tempPos[1], tempPos[2]);
		entity.prevRotationPitch = ((float) tempPos[3]);
		entity.prevRotationYaw = ((float) tempPos[4]);
		entity.rotationPitch = ((float) tempPos[3]);
		entity.rotationYaw = ((float) tempPos[4]);
		entity.fallDistance = ((float) tempPos[5]);
		if (this.ComPro.cors()) {
			entity.setVelocity(0.0D, 0.0D, 0.0D);
		} else {
			//entity.addVelocity(-entity.motionX, -entity.motionX, -entity.motionX);

			entity.motionX = 0.0D;
			entity.motionY = 0.0D;
			entity.motionZ = 0.0D;
		}

		if ((entity instanceof EntityLiving)) {
			EntityLiving el = (EntityLiving) entity;
			double[] temp = { el.rotationYawHead, el.renderYawOffset, el.attackTime };

			if (!this.livingData.containsKey(Integer.valueOf(id))) {
				this.livingData.put(Integer.valueOf(id), temp);
			}

			temp = (double[]) this.livingData.get(Integer.valueOf(id));

			el.prevRotationYawHead = ((float) temp[0]);
			el.prevRenderYawOffset = ((float) temp[1]);
			el.rotationYawHead = ((float) temp[0]);
			el.renderYawOffset = ((float) temp[1]);
			el.attackTime = ((int) temp[2]);

			float[] health = { el.getHealth(), el.getHealth() };
			if (!this.healthList.containsKey(Integer.valueOf(id))) {
				this.healthList.put(Integer.valueOf(id), health);
			}
			health = (float[]) this.healthList.get(Integer.valueOf(id));
			health[1] -= health[0] - el.getHealth();

			el.setHealth(health[0]);

			entity = el;
		}

		if ((entity instanceof EntityCreature)) {

			EntityCreature ec = (EntityCreature) entity;
			Entity target = ec.getAttackTarget();
			if (!this.targetList.containsKey(Integer.valueOf(id))) {
				this.targetList.put(Integer.valueOf(id), target);
			}
			//targetを外す
			ec.setTarget(null);
			entity = ec;
		}

		if ((entity instanceof EntityCreeper)) {
			EntityCreeper ec = (EntityCreeper) entity;
			int time = ec.getCreeperState();
			if (!this.ignitedList.containsKey(Integer.valueOf(id)))
				this.ignitedList.put(Integer.valueOf(id), Integer.valueOf(time));
			time = ((Integer) this.ignitedList.get(Integer.valueOf(id))).intValue();
			ec.setCreeperState(0);
			entity = ec;
		}

		if ((entity instanceof EntityTNTPrimed)) {
			EntityTNTPrimed ec = (EntityTNTPrimed) entity;
			int time = ec.fuse;
			if (!this.TNTList.containsKey(Integer.valueOf(id)))
				this.TNTList.put(Integer.valueOf(id), Integer.valueOf(time));
			time = ((Integer) this.TNTList.get(Integer.valueOf(id))).intValue();
			ec.fuse = time;
			entity = ec;
		}
	}

	public void stoparrow() {

		for (int i = 0; i < this.worldObj.loadedEntityList.size(); i++) {
			Entity entity = (Entity) this.worldObj.loadedEntityList.get(i);
			int id = entity.getEntityId();

			if (entity instanceof EntityArrow) {

				EntityArrow entity2 = (EntityArrow) entity;

				if (entity2.ticksExisted >= 1) {

					double[] tempPos = { entity2.posX, entity2.posY, entity2.posZ, entity2.rotationPitch,
							entity2.rotationYaw, entity2.fallDistance };
					double[] tempVelocity = { entity2.motionX, entity2.motionY, entity2.motionZ };

					//キーが存在するか(存在しなかったらfalse)
					if (!this.entityPos.containsKey(Integer.valueOf(id))) {
						//キーを設定
						this.entityPos.put(Integer.valueOf(id), tempPos);
					}
					tempPos = (double[]) this.entityPos.get(Integer.valueOf(id));

					if (!this.entityVelocity.containsKey(Integer.valueOf(id))) {
						this.entityVelocity.put(Integer.valueOf(id), tempVelocity);
					}
					tempVelocity = (double[]) this.entityVelocity.get(Integer.valueOf(id));

					entity2.lastTickPosX = tempPos[0];
					entity2.lastTickPosY = tempPos[1];
					entity2.lastTickPosZ = tempPos[2];
					entity2.prevPosX = tempPos[0];
					entity2.prevPosY = tempPos[1];
					entity2.prevPosZ = tempPos[2];
					entity2.setPosition(tempPos[0], tempPos[1], tempPos[2]);
					entity2.prevRotationPitch = ((float) tempPos[3]);
					entity2.prevRotationYaw = ((float) tempPos[4]);
					entity2.rotationPitch = ((float) tempPos[3]);
					entity2.rotationYaw = ((float) tempPos[4]);
					entity2.fallDistance = ((float) tempPos[5]);
					entity2.setVelocity(0.0D, 0.0D, 0.0D);
				}
			}
		}
	}

	public void setStopLength(int value) {
		this.stopLength = value;

		if (value <= 0) {
			this.stopLength = 150;
		}
	}

	public int getStopLength() {
		return this.stopLength;
	}

	int stopLength = 200;

	public void setSpawnedBy(EntityStandBase stand) {
		this.standSpawnedBy = stand;
	}

	public EntityStandBase getSpawnedBy() {
		return this.standSpawnedBy;
	}

	EntityStandBase standSpawnedBy = null;

	@Override
	public boolean attackEntityFrom(DamageSource par1DamageSource, float par2) {
		return false;
	}

	public List getEntityList() {
		List entList = this.worldObj.getEntitiesWithinAABBExcludingEntity(this,
				AxisAlignedBB.getBoundingBox(this.posX, this.posY, this.posZ, this.posX, this.posY, this.posZ)
						.expand(this.worldScale, this.worldScale, this.worldScale));
		return entList;
	}

	private boolean noStop(Entity entity) {

		if (entity instanceof EntityTimeStop) {
			return false;
		}

		else if ((entity instanceof EntityStarplatinum) || (entity instanceof EntityStandBase_punch)) {
			return false;
		}

		else if (entity instanceof EntityPlayer) {
			return false;
		}
		return true;
	}

	public int getPlayerScale(Entity entity) {
		int targetAmp = 99;

		EntityPlayer targetPlayer = (EntityPlayer) entity;
		ExtendedPlayerJojoBAdvProperties targetPlayerProps = ExtendedPlayerJojoBAdvProperties.get(targetPlayer);
		ExtendedPlayerJojoBAdvProperties playerProps = ExtendedPlayerJojoBAdvProperties.get(getSpawnedBy().getMaster());
		if ((targetPlayerProps.getPlayerStandID() == 3) || (targetPlayerProps.getPlayerStandID() == 4)) {
			targetAmp = -1;
		}
		return targetAmp;
	}

	@Override
	public void readEntityFromNBT(NBTTagCompound p_70037_1_) {
	}

	@Override
	public void writeEntityToNBT(NBTTagCompound p_70014_1_) {
	}
}
