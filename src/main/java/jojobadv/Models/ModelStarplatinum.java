package jojobadv.Models;

import org.lwjgl.opengl.GL11;

import jojobadv.Entities.EntityStandBase;
import net.ilexiconn.llibrary.client.model.tools.AdvancedModelRenderer;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import thehippomaster.AnimationAPI.IAnimatedEntity;

/**
 * ModelStarplatinum - 6taro_0195
 * Created using Tabula 4.1.1
 */

public class ModelStarplatinum extends ModelStandBase {

	public AdvancedModelRenderer MainBady;
	public AdvancedModelRenderer Breast;
	public AdvancedModelRenderer Neck;
	public AdvancedModelRenderer Waist;
	public AdvancedModelRenderer Breast_1;
	public AdvancedModelRenderer Neck2;
	public AdvancedModelRenderer shape55;
	public AdvancedModelRenderer Breast2;
	public AdvancedModelRenderer ArmR;
	public AdvancedModelRenderer Shoulder;
	public AdvancedModelRenderer Shoulder_1;
	public AdvancedModelRenderer ArmL;
	public AdvancedModelRenderer ArmR2;
	public AdvancedModelRenderer Ling;
	public AdvancedModelRenderer ArmR3;
	public AdvancedModelRenderer shape53;
	public AdvancedModelRenderer Ling2;
	public AdvancedModelRenderer ArmL2;
	public AdvancedModelRenderer Ling_1;
	public AdvancedModelRenderer ArmL3;
	public AdvancedModelRenderer shape54;
	public AdvancedModelRenderer Ling2_1;
	public AdvancedModelRenderer LegL;
	public AdvancedModelRenderer LegR;
	public AdvancedModelRenderer Waist2;
	public AdvancedModelRenderer Waist2_1;
	public AdvancedModelRenderer Waist2_2;
	public AdvancedModelRenderer Waist2_3;
	public AdvancedModelRenderer LegL2;
	public AdvancedModelRenderer Ling_2;
	public AdvancedModelRenderer Leg3;
	public AdvancedModelRenderer Ling2_2;
	public AdvancedModelRenderer LegR2;
	public AdvancedModelRenderer Ling_3;
	public AdvancedModelRenderer Leg3_1;
	public AdvancedModelRenderer Ling2_3;
	public AdvancedModelRenderer Head;
	public AdvancedModelRenderer Hair;
	public AdvancedModelRenderer Head2;
	public AdvancedModelRenderer Head2_1;
	public AdvancedModelRenderer Hair6;
	public AdvancedModelRenderer Hair8;
	public AdvancedModelRenderer Hair2;
	public AdvancedModelRenderer Hair3;
	public AdvancedModelRenderer Hair5;
	public AdvancedModelRenderer Hair4;
	public AdvancedModelRenderer Head3;
	public AdvancedModelRenderer Hair7;

