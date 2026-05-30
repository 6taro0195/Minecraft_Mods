package jojobadv.ModBase;

import org.lwjgl.input.Keyboard;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.client.registry.RenderingRegistry;
import jojobadv.Entities.EntityTimeStop;
import jojobadv.Entities.Punch.EntityStarplatinum_punchL;
import jojobadv.Entities.Punch.EntityStarplatinum_punchR;
import jojobadv.Entities.Stand.EntityStarplatinum;
import jojobadv.Entities.Testmob.EntitySampleStand;
import jojobadv.Entities.Testmob.EntityTest;
import jojobadv.Models.ModelStarplatinum_punchL;
import jojobadv.Models.ModelStarplatinum_punchR;
import jojobadv.Reference.Statics;
import jojobadv.Renders.RenderSampleStand;
import jojobadv.Renders.RenderStand_punch;
import jojobadv.Renders.RenderStarplatinum;
import jojobadv.Renders.RenderTest;
import jojobadv.Renders.RenderTimeStop;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;


public class ClientProxy extends CommonProxy{

	public static KeyBinding vkeys;
	public static KeyBinding fkeys;
	public static KeyBinding lctrlkeys;
	public static KeyBinding ckeys;
	public static KeyBinding xkeys;
	public static KeyBinding gkeys;

	//キーの設定
	@Override
	public void registerClientInfo() {

	    xkeys = new KeyBinding("keyBinding.blockdestroy" , Keyboard.KEY_X, "key.categories.JojosBAdv");
	    ClientRegistry.registerKeyBinding(xkeys);

	    gkeys = new KeyBinding("keyBinding.standskill2", Keyboard.KEY_G, "key.categories.JojosBAdv");
	    ClientRegistry.registerKeyBinding(gkeys);

	    fkeys = new KeyBinding("keyBinding.standskill", Keyboard.KEY_F, "key.categories.JojosBAdv");
	    ClientRegistry.registerKeyBinding(fkeys);

    	vkeys = new KeyBinding("keyBinding.standspawn" ,Keyboard.KEY_V, "key.categories.JojosBAdv");
	    ClientRegistry.registerKeyBinding(vkeys);

	    lctrlkeys = new KeyBinding("keyBinding.hojo", Keyboard.KEY_LCONTROL,"key.categories.JojosBAdv");
	}

	//エンティティの設定
	@Override
	public void render()
	{
		RenderingRegistry.registerEntityRenderingHandler(EntitySampleStand.class, new RenderSampleStand());
		RenderingRegistry.registerEntityRenderingHandler(EntityStarplatinum.class, new RenderStarplatinum());
		RenderingRegistry.registerEntityRenderingHandler(EntityTimeStop.class, new RenderTimeStop());
		RenderingRegistry.registerEntityRenderingHandler(EntityStarplatinum_punchL.class, new RenderStand_punch(new ModelStarplatinum_punchL(), Statics.Stand.Starplatinum_punchL));
		RenderingRegistry.registerEntityRenderingHandler(EntityStarplatinum_punchR.class, new RenderStand_punch(new ModelStarplatinum_punchR(), Statics.Stand.Starplatinum_punchR));

		RenderingRegistry.registerEntityRenderingHandler(EntityTest.class, new RenderTest());
	}

	public static EntityPlayer thePlayer(){

		return Minecraft.getMinecraft().thePlayer;
	}

	@Override
	public boolean cors() {
		return true;
	}
}
