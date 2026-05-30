package jojobadv.ModBase;

import net.minecraft.entity.player.EntityPlayer;

public class CommonProxy {
	
	public static boolean isMultiplayer = false;
	
	public void render() {}
	
	public void registerClientInfo(){}
	
	public static EntityPlayer thePlayer(){
		return null;}
	
	public boolean cors() {
		return false;
	}
}
