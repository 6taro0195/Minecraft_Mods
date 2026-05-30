package jojobadv.Entities.Stand;

import jojobadv.Entities.EntityStandBase;
import jojobadv.Entities.EntityStandBase_punch;
import jojobadv.Entities.EntityTimeStop;
import jojobadv.Entities.Punch.EntityStarplatinum_punchL;
import jojobadv.Entities.Punch.EntityStarplatinum_punchR;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class EntityStarplatinum extends EntityStandBase {

	public boolean timestop = false;

	public int oratick = 0;
	public int oratickr = 0;
	public int timestoptick = 0;

	private EntityTimeStop TS;
	private EntityStarplatinum[] SP = new EntityStarplatinum[2];
	private int number;

	public EntityStarplatinum(World par1world) {
		super(par1world);
		this.setSize(1.0F, 2.7F);
		animID = 0;
		animTick = 0;
	}

	@Override
	public boolean attackEntityFrom(DamageSource par1DamageSource, float par2) {
		return false;
	}

	@Override
	protected boolean canDespawn() {
		return false;
	}

	@Override
	public void onUpdate() {
		super.onUpdate();
		this.updataSkill(2);

		if ((getMaster() instanceof EntityPlayer)) {
			if (!this.getdummy()) {

				//オララッシュ

				if (skillD) {
					oratick++;

					if(oratick == 3)
						spawnPunch(new EntityStarplatinum_punchL(this.worldObj, this, 2.0F));

				}
				else
					oratick = 0;


				//八方オラオラ
				if (skill[0]) {
					this.oratickr += 1;

					for (int i = 0; i < 4; ++i) {
						spawnPunch(new EntityStarplatinum_punchL(this.worldObj, this, 2.0F));
						spawnPunch(new EntityStarplatinum_punchR(this.worldObj, this, 2.0F));
					}

					if (this.oratickr >= 100) {
						setSkill(100);
						this.oratickr = 0;
					}
				}

				if (skill[1]) {
					this.oratickr += 1;

					if (oratickr == 1) {
						this.rotation = false;
						this.sk2motion(this.worldObj, 0);
						this.sk2motion(this.worldObj, 1);
					}

					boolean sp0 = SP[0] != null;
					boolean sp1 = SP[1] != null;

					if (skill[3])
						SP[0].setSkill(3);

					if (skill[3])
						SP[1].setSkill(3);

					this.posX = this.getMaster().posX - 1.2;
					this.posZ = this.getMaster().posZ;
					this.rotationYaw = 90;
					this.rotationPitch = 0;

					for (int i = 0; i < 10; ++i) {
						spawnPunch(new EntityStarplatinum_punchL(this.worldObj, this, 2.0F));
						spawnPunch(new EntityStarplatinum_punchR(this.worldObj, this, 2.0F));
					}

					if (this.oratickr >= 60) {
						setSkill(100);
						setSkill(110);
						this.oratickr = 0;
						this.rotation = true;

						if (SP[0] != null)
							SP[0].setDead();

						if (SP[1] != null)
							SP[1].setDead();
					}
				}

				//時止め
				if (skill[3]) {
					timestoptick += 1;

					if (timestoptick == 1) {
						spawnTimeStopEntity(this, this.worldObj, 150);
					}

					if (this.timestoptick >= 150) {
						setSkill(102);
						this.timestoptick = 0;
					}
				}
			} else {

				if (this.number == 0) {
					this.posX = this.getMaster().posX + 1.2;
					this.posZ = this.getMaster().posZ + 1.2;
					this.rotationYaw = -50;
					this.rotationPitch = 0;
				}

				else if (this.number == 1) {
					this.posX = this.getMaster().posX + 1.2;
					this.posZ = this.getMaster().posZ - 1.2;
					this.rotationYaw = -120;
					this.rotationPitch = 0;
				}
			}
		}
	}

	public void spawnPunch(EntityStandBase_punch punch) {
		EntityStandBase_punch entityarrow = punch;
		entityarrow.setIsCritical(true);
		this.worldObj.spawnEntityInWorld(entityarrow);
	}

	public void sk2motion(World world, int i) {

		EntityPlayer player = this.getMaster();

		if (i == 0 || i == 1) {
			SP[i] = new EntityStarplatinum(world);

			if (i == 0) {
				SP[i].setLocationAndAngles(player.posX + 1.2, player.posY, player.posZ + 1.2, -50, 0);
			} else {
				SP[i].setLocationAndAngles(player.posX + 1.2, player.posY, player.posZ - 1.2, -120, 0);
			}

			SP[i].setMaster(player.getCommandSenderName());
			SP[i].setMastername(player.getDisplayName());
			world.spawnEntityInWorld(SP[i]);
			SP[i].setSkill(0);
			SP[i].rotation = false;
			SP[i].setdummy(true);
			SP[i].number = i;
		}
	}

	public void spawnTimeStopEntity(EntityStandBase stand, World world, int value) {
		TS = new EntityTimeStop(stand.worldObj);
		TS.setSpawnedBy(stand);
		TS.setLocationAndAngles(stand.posX, stand.posY, stand.posZ, stand.rotationYaw, stand.rotationPitch);
		TS.setStopLength(value);
		world.spawnEntityInWorld(TS);
	}

	@Override
	public void writeEntityToNBT(NBTTagCompound nbt) {
		super.writeEntityToNBT(nbt);
	}

	@Override
	public void readEntityFromNBT(NBTTagCompound nbt) {
		super.readEntityFromNBT(nbt);
	}
}
