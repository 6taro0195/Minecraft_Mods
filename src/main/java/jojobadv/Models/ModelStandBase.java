package jojobadv.Models;

import jojobadv.Reference.Statics;
import net.ilexiconn.llibrary.client.model.tools.AdvancedModelBase;
import net.minecraft.client.model.ModelRenderer;
import thehippomaster.AnimationAPI.client.Animator;

public class ModelStandBase extends AdvancedModelBase {

	public static final float PI = (float) Math.PI;

	public boolean[] skill = new boolean[10];

	protected Animator animator;

	public ModelStandBase() {

		animator = new Animator(this);
	}

	public void setMotionValues(int pIndex, boolean pArg) {

		switch(pIndex) {

		case Statics.ModelSkill.caps_Skill1:
			skill[1] = pArg;
		case Statics.ModelSkill.caps_Skill2:
			skill[2] = pArg;
		case Statics.ModelSkill.caps_Skill3:
			skill[3] = pArg;
		case Statics.ModelSkill.caps_Skill4:
			skill[4] = pArg;
		case Statics.ModelSkill.caps_Skill5:
			skill[5] = pArg;
		case Statics.ModelSkill.caps_Skill6:
			skill[6] = pArg;
		case Statics.ModelSkill.caps_Skill7:
			skill[7] = pArg;

		}
	}

	public void aniRotate(ModelRenderer box, float x, float y, float z) {

		float x2 = x;
		float y2 = y;
		float z2 = z;

		if(x2 != 0)
			x2 = PI / x2;
		if(y2 != 0)
			y2 = PI / y2;
		if(z2 != 0)
			z2 = PI / z2;

		animator.rotate(box, x2, y2, z2);
	}

	public void aniMove(ModelRenderer box, float x, float y, float z, float size) {

		float x2 = x;
		float y2 = y;
		float z2 = z;

		if(x2 != 0)
			x2 = x2 * size;
		if(y2 != 0)
			y2 = y2 * size;
		if(z2 != 0)
			z2 = z2 * size;

		animator.move(box, x2, y2, z2);
	}
}
