package jojobadv.ModBase;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraftforge.common.IExtendedEntityProperties;

public class ExtendedPlayerJojoBAdvProperties
  implements IExtendedEntityProperties
{
  public static final String EXT_PROP_NAME = "EXJOJOPRO";
  private final EntityPlayer player;
  private int playerStandID;
  private boolean playerStandOn;
  private int playerJojoPower;
  
  public ExtendedPlayerJojoBAdvProperties(EntityPlayer player)
  {
    this.player = player;
    player.getExtendedProperties(null);
    this.playerStandID = 0;
    this.playerJojoPower = 0;
  }
  
  public static final void register(EntityPlayer player)
  {
    if (player.getExtendedProperties(EXT_PROP_NAME) == null)
    {
      player.registerExtendedProperties(EXT_PROP_NAME, new ExtendedPlayerJojoBAdvProperties(player));
    }
  }
  
  public static final ExtendedPlayerJojoBAdvProperties get(EntityLivingBase entity)
  {
    return (ExtendedPlayerJojoBAdvProperties)entity.getExtendedProperties(EXT_PROP_NAME);
  }
  
  public static final ExtendedPlayerJojoBAdvProperties getFromID(int entityID)
  {
	Entity entity = Minecraft.getMinecraft().theWorld.getEntityByID(entityID);
    EntityPlayer entPlayer = (EntityPlayer)entity;
    return (ExtendedPlayerJojoBAdvProperties)entPlayer.getExtendedProperties(EXT_PROP_NAME);
  }
  
  public void saveNBTData(NBTTagCompound compound)
  {
    NBTTagCompound props = new NBTTagCompound();
    props.setInteger("StandID", this.playerStandID);
    props.setBoolean("StandOn", this.playerStandOn);
    props.setInteger("PowerID", this.playerJojoPower);
    compound.setTag(EXT_PROP_NAME, props);
  }
  
  public void loadNBTData(NBTTagCompound compound)
  {
    if (compound.hasKey(EXT_PROP_NAME))
    {
      NBTTagCompound propertyData = compound.getCompoundTag(EXT_PROP_NAME);
      this.playerStandID = propertyData.getInteger("StandID");
      this.playerStandOn = propertyData.getBoolean("StandOn");
      this.playerJojoPower = propertyData.getInteger("PowerID");
    }
  }
  
  public void init(Entity entity, World world) {}
  
  public void setPlayerStandID(int value)
  {
    this.playerStandID = value;
  }
  
  public int getPlayerStandID()
  {
    return this.playerStandID;
  }
   
  public void setStandOn(boolean value)
  {
    this.playerStandOn = value;
  }
  
  public boolean getStandOn()
  {
    return this.playerStandOn;
  }
 
  public void setStandRemoved()
  {
    setStandOn(false);
    setPlayerStandID(0);
  }

  public void setJojoPower(int value)
  {
    this.playerJojoPower = value;
  }

  public int getJojoPower()
  {
    return this.playerJojoPower;
  }
  
  /*public int getSpawnedPower() {
	  List entList = this.player.worldObj.getEntitiesWithinAABB(EntityStarplatinum.class, AxisAlignedBB.getBoundingBox(this.player.posX - 3.0D, this.player.posY - 3.0D, this.player.posZ - 3.0D, this.player.posX + 3.0D, this.player.posY + 3.0D, this.player.posZ + 3.0D));;
	  if (entList != null) {
		  for (int i = 0; i < entList.size(); i++) {
			  EntityStarplatinum power = (EntityStarplatinum)entList.get(i);
			  int id = power.OneStandID;
			  if (power.getMaster().getEntityId() == this.player.getEntityId()) {
				  return 1;
			  }
		  }
	  }		  	  
	  return 0;
  }*/
}
