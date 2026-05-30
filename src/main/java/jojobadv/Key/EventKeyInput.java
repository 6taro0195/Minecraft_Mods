package jojobadv.Key;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;
import jojobadv.ModBase.ClientProxy;
import jojobadv.ModBase.JojoBAdv;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

public class EventKeyInput {

	 @SubscribeEvent
	 public void onKeyInput(InputEvent.KeyInputEvent event)
	 {

		 if (ClientProxy.vkeys.isPressed()) {

			 EntityPlayer player = Minecraft.getMinecraft().thePlayer;

			 if (player != null) {
			 	JojoBAdv.K.sendToServer(new EventKeyPressed((byte) 47));
			 }
		 }

		 if (ClientProxy.fkeys.isPressed()) {

			 EntityPlayer player = Minecraft.getMinecraft().thePlayer;

			 if (player != null) {
			 	JojoBAdv.K.sendToServer(new EventKeyPressed((byte) 0));
			 }
		 }

		 if (ClientProxy.gkeys.isPressed()) {

			 EntityPlayer player = Minecraft.getMinecraft().thePlayer;

			 if (player != null) {
			 	JojoBAdv.K.sendToServer(new EventKeyPressed((byte) 3));
			 }
		 }

		 if(ClientProxy.xkeys.isPressed()) {

			 EntityPlayer player = Minecraft.getMinecraft().thePlayer;

			 if (player != null) {
			 	JojoBAdv.K.sendToServer(new EventKeyPressed((byte) 20));
			 }
		 }
	 }
}
