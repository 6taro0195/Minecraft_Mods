package jojobadv.Anim;

import jojobadv.Entities.Testmob.EntityTest;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import thehippomaster.AnimationAPI.AIAnimation;

public class AIHeadBang extends AIAnimation {

	private EntityTest entityTest;
	private EntityLivingBase attackTarget;

	public AIHeadBang(EntityTest test) {
		super(test);
		entityTest = test;
		attackTarget = null;
	}

	@Override
	public int getAnimID() {
		return 1;
	}

	@Override
	public boolean isAutomatic() {
		return true;
	}

	@Override
	public int getDuration() {
		return 30;
	}

	@Override
	public void startExecuting() {
		super.startExecuting();
		attackTarget = entityTest.getAttackTarget();
	}

	@Override
	public void updateTask() {
		if(entityTest.getAnimTick() < 14)
			entityTest.getLookHelper().setLookPositionWithEntity(attackTarget, 30F, 30F);
		if(entityTest.getAnimTick() == 14 && attackTarget != null)
			attackTarget.attackEntityFrom(DamageSource.causeMobDamage(entityTest), 1);
	}
}
