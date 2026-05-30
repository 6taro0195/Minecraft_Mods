package jojobadv.ModBase;

import cpw.mods.fml.common.gameevent.TickEvent;
import jojobadv.Entities.EntityTimeStop;


public class CommonTickHandler {
	
	public int attacktimetick = 0;
	public CommonTickHandler() {}		
	
	@cpw.mods.fml.common.eventhandler.SubscribeEvent
	public void worldtick(TickEvent.WorldTickEvent event) {

	}
	
	@cpw.mods.fml.common.eventhandler.SubscribeEvent
	public void player(TickEvent.PlayerTickEvent event) {
		if(EntityTimeStop.attacktime) {
			this.attacktimetick++;
			if(this.attacktimetick >= 20) {
				EntityTimeStop.attacktime = false;
				this.attacktimetick = 0;
			}
		}
	}
}
