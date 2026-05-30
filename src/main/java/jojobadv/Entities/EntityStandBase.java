package jojobadv.Entities;

import static jojobadv.Reference.Statics.Skill.*;

import jojobadv.Anim.Skill1_Anim;
import jojobadv.ModBase.ExtendedPlayerJojoBAdvProperties;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class EntityStandBase extends EntityCreature implements IAnimatedEntity {

	private EntityLivingBase master = null;
	private String mastername;
	private boolean imitation = false;

	protected boolean standOn = true;

	public boolean[] skill = new boolean[10];
	public boolean skillD = false;
	public boolean rotation = true;

	protected int animID, animTick;

	public EntityStandBase(World par1World) {
		super(par1World);
		this.animID = 0;
		this.animTick = 0;
		tasks.addTask(2, new Skill1_Anim(this));
	}

	@Override
	protected void applyEntityAttributes() {
		super.applyEntityAttributes();
	}

	@Override
	public boolean canRenderOnFire() {
		return false;
	}

	@Override
	public boolean isAIEnabled() {
		return true;
	}

	@Override
	protected void entityInit() {
		super.entityInit();
		dataWatcher.addObject(2, Integer.valueOf(0));
		dataWatcher.addObject(4, Integer.valueOf(0));
		dataWatcher.addObject(5, Integer.valueOf(0));
		dataWatcher.addObject(12, Integer.valueOf(0));
		dataWatcher.addObject(13, Integer.valueOf(0));
	}

	public void bespawn() {
	}

	@Override
	public void onUpdate() {
		super.onUpdate();
		//落下したときのダメージ
		this.fallDistance = 0.0F;

		//increment the animTick if there is an animation playing
		if (animID != 0)
			animTick++;

		if (!this.worldObj.isRemote) {
			/*
			 * プレイヤーがいない場合
			 * ※この処理がないとプレイヤーがワールドから出た時スタンドがデスポーンせず、
			 * 次ワールドに入った時スタンドのプレイヤーが未設定状態になり、勝手にうろうろする
			 */
			if (getMaster() == null) {
				setDead();
			} else {
				try {
					setHealth(1000.0F);
				} catch (ClassCastException localClassCastException) {
				}

				//プレイヤーが死んだ時
				if (getMaster().isDead) {
					setDead();
				}

				if (getMaster().fallDistance < 5.0F) {
					getMaster().fallDistance = 0.0F;
				} else {
					getMaster().fallDistance -= 4.0F;
				}
				EntityPlayer thePlayer = getMaster();
				ExtendedPlayerJojoBAdvProperties props = ExtendedPlayerJojoBAdvProperties.get(thePlayer);

				if (!props.getStandOn()) {
					bespawn();
					setDead();
				} else {

					if (rotation) {
						this.rotationYawHead = this.getMaster().rotationYaw;
						this.setRotation(this.getMaster().rotationYaw, this.getMaster().rotationPitch);
					}

					fallowmaster();
				}
			}
		}
	}

	/*
	 *スタンドがプレイヤーについてくるようになる
	 *※pos、motionの違い
	 *posは現在のentityの位置
	 *motionは次に移動する位置?
	 */
	protected void fallowmaster() {
		Entity entity = null;
		double d5 = getMaster().getDistanceSq(this.posX, this.posY, this.posZ);
		double r = 1.5D;
		//14.137166941154069573081895224758
		double max = (4 / 3) * Math.PI * r * r * r;
		/*double tp = 201.06192982974676D;*/
		//4.1887902047863909846168578443727
		double closet = (4 / 3) * Math.PI * 1 * 1 * 1;
		if (d5 >= closet) {
			if (d5 < max) {
				entity = getMaster();
				double dx = this.posX - entity.posX;
				double dy = this.posY - entity.posY;
				double dz = this.posZ - entity.posZ;
				float impower = (float) d5 / 60.0F;

				if (dx > 0.0D) {
					this.motionX += -impower;
				}
				if (dx < 0.0D) {
					this.motionX += impower;
				}

				if (dy > 0.0D) {
					this.motionY += -impower;
				}
				if (dy < 0.0D) {
					this.motionY += impower;
				}

				if (dz > 0.0D) {
					this.motionZ += -impower;
				}
				if (dz < 0.0D) {
					this.motionZ += impower;
				}

			} else if (!this.worldObj.isRemote) {
				setPosition(getMaster().posX, getMaster().posY, getMaster().posZ);
			}
		}
	}

	//変数にプレイヤーのエンティティを指定
	public void setMaster(String par1Str) {
		if (!this.worldObj.isRemote) {
			this.master = this.worldObj.getPlayerEntityByName(par1Str);
		}
	}

	public EntityPlayer getMaster() {
		return (EntityPlayer) this.master;
	}

	//変数に指定したプレイヤーの名前を代入
	public void setMastername(String par1Str) {

		if (!this.worldObj.isRemote) {
			this.mastername = par1Str;
		}
	}

	public String getMastername() {

		if (!this.worldObj.isRemote) {
			if (getMaster() == null) {
				String name = this.mastername;
				return name;
			}

			String name = getMaster().getDisplayName();
			return name;
		}

		return "client";
	}

	public void setdummy(boolean b) {
		this.imitation = b;
	}

	public boolean getdummy() {
		return this.imitation;
	}

	public void setSkill(int key) {

		if (key != 20) {
			switch (key) {

			default:
				break;
			case 0:
				dataWatcher.updateObject(2, Integer.valueOf(dataWatch_Flags_0));
				break;
			case 1:
				dataWatcher.updateObject(2, Integer.valueOf(dataWatch_Flags_1));
				break;
			case 3:
				dataWatcher.updateObject(4, Integer.valueOf(dataWatch_Flags_0));
				break;
			case 10:
				dataWatcher.updateObject(5, Integer.valueOf(dataWatch_Flags_0));
				break;
			case 50:
				dataWatcher.updateObject(13, Integer.valueOf(dataWatch_Flags_0));
				break;
			case 100:
				dataWatcher.updateObject(2, Integer.valueOf(0));
				break;
			case 102:
				dataWatcher.updateObject(4, Integer.valueOf(0));
				break;
			case 110:
				dataWatcher.updateObject(5, Integer.valueOf(0));
				break;
			case 150:
				dataWatcher.updateObject(13, Integer.valueOf(0));
				break;
			}
		} else if (key == 20) {

			if ((dataWatcher.getWatchableObjectInt(12) & dataWatch_Flags_0) > 0) {
				dataWatcher.updateObject(12, Integer.valueOf(0));
			} else {
				dataWatcher.updateObject(12, Integer.valueOf(dataWatch_Flags_0));
			}
		}
	}

	public boolean getSkill(int value) {

		switch (value) {
		default:
			return false;
		case 0:
			return (dataWatcher.getWatchableObjectInt(2) & dataWatch_Flags_0) > 0;
		case 1:
			return (dataWatcher.getWatchableObjectInt(2) & dataWatch_Flags_1) > 0;
		case 3:
			return (dataWatcher.getWatchableObjectInt(4) & dataWatch_Flags_0) > 0;
		case 10:
			return (dataWatcher.getWatchableObjectInt(5) & dataWatch_Flags_0) > 0;
		case 50:
			return (dataWatcher.getWatchableObjectInt(13) & dataWatch_Flags_0) > 0;
		}
	}

	public void updataSkill(int value) {

		boolean allsk = false;
		for (int i = 0; value >= i; i++) {

			allsk = skill[i];
			if (allsk)
				break;
		}

		if (((value >= 0 ? !allsk : true) && !getSkill(10)) || this.skill[0])
			this.skill[0] = getSkill(0);

		if ((value >= 1 ? !allsk : true) || this.skill[1])
			this.skill[1] = getSkill(0) && getSkill(10);

		if ((value >= 3 ? !allsk : true) || this.skill[3])
			this.skill[3] = getSkill(3);

		if(getSkill(50))
			this.skillD = true;
		else
			this.skillD = false;

		if ((getMaster() instanceof EntityPlayer)) {

			if (getMaster().swingProgressInt != 0 && !(getSkill(50)))
				setSkill(50);
			else if(getMaster().swingProgressInt == 0)
				setSkill(150);

		}

	}

	public boolean blockdestroy() {
		return (dataWatcher.getWatchableObjectInt(12) & dataWatch_Flags_0) > 0;
	}

	//左クリックした時
	public boolean attackSwing(EntityPlayer player) {
		KeyBinding attack = Minecraft.getMinecraft().gameSettings.keyBindAttack;

		if (player.isSwingInProgress) {
			if (attack.getIsKeyPressed()) {
				return true;
			}
		}
		return false;
	}

	/*
	 * Implemented method from IAnimatedEntity.
	 * Set the animID field to the id in the parameter.
	 */
	@Override
	public void setAnimID(int id) {
		animID = id;
	}

	/*
	 * Implemented method from IAnimatedEntity.
	 * Set the animTick field to the tick in the parameter.
	 */
	@Override
	public void setAnimTick(int tick) {
		animTick = tick;
	}

	/*
	 * Implemented method from IAnimatedEntity.
	 * Return the animID.
	 */
	@Override
	public int getAnimID() {
		return animID;
	}

	/*
	 * Implemented method from IAnimatedEntity.
	 * Return the animTick.
	 */
	@Override
	public int getAnimTick() {
		return animTick;
	}

	@Override
	public void writeEntityToNBT(NBTTagCompound nbttagcompound) {
		super.writeEntityToNBT(nbttagcompound);
		if (getMastername() == null) {
			nbttagcompound.setString("Owner", "");
		} else {
			nbttagcompound.setString("Owner", getMastername());
		}
	}

	@Override
	public void readEntityFromNBT(NBTTagCompound nbttagcompound) {
		super.readEntityFromNBT(nbttagcompound);
		this.mastername = nbttagcompound.getString("Owner");
		setMaster(this.mastername);
		setMastername(this.mastername);
	}

	protected void playStepSound(int par1, int par2, int par3, int par4) {
	}

}