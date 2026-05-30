package jojobadv.Anim;

import net.minecraft.entity.EntityLiving;
import thehippomaster.AnimationAPI.AIAnimation;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class AIShakeHead extends AIAnimation {

	public AIShakeHead(IAnimatedEntity entity) {
		super(entity);
	}

	@Override
	public int getAnimID() {
		return 2;
	}

	@Override
	public boolean isAutomatic() {
		return false;
	}

	@Override
	public int getDuration() {
		return 30;
	}

	@Override
	public boolean shouldAnimate() {
		EntityLiving living = getEntity();
		if(living.getAttackTarget() == null) return false;
		if(living.getHealth() > living.getMaxHealth() - 4) return false;
		IAnimatedEntity entity = (IAnimatedEntity)living;
		return entity.getAnimID() == 0 && living.getRNG().nextInt(1) == 0;
	}

	@Override
	public void resetTask() {
		super.resetTask();
		getEntity().heal(4);
	}
}
