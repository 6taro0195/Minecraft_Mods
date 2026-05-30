package jojobadv.Models;

import org.lwjgl.opengl.GL11;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

/**
 * ModelStarplatinum_punchR - 6taro_0195
 * Created using Tabula 4.1.1
 */
public class ModelStarplatinum_punchR extends ModelBase {
    public ModelRenderer ArmR;
    public ModelRenderer Arm2R;
    public ModelRenderer LingR;
    public ModelRenderer Arm3R;
    public ModelRenderer shape53;
    public ModelRenderer Ling2;

    public ModelStarplatinum_punchR() {
        this.textureWidth = 128;
        this.textureHeight = 64;
        this.LingR = new ModelRenderer(this, 40, 16);
        this.LingR.setRotationPoint(0.0F, 8.0F, 0.0F);
        this.LingR.addBox(-4.5F, 0.0F, -4.5F, 9, 3, 9, 0.0F);
        this.setRotateAngle(LingR, 0.0F, -1.5707963267948966F, 0.0F);
        this.shape53 = new ModelRenderer(this, 45, 0);
        this.shape53.setRotationPoint(-4.6F, 0.01F, 0.5F);
        this.shape53.addBox(0.0F, 0.0F, -4.0F, 5, 8, 8, 0.0F);
        this.Ling2 = new ModelRenderer(this, 40, 28);
        this.Ling2.setRotationPoint(0.0F, -1.5F, 2.4F);
        this.Ling2.addBox(-3.0F, 0.0F, -2.5F, 6, 6, 5, 0.0F);
        this.ArmR = new ModelRenderer(this, 0, 0);
        this.ArmR.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.ArmR.addBox(-4.0F, 0.0F, -4.0F, 8, 10, 8, 0.0F);
        this.setRotateAngle(ArmR, -1.5707963267948966F, 0.0F, 0.0F);
        this.Arm2R = new ModelRenderer(this, 0, 18);
        this.Arm2R.setRotationPoint(0.0F, 10.0F, 0.0F);
        this.Arm2R.addBox(-4.0F, 0.0F, -4.0F, 8, 16, 8, 0.0F);
        this.Arm3R = new ModelRenderer(this, 0, 42);
        this.Arm3R.setRotationPoint(0.0F, 8.5F, 0.0F);
        this.Arm3R.addBox(-4.5F, 0.0F, -4.5F, 9, 8, 9, 0.0F);
        this.ArmR.addChild(this.LingR);
        this.Arm3R.addChild(this.shape53);
        this.LingR.addChild(this.Ling2);
        this.ArmR.addChild(this.Arm2R);
        this.Arm2R.addChild(this.Arm3R);
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) { 
        GL11.glPushMatrix();
        GL11.glTranslatef(this.ArmR.offsetX, this.ArmR.offsetY, this.ArmR.offsetZ);
        GL11.glTranslatef(this.ArmR.rotationPointX * f5, this.ArmR.rotationPointY * f5, this.ArmR.rotationPointZ * f5);
        GL11.glScaled(0.63D, 0.63D, 0.63D);
        GL11.glTranslatef(-this.ArmR.offsetX, -this.ArmR.offsetY, -this.ArmR.offsetZ);
        GL11.glTranslatef(-this.ArmR.rotationPointX * f5, -this.ArmR.rotationPointY * f5, -this.ArmR.rotationPointZ * f5);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.9990000000000001F);
        this.ArmR.render(f5);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glPopMatrix();
    }

    /**
     * This is a helper function from Tabula to set the rotation of model parts
     */
    public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
