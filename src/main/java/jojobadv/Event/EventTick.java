package jojobadv.Event;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import jojobadv.Key.EventKeyPressed;
import jojobadv.ModBase.ClientProxy;
import jojobadv.ModBase.JojoBAdv;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

public class EventTick {
	
	@SubscribeEvent
	public void onPlayerUpdate(TickEvent.PlayerTickEvent event) {
		
		if(event.player != null) {
			if(ClientProxy.lctrlkeys.getIsKeyPressed()) {
				
				EntityPlayer player = Minecraft.getMinecraft().thePlayer;    
                
				if (player != null) {                                        
					JojoBAdv.K.sendToServer(new EventKeyPressed((byte) 10)); 
				}                                                            
			}
			else {
				
				EntityPlayer player = Minecraft.getMinecraft().thePlayer;    
                
				if (player != null) {                                        
					JojoBAdv.K.sendToServer(new EventKeyPressed((byte) 110)); 
				}
			}
		}
	}
}