	public ModelStarplatinum() {
		super();

		this.textureWidth = 256;
		this.textureHeight = 150;

		this.Ling_3 = new AdvancedModelRenderer(this, 120, 53);
		this.Ling_3.setRotationPoint(0.0F, 13.0F, 0.0F);
		this.Ling_3.addBox(-4.5F, 0.0F, -4.5F, 9, 3, 9, 0.0F);
		this.Ling2_1 = new AdvancedModelRenderer(this, 32, 52);
		this.Ling2_1.setRotationPoint(0.0F, -1.5F, 3.0F);
		this.Ling2_1.addBox(-3.0F, 0.0F, -2.5F, 6, 6, 5, 0.0F);
		this.Hair7 = new AdvancedModelRenderer(this, 122, 93);
		this.Hair7.setRotationPoint(0.0F, 3.0F, 0.5F);
		this.Hair7.addBox(-8.5F, 0.0F, 0.0F, 17, 5, 15, 0.0F);
		this.setRotateAngle(Hair7, -0.19198621771937624F, 0.0F, 0.0F);
		this.Waist2_1 = new AdvancedModelRenderer(this, 188, 50);
		this.Waist2_1.setRotationPoint(-9.5F, -0.2F, -3.7F);
		this.Waist2_1.addBox(-1.0F, 0.0F, 0.0F, 1, 4, 7, 0.0F);
		this.Ling2_2 = new AdvancedModelRenderer(this, 120, 65);
		this.Ling2_2.setRotationPoint(0.0F, 1.5F, -5.5F);
		this.Ling2_2.addBox(-3.0F, -3.0F, 0.0F, 6, 6, 1, 0.0F);
		this.Breast_1 = new AdvancedModelRenderer(this, 194, 23);
		this.Breast_1.setRotationPoint(0.0F, -4.5F, 0.6F);
		this.Breast_1.addBox(-10.0F, 0.0F, -6.5F, 20, 10, 11, 0.0F);
		this.setRotateAngle(Breast_1, -0.17453292519943295F, 0.0F, 0.0F);
		this.LegL2 = new AdvancedModelRenderer(this, 88, 53);
		this.LegL2.setRotationPoint(0.0F, 15.0F, 0.0F);
		this.LegL2.addBox(-4.0F, 0.0F, -4.0F, 8, 11, 8, 0.0F);
		this.setRotateAngle(LegL2, 0.2617993877991494F, 0.0F, 0.0F);
		this.ArmL3 = new AdvancedModelRenderer(this, 52, 62);
		this.ArmL3.setRotationPoint(0.0F, 8.5F, 0.0F);
		this.ArmL3.addBox(-4.5F, 0.0F, -4.5F, 9, 8, 9, 0.0F);
		this.ArmL = new AdvancedModelRenderer(this, 51, 20);
		this.ArmL.setRotationPoint(14.0F, 6.7F, 0.5F);
		this.ArmL.addBox(-4.0F, 0.0F, -4.0F, 8, 10, 8, 0.0F);
		this.setRotateAngle(ArmL, -0.13962634015954636F, 0.0F, -0.2617993877991494F);
		this.ArmR = new AdvancedModelRenderer(this, 0, 20);
		this.ArmR.setRotationPoint(-14.0F, 6.7F, 0.5F);
		this.ArmR.addBox(-4.0F, 0.0F, -4.0F, 8, 10, 8, 0.0F);
		this.setRotateAngle(ArmR, -0.13962634015954636F, 0.0F, 0.2617993877991494F);
		this.LegR = new AdvancedModelRenderer(this, 156, 72);
		this.LegR.setRotationPoint(5.0F, 5.7F, 0.0F);
		this.LegR.addBox(-4.0F, 0.0F, -4.0F, 8, 13, 8, 0.0F);
		this.setRotateAngle(LegR, 0.08726646259971647F, 0.0F, -0.08726646259971647F);
		this.LegL = new AdvancedModelRenderer(this, 88, 72);
		this.LegL.setRotationPoint(-5.0F, 5.7F, 0.0F);
		this.LegL.addBox(-4.0F, 0.0F, -4.0F, 8, 13, 8, 0.0F);
		this.setRotateAngle(LegL, 0.08726646259971647F, 0.0F, 0.08726646259971647F);
		this.Hair5 = new AdvancedModelRenderer(this, 138, 130);
		this.Hair5.setRotationPoint(0.0F, 1.0F, -5.2F);
		this.Hair5.addBox(-9.5F, 0.0F, 0.0F, 19, 6, 14, 0.0F);
		this.Breast2 = new AdvancedModelRenderer(this, 0, 0);
		this.Breast2.setRotationPoint(0.0F, -2.3F, -2.1F);
		this.Breast2.addBox(-19.0F, 0.0F, -5.5F, 38, 9, 11, 0.0F);
		this.setRotateAngle(Breast2, 0.5235987755982988F, 0.0F, 0.0F);
		this.Ling_1 = new AdvancedModelRenderer(this, 52, 79);
		this.Ling_1.setRotationPoint(0.0F, 8.0F, 0.0F);
		this.Ling_1.addBox(-4.5F, 0.0F, -4.5F, 9, 3, 9, 0.0F);
		this.Head3 = new AdvancedModelRenderer(this, 195, 72);
		this.Head3.mirror = true;
		this.Head3.setRotationPoint(0.0F, 0.0F, -0.5F);
		this.Head3.addBox(-1.0F, 0.0F, 0.0F, 2, 3, 1, 0.0F);
		this.Head2_1 = new AdvancedModelRenderer(this, 0, 114);
		this.Head2_1.setRotationPoint(0.0F, 13.1F, -8.8F);
		this.Head2_1.addBox(-1.5F, 0.0F, 0.0F, 3, 3, 1, 0.0F);
		this.Head2 = new AdvancedModelRenderer(this, 197, 73);
		this.Head2.mirror = true;
		this.Head2.setRotationPoint(0.0F, 1.0F, -9.0F);
		this.Head2.addBox(-9.0F, 0.0F, 0.0F, 18, 3, 4, 0.0F);
		this.Leg3_1 = new AdvancedModelRenderer(this, 154, 38);
		this.Leg3_1.setRotationPoint(0.0F, 11.0F, 0.0F);
		this.Leg3_1.addBox(-4.0F, 0.0F, -4.5F, 8, 6, 9, 0.0F);
		this.shape55 = new AdvancedModelRenderer(this, 14, 0);
		this.shape55.setRotationPoint(0.0F, -16.0F, 0.9F);
		this.shape55.addBox(-0.5F, -0.5F, -0.5F, 1, 1, 1, 0.0F);
		this.Neck = new AdvancedModelRenderer(this, 0, 79);
		this.Neck.setRotationPoint(0.0F, -16.5F, 1.0F);
		this.Neck.addBox(-6.5F, 0.0F, -6.0F, 13, 2, 12, 0.0F);
		this.setRotateAngle(Neck, 0.296705972839036F, 0.0F, 0.0F);
		this.Ling2_3 = new AdvancedModelRenderer(this, 120, 46);
		this.Ling2_3.setRotationPoint(0.0F, 1.5F, -5.5F);
		this.Ling2_3.addBox(-3.0F, -3.0F, 0.0F, 6, 6, 1, 0.0F);
		this.shape53 = new AdvancedModelRenderer(this, 118, 125);
		this.shape53.setRotationPoint(-4.6F, 0.01F, 0.5F);
		this.shape53.addBox(0.0F, 0.0F, -4.0F, 5, 8, 8, 0.0F);
		this.ArmL2 = new AdvancedModelRenderer(this, 54, 38);
		this.ArmL2.setRotationPoint(0.0F, 10.0F, 0.0F);
		this.ArmL2.addBox(-4.0F, 0.0F, -4.0F, 8, 16, 8, 0.0F);
		this.setRotateAngle(ArmL2, -0.2617993877991494F, -0.0F, 0.0F);
		this.Ling2 = new AdvancedModelRenderer(this, 32, 41);
		this.Ling2.setRotationPoint(0.0F, -1.5F, 2.4F);
		this.Ling2.addBox(-3.0F, 0.0F, -2.5F, 6, 6, 5, 0.0F);
		this.Neck2 = new AdvancedModelRenderer(this, 192, 80);
		this.Neck2.setRotationPoint(0.0F, -16.5F, 1.0F);
		this.Neck2.addBox(-8.5F, 0.0F, -7.5F, 17, 4, 15, 0.0F);
		this.setRotateAngle(Neck2, 0.296705972839036F, 0.0F, 0.0F);
		this.Ling = new AdvancedModelRenderer(this, 24, 29);
		this.Ling.setRotationPoint(0.0F, 8.0F, 0.0F);
		this.Ling.addBox(-4.5F, 0.0F, -4.5F, 9, 3, 9, 0.0F);
		this.Waist2_2 = new AdvancedModelRenderer(this, 234, 99);
		this.Waist2_2.setRotationPoint(0.0F, 0.4F, 5.5F);
		this.Waist2_2.addBox(-5.0F, 0.0F, 0.0F, 10, 14, 1, 0.0F);
		this.setRotateAngle(Waist2_2, 0.061086523819801536F, 0.0F, 0.0F);
		this.Hair = new AdvancedModelRenderer(this, 65, 122);
		this.Hair.setRotationPoint(0.0F, -5.0F, -0.4F);
		this.Hair.addBox(-8.5F, 0.0F, -9.5F, 17, 9, 19, 0.0F);
		this.setRotateAngle(Hair, 0.22689280275926282F, 0.0F, 0.0F);
		this.shape54 = new AdvancedModelRenderer(this, 139, 114);
		this.shape54.setRotationPoint(-0.4F, 0.01F, 0.5F);
		this.shape54.addBox(0.0F, 0.0F, -4.0F, 5, 8, 8, 0.0F);
		this.Shoulder = new AdvancedModelRenderer(this, 94, 20);
		this.Shoulder.setRotationPoint(-8.5F, -1.2F, 0.0F);
		this.Shoulder.addBox(-12.0F, 0.0F, -6.5F, 12, 2, 13, 0.0F);
		this.Hair6 = new AdvancedModelRenderer(this, 170, 108);
		this.Hair6.setRotationPoint(0.0F, 1.3F, -3.0F);
		this.Hair6.addBox(-8.5F, 0.0F, 0.0F, 17, 6, 16, 0.0F);
		this.setRotateAngle(Hair6, 0.08726646259971647F, 0.0F, 0.0F);
		this.Hair2 = new AdvancedModelRenderer(this, 13, 133);
		this.Hair2.setRotationPoint(0.0F, 0.0F, 8.8F);
		this.Hair2.addBox(-8.5F, 0.0F, 0.0F, 17, 8, 9, 0.0F);
		this.setRotateAngle(Hair2, 0.05235987755982988F, 0.0F, 0.0F);
		this.Head = new AdvancedModelRenderer(this, 20, 99);
		this.Head.setRotationPoint(0.0F, -14.0F, 1.5F);
		this.Head.addBox(-7.5F, 0.0F, -8.5F, 15, 15, 14, 0.0F);
		this.Shoulder_1 = new AdvancedModelRenderer(this, 144, 20);
		this.Shoulder_1.setRotationPoint(8.5F, -1.2F, 0.0F);
		this.Shoulder_1.addBox(0.0F, 0.0F, -6.5F, 12, 2, 13, 0.0F);
		this.Hair8 = new AdvancedModelRenderer(this, 219, 129);
		this.Hair8.setRotationPoint(0.0F, -9.5F, 7.0F);
		this.Hair8.addBox(-8.4F, 0.0F, -2.0F, 17, 20, 1, 0.0F);
		this.setRotateAngle(Hair8, 0.2792526803190927F, 0.0F, 0.0F);
		this.ArmR2 = new AdvancedModelRenderer(this, 0, 38);
		this.ArmR2.setRotationPoint(0.0F, 10.0F, 0.0F);
		this.ArmR2.addBox(-4.0F, 0.0F, -4.0F, 8, 16, 8, 0.0F);
		this.setRotateAngle(ArmR2, -0.2617993877991494F, 0.0F, 0.0F);
		this.MainBady = new AdvancedModelRenderer(this, 206, 44);
		this.MainBady.setRotationPoint(0.0F, -2.0F, 0.0F);
		this.MainBady.addBox(-8.0F, -2.7F, -6.5F, 16, 15, 9, 0.0F);
		this.setRotateAngle(MainBady, 0.08726646259971647F, 0.0F, 0.0F);
		this.Leg3 = new AdvancedModelRenderer(this, 86, 38);
		this.Leg3.setRotationPoint(0.0F, 11.0F, 0.0F);
		this.Leg3.addBox(-4.0F, 0.0F, -4.5F, 8, 6, 9, 0.0F);
		this.Hair3 = new AdvancedModelRenderer(this, 78, 105);
		this.Hair3.setRotationPoint(0.0F, -2.5F, -8.1F);
		this.Hair3.addBox(-6.5F, 0.0F, 0.0F, 13, 5, 12, 0.0F);
		this.Hair4 = new AdvancedModelRenderer(this, 81, 93);
		this.Hair4.setRotationPoint(0.0F, 0.0F, 12.0F);
		this.Hair4.addBox(-6.5F, 0.0F, 0.0F, 13, 5, 7, 0.0F);
		this.setRotateAngle(Hair4, 0.05235987755982988F, 0.0F, 0.0F);
		this.Waist = new AdvancedModelRenderer(this, 98, 3);
		this.Waist.setRotationPoint(0.0F, 9.3F, -2.1F);
		this.Waist.addBox(-9.5F, 0.0F, -5.55F, 19, 6, 11, 0.0F);
		this.setRotateAngle(Waist, -0.13962634015954636F, 0.0F, 0.0F);
		this.Ling_2 = new AdvancedModelRenderer(this, 120, 72);
		this.Ling_2.setRotationPoint(0.0F, 13.0F, 0.0F);
		this.Ling_2.addBox(-4.5F, 0.0F, -4.5F, 9, 3, 9, 0.0F);
		this.LegR2 = new AdvancedModelRenderer(this, 156, 53);
		this.LegR2.setRotationPoint(0.0F, 15.0F, 0.0F);
		this.LegR2.addBox(-4.0F, 0.0F, -4.0F, 8, 11, 8, 0.0F);
		this.setRotateAngle(LegR2, 0.2617993877991494F, 0.0F, 0.0F);
		this.Waist2 = new AdvancedModelRenderer(this, 188, 61);
		this.Waist2.setRotationPoint(9.5F, -0.2F, -3.7F);
		this.Waist2.addBox(0.0F, 0.0F, 0.0F, 1, 4, 7, 0.0F);
		this.Breast = new AdvancedModelRenderer(this, 186, 0);
		this.Breast.setRotationPoint(0.0F, -10.0F, 3.3F);
		this.Breast.addBox(-12.0F, -0.2F, -8.0F, 24, 12, 11, 0.0F);
		this.setRotateAngle(Breast, -0.296705972839036F, 0.0F, 0.0F);
		this.ArmR3 = new AdvancedModelRenderer(this, 0, 62);
		this.ArmR3.setRotationPoint(0.0F, 8.5F, 0.0F);
		this.ArmR3.addBox(-4.5F, 0.0F, -4.5F, 9, 8, 9, 0.0F);
		this.Waist2_3 = new AdvancedModelRenderer(this, 236, 114);
		this.Waist2_3.setRotationPoint(0.0F, 0.4F, -6.7F);
		this.Waist2_3.addBox(-4.5F, 0.0F, 0.0F, 9, 13, 1, 0.0F);
		this.setRotateAngle(Waist2_3, -0.03490658503988659F, 0.0F, 0.0F);
		this.LegR.addChild(this.Ling_3);
		this.Ling_1.addChild(this.Ling2_1);
		this.Hair6.addChild(this.Hair7);
		this.Waist.addChild(this.Waist2_1);
		this.Ling_2.addChild(this.Ling2_2);
		this.MainBady.addChild(this.Breast_1);
		this.LegL.addChild(this.LegL2);
		this.ArmL2.addChild(this.ArmL3);
		this.Breast2.addChild(this.ArmL);
		this.Waist.addChild(this.LegR);
		this.Waist.addChild(this.LegL);
		this.Hair.addChild(this.Hair5);
		this.Breast.addChild(this.Breast2);
		this.ArmL.addChild(this.Ling_1);
		this.Head2.addChild(this.Head3);
		this.Head.addChild(this.Head2_1);
		this.Head.addChild(this.Head2);
		this.LegR2.addChild(this.Leg3_1);
		this.MainBady.addChild(this.shape55);
		this.MainBady.addChild(this.Neck);
		this.Ling_3.addChild(this.Ling2_3);
		this.Breast2.addChild(this.ArmR);
		this.ArmR3.addChild(this.shape53);
		this.ArmL.addChild(this.ArmL2);
		this.Ling.addChild(this.Ling2);
		this.MainBady.addChild(this.Neck2);
		this.ArmR.addChild(this.Ling);
		this.Waist.addChild(this.Waist2_2);
		this.Head.addChild(this.Hair);
		this.ArmL3.addChild(this.shape54);
		this.Breast2.addChild(this.Shoulder);
		this.Head.addChild(this.Hair6);
		this.Hair.addChild(this.Hair2);
		this.shape55.addChild(this.Head);
		this.Breast2.addChild(this.Shoulder_1);
		this.Head.addChild(this.Hair8);
		this.ArmR.addChild(this.ArmR2);
		this.LegL2.addChild(this.Leg3);
		this.Hair.addChild(this.Hair3);
		this.Hair3.addChild(this.Hair4);
		this.MainBady.addChild(this.Waist);
		this.LegL.addChild(this.Ling_2);
		this.LegR.addChild(this.LegR2);
		this.Waist.addChild(this.Waist2);
		this.MainBady.addChild(this.Breast);
		this.ArmR2.addChild(this.ArmR3);
		this.Waist.addChild(this.Waist2_3);

		updateDefaultPose();
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {

		//this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);

		GL11.glPushMatrix();
		GL11.glTranslatef(this.MainBady.offsetX, this.MainBady.offsetY, this.MainBady.offsetZ);
		GL11.glTranslatef(this.MainBady.rotationPointX * f5, this.MainBady.rotationPointY * f5,
				this.MainBady.rotationPointZ * f5);

		//サイズ縮小
		GL11.glScaled(0.5D, 0.5D, 0.5D);

		GL11.glTranslatef(-this.MainBady.offsetX, -this.MainBady.offsetY, -this.MainBady.offsetZ);
		GL11.glTranslatef(-this.MainBady.rotationPointX * f5, -this.MainBady.rotationPointY * f5,
				-this.MainBady.rotationPointZ * f5);

		//アルファブレンド
		//有効化
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.9990000000000001F);

		//サイズ指定
		animate((IAnimatedEntity)entity, f, f1, f2, f3, f4, f5);
		this.MainBady.render(f5);

		//無効化
		GL11.glDisable(GL11.GL_BLEND);
		GL11.glPopMatrix();
	}

