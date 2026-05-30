package jojobadv.Key;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import jojobadv.Entities.EntityStandBase;
import jojobadv.ModBase.ExtendedPlayerJojoBAdvProperties;
import jojobadv.Reference.StandSet;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class EventKeyPressed
implements IMessage {

    public byte key;

    public EventKeyPressed() {}

    public EventKeyPressed(byte k) {
    	this.key = k;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
    	this.key = buf.readByte();
    }

    @Override
    public void toBytes(ByteBuf buf) {
    	buf.writeByte(this.key);
    }

    public static class EventKeyPressedHandler
    implements IMessageHandler<EventKeyPressed, IMessage>
    {
        public IMessage onMessage(EventKeyPressed message, MessageContext ctx) {

        	//キーを押したプレイヤーを取得
        	EntityPlayer entityPlayer = ctx.getServerHandler().playerEntity;
        	//プレイヤーがいるワールドを取得
        	World world = entityPlayer.worldObj;
    		if (!world.isRemote) {

    			if(entityPlayer != null) {

    				ExtendedPlayerJojoBAdvProperties JojoPro = (ExtendedPlayerJojoBAdvProperties)entityPlayer.getExtendedProperties("EXJOJOPRO");
    				if(JojoPro != null) {

    					if(!entityPlayer.isSneaking()) {

    						//keyの値を取得
    						byte key = message.key;

    						//スポーン
    						if(key == (byte)47) {
    							message.StandSummon(entityPlayer, world);
    							return null;
    						}
    						else {
    							message.StandSkill(entityPlayer, world, key);
    							return null;
    						}
    					}
    				}
    			}
    		}
    		return null;
        }
    }

    public void StandSummon(EntityPlayer player, World world) {

    	ExtendedPlayerJojoBAdvProperties JojoPro = (ExtendedPlayerJojoBAdvProperties)player.getExtendedProperties("EXJOJOPRO");
    	int standID = JojoPro.getPlayerStandID();

    	String entityToSpawnName;

    	entityToSpawnName = StandSet.getEntityToSpawnName(standID);;

    	EntityStandBase theMob = (EntityStandBase) EntityList.createEntityByName(entityToSpawnName, player.worldObj);

    	if(theMob != null) {

    		if(this.key == (byte)47) {

    			boolean standCheck = JojoPro.getStandOn();

    				if(standCheck) {
    					JojoPro.setStandOn(false);
    				}
    				else {
                    	JojoPro.setStandOn(true);
                    	theMob.setLocationAndAngles(player.posX + 0.1D, player.posY, player.posZ, player.rotationYaw, player.rotationPitch);
                		theMob.setMaster(player.getCommandSenderName());
                		theMob.setMastername(player.getDisplayName());
                		player.worldObj.spawnEntityInWorld(theMob);
                		theMob.bespawn();
                		return;
    				}
    		}
    	}
    }

    public int StandSkill(EntityPlayer player, World world, byte key) {

    	ExtendedPlayerJojoBAdvProperties JojoPro = (ExtendedPlayerJojoBAdvProperties)player.getExtendedProperties("EXJOJOPRO");
    	boolean standCheck = JojoPro.getStandOn();
    	int standID = JojoPro.getPlayerStandID();

    	if(standCheck) {

			//Entityの数を取得
			for (int i = 0; i < world.loadedEntityList.size(); i++) {

				//Entityを取得
				Entity entity1 = (Entity)world.loadedEntityList.get(i);

				if(entity1 instanceof EntityStandBase) {

					int k = key;
					EntityStandBase one = (EntityStandBase) entity1;
					if(player == one.getMaster()) {
						
						if(k != 110) {
							
							one.setSkill(k);
						}
						else {
							
							if(!one.skill[1]) {
								
								one.setSkill(k);
							}
						}
					}
				}
			}
    	}
		return 0;
    }
}
