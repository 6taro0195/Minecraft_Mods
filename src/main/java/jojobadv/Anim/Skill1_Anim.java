package jojobadv.Anim;

import jojobadv.Entities.Stand.EntityStarplatinum;
import thehippomaster.AnimationAPI.AIAnimation;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class Skill1_Anim extends AIAnimation {

	public Skill1_Anim(IAnimatedEntity entity) {
		super(entity);
	}

	@Override
	public int getAnimID() {
		return 1;
	}

	@Override
	public boolean isAutomatic() {
		return false;
	}

	@Override
	public int getDuration() {
		return 15;
	}

	@Override
	public boolean shouldAnimate() {
		EntityStarplatinum living = getEntity();
		IAnimatedEntity entity = living;

		return entity.getAnimID() == 0 && living.skillD;

		/*if(living.getMaster() != null) {
			return entity.getAnimID() == 0 && living.getMaster().swingProgress == 1;
		}
		return false;*/
	}

	@Override
	public void resetTask() {
		super.resetTask();
	}

}