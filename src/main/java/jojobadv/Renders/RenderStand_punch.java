package jojobadv.Renders;

import org.lwjgl.opengl.GL11;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import jojobadv.Entities.EntityStandBase_punch;
import jojobadv.Reference.Statics;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

@SideOnly(Side.CLIENT)
public class RenderStand_punch extends Render{

	protected ModelBase base;
	private int id;
	private ResourceLocation ST;
	private static final ResourceLocation SP_PL = new ResourceLocation("jojomod:textures/mobs/starplatinum_punchL.png");
	private static final ResourceLocation SP_PR = new ResourceLocation("jojomod:textures/mobs/starplatinum_punchR.png");

	public RenderStand_punch(ModelBase model, int value)
	{
	  this.base = model;
	  this.id = value;
	}
	
	protected ResourceLocation getEntityTexture(Entity par1Entity)
	{
	  return getStandTextures(id);
	}
	
	private ResourceLocation getStandTextures(int value) {
		switch(value) {
		
		case Statics.Stand.Starplatinum_punchL:
			return SP_PL;
		case Statics.Stand.Starplatinum_punchR:
			return SP_PR;
		default:
			return null;
		}
	}
	
	public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9)
	{
	  renderEntityModel((EntityStandBase_punch)par1Entity, par2, par4, par6, par8, par9);
	}
	public void renderEntityModel(EntityStandBase_punch par1Entity, double par2, double par4, double par6, float par8, float par9)
	{
	  bindEntityTexture(par1Entity);
	  GL11.glPushMatrix();
	  GL11.glTranslatef((float)par2, (float)par4, (float)par6);
	  GL11.glRotatef(par1Entity.prevRotationYaw + (par1Entity.rotationYaw - par1Entity.prevRotationYaw) * par9 - 90.0F, 0.0F, 1.0F, 0.0F);
	  GL11.glRotatef(par1Entity.prevRotationPitch + (par1Entity.rotationPitch - par1Entity.prevRotationPitch) * par9, 0.0F, 0.0F, 1.0F);
	  float f10 = 0.05625F;
	  GL11.glEnable(32826);
	  float f11 = par1Entity.arrowShake - par9;
	  Minecraft.getMinecraft().renderEngine.bindTexture(getStandTextures(id));
	  GL11.glRotatef(180.0F, 1.0F, 0.0F, 0.0F);
	  GL11.glRotatef(-90.0F, 0.0F, 1.0F, 0.0F);
	  GL11.glScaled(1.0D, 1.0D, 1.0D);
	  this.base.render(par1Entity, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F);
	  GL11.glDisable(32826);
	  GL11.glPopMatrix();
	}
}