	/*@Override
	public void setRotationAngles(float f1, float f2, float f3, float yaw, float pitch, float size, Entity entity) {
		super.setRotationAngles(f1, f2, f3, yaw, pitch, size, entity);
		this.shape55.rotateAngleY = yaw / (180F / PI);
		this.shape55.rotateAngleX = pitch / (180F / PI);
	}*/

	/**
	 * This is a helper function from Tabula to set the rotation of model parts
	 */
	public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}

	public void setAngles() {

		this.setRotateAngle(MainBady, 0.08726646259971647F, 0.0F, 0.0F);
		this.setRotateAngle(Breast, -0.296705972839036F, 0.0F, 0.0F);
		this.setRotateAngle(Breast2, 0.5235987755982988F, 0.0F, 0.0F);
		this.setRotateAngle(Breast_1, -0.17453292519943295F, 0.0F, 0.0F);
		this.setRotateAngle(LegL2, 0.2617993877991494F, 0.0F, 0.0F);

		this.setRotateAngle(ArmL, -0.13962634015954636F, 0.0F, -0.2617993877991494F);
		this.setRotateAngle(ArmR, -0.13962634015954636F, 0.0F, 0.2617993877991494F);

		this.setRotateAngle(LegR, 0.08726646259971647F, 0.0F, -0.08726646259971647F);
		this.setRotateAngle(LegL, 0.08726646259971647F, 0.0F, 0.08726646259971647F);
		this.setRotateAngle(Neck, 0.296705972839036F, 0.0F, 0.0F);
		this.setRotateAngle(ArmL2, -0.2617993877991494F, -0.0F, 0.0F);
		this.setRotateAngle(Neck2, 0.296705972839036F, 0.0F, 0.0F);
		this.setRotateAngle(Waist2_2, 0.061086523819801536F, 0.0F, 0.0F);
		this.setRotateAngle(ArmR2, -0.2617993877991494F, 0.0F, 0.0F);
		this.setRotateAngle(Waist, -0.13962634015954636F, 0.0F, 0.0F);
		this.setRotateAngle(LegR2, 0.2617993877991494F, 0.0F, 0.0F);
		this.setRotateAngle(Waist2_3, -0.03490658503988659F, 0.0F, 0.0F);

		this.setRotateAngle(Hair, 0.22689280275926282F, 0.0F, 0.0F);
		this.setRotateAngle(Hair2, 0.05235987755982988F, 0.0F, 0.0F);
		this.setRotateAngle(Hair4, 0.05235987755982988F, 0.0F, 0.0F);
		this.setRotateAngle(Hair6, 0.08726646259971647F, 0.0F, 0.0F);
		this.setRotateAngle(Hair7, -0.19198621771937624F, 0.0F, 0.0F);
		this.setRotateAngle(Hair8, 0.2792526803190927F, 0.0F, 0.0F);

		if(!animator.setAnim(1)) {
			this.ArmL.setRotationPoint(14.0F, 6.7F, 0.5F);
			this.ArmR.setRotationPoint(-14.0F, 6.7F, 0.5F);
			this.ArmR2.setRotationPoint(0.0F, 10.0F, 0.0F);
		}
	}

    public void setRotationAngles(float f, float f1, float f2, float yaw, float pitch, float size, Entity entity) {
        super.setRotationAngles(f, f1, f2, yaw, pitch, size, entity);
        resetToDefaultPose();

		f = entity.ticksExisted;
		f1 = 0.5f;

		float globalSpeed = 1f;
		float globalHeight = 1f;
		float globalDegree = 1f;

		bob(MainBady, globalSpeed * 0.1f, globalHeight, false, f, f1);
    }

	private void animate(IAnimatedEntity entity, float f, float f1, float f2, float yaw, float pitch, float size) {
		animator.update(entity);

		EntityStandBase stand = (EntityStandBase) entity;

		setRotationAngles(f, f1, f2, yaw, pitch, size, stand);

		float s = 0.001f;

		this.shape55.rotateAngleY = yaw / (180F / PI);
		this.shape55.rotateAngleX = pitch / (180F / PI);

		setAngles();

		animator.setAnim(1);
		animator.startPhase(3);
			aniRotate(MainBady, -90f, 12f, 0f);
			aniRotate(Breast2, 6f, 12f, 0f);
			aniRotate(ArmR, 18f, 0f, 3.7f);
			aniRotate(ArmR2, -3.3f, 0f, 0f);
		animator.endPhase();
		animator.startPhase(2);
			aniRotate(MainBady, 22f, -12f, 0f);
			aniRotate(Breast2, 0f, -11f, 0f);
			aniRotate(ArmR, -2.6f, 25f, 2.2f);
			animator.move(ArmR , -2f * s, -1.7f * s, 0f);
			aniRotate(ArmR2, 30f, 0f, 30f);
		animator.endPhase();
			animator.startPhase(1);
			aniRotate(MainBady, 22f, -12f, 0f);
			aniRotate(Breast2, 0f, -11f, 0f);
			aniRotate(ArmR, -2.6f, 25f, 2.2f);
			aniRotate(ArmR2, 30f, 0f, 30f);
			animator.endPhase();
		animator.setStationaryPhase(3);
		animator.startPhase(3);
			aniRotate(MainBady, 36f, 0f ,0f);
			aniRotate(Breast2, 0f, 0f, 0f);
			aniRotate(ArmR, 22f, 0f, 12f);
			animator.move(ArmR , 2f * s, 1.7f * s, 0f);
			aniRotate(ArmR2, -12f, 0f, 0f);
		animator.endPhase();
		animator.resetPhase(2);
	}
}
