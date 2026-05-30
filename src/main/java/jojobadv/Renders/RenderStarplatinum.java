package jojobadv.Renders;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import jojobadv.Models.ModelStarplatinum;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

@SideOnly(Side.CLIENT)
public class RenderStarplatinum extends RenderStandBase{
	
	public RenderStarplatinum() {
		super(null , 0.5F);
		
		this.modelMain = new ModelStarplatinum();
		this.mainModel = modelMain;
	}

	/**テクスチャを登録するメソッド*/
	@Override
	protected ResourceLocation getEntityTexture(Entity entity) {
		return new ResourceLocation("jojomod:textures/mobs/starplatinum.png");
	}
	
	@Override
	public void doRender(EntityLiving entity, double x, double y, double z, float entityYaw, float partialTicks) {
		this.setMotionValues(entity);
		super.doRender(entity, x, y, z, entityYaw, partialTicks);
	}
	
	public void setMotionValues(EntityLivingBase par1EntityLiving) {
		super.setMotionValues(par1EntityLiving);
	}

}
