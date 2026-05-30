package jojobadv.Renders;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import jojobadv.Entities.EntityTimeStop;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

@SideOnly(Side.CLIENT)
public class RenderTimeStop extends Render{
	  
	  public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9)
	  {
	    renderEntityModel((EntityTimeStop)par1Entity, par2, par4, par6, par8, par9);
	  }
	  
	  public void renderEntityModel(EntityTimeStop par1Entity, double par2, double par4, double par6, float par8, float par9) {}
	  
	  protected ResourceLocation getEntityTexture(Entity par1Entity)
	  {
	    return new ResourceLocation("jojobadv", "");
	  }
}
