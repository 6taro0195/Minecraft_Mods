package jojobadv.Renders;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import jojobadv.Models.ModelSampleStand;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

@SideOnly(Side.CLIENT)
public class RenderSampleStand extends RenderLiving
{

	public RenderSampleStand() {
		super(new ModelSampleStand() , 0.5F);
	}

	/**テクスチャを登録するメソッド*/
	@Override
	protected ResourceLocation getEntityTexture(Entity entity) {
		return new ResourceLocation("jojomod:textures/mobs/creeper.png");
	}

}

