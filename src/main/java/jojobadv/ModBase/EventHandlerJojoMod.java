package jojobadv.ModBase;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;


public class EventHandlerJojoMod {
		
    @SubscribeEvent
    public void onEntityConstructing(EntityEvent.EntityConstructing event) {
        if ((event.entity instanceof EntityPlayer)) {
            ExtendedPlayerJojoBAdvProperties.register((EntityPlayer)event.entity);
            ExtendedPlayerJojoBAdvProperties.get((EntityPlayer)event.entity);
        }
    }
      
    @SubscribeEvent
    public void onPlayerUpdate(TickEvent.PlayerTickEvent event)
    {
      EntityPlayer player = event.player;
      player.onLivingUpdate();
      player.onUpdate();
      
    }
        
    @SubscribeEvent
    public void onClonePlayer(PlayerEvent.Clone event)
    {
      if (!event.wasDeath)
      {
        NBTTagCompound compound = new NBTTagCompound();
        ExtendedPlayerJojoBAdvProperties.get(event.original).saveNBTData(compound);
        ExtendedPlayerJojoBAdvProperties.get(event.entityPlayer).loadNBTData(compound);
      }
      else if (event.wasDeath)
      {
          NBTTagCompound compound = new NBTTagCompound();
          ExtendedPlayerJojoBAdvProperties.get(event.original).saveNBTData(compound);
          ExtendedPlayerJojoBAdvProperties.get(event.entityPlayer).loadNBTData(compound);
          ExtendedPlayerJojoBAdvProperties.get(event.entityPlayer).setStandRemoved();
      }
    }            
}
