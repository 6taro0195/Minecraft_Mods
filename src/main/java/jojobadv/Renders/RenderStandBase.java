package jojobadv.Renders;

import jojobadv.Entities.EntityStandBase;
import jojobadv.Models.ModelStarplatinum;
import jojobadv.Reference.Statics;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

public class RenderStandBase extends RenderLiving{
	
	public ModelStarplatinum modelMain;
	
	public RenderStandBase(ModelBase model, float par1) {
		super(model , par1);
	}
	
	@Override
	public void doRender(EntityLiving entity, double x, double y, double z, float entityYaw, float partialTicks) {
		super.doRender(entity, x, y, z, entityYaw, partialTicks);
	}

	@Override
	protected ResourceLocation getEntityTexture(Entity p_110775_1_) {
		return null;
	}
	
	public void setMotionValues(EntityLivingBase par1EntityLiving) {
		
		EntityStandBase stand = (EntityStandBase) par1EntityLiving;
		modelMain.setMotionValues(Statics.ModelSkill.caps_Skill1, stand.getSkill(0));
		modelMain.setMotionValues(Statics.ModelSkill.caps_Skill2, stand.getSkill(1));
		modelMain.setMotionValues(Statics.ModelSkill.caps_Skill3, stand.getSkill(2));
	}

}
