package jojobadv.Models;

import org.lwjgl.opengl.GL11;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

/**
 * ModelStarplatinum - 6taro_0195
 * Created using Tabula 4.1.1
 */
public class ModelStarplatinum_punchL extends ModelBase {
    public ModelRenderer ArmL;
    public ModelRenderer Arm2L;
    public ModelRenderer LingL;
    public ModelRenderer Arm3L;
    public ModelRenderer shape54;
    public ModelRenderer Ling2;

    public ModelStarplatinum_punchL() {
        this.textureWidth = 128;
        this.textureHeight = 64;
        this.Ling2 = new ModelRenderer(this, 40, 28);
        this.Ling2.setRotationPoint(0.0F, -1.5F, 3.0F);
        this.Ling2.addBox(-3.0F, 0.0F, -2.5F, 6, 6, 5, 0.0F);
        this.ArmL = new ModelRenderer(this, 0, 0);
        this.ArmL.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.ArmL.addBox(-4.0F, 0.0F, -4.0F, 8, 10, 8, 0.0F);
        this.setRotateAngle(ArmL, -1.5707963267948966F, 0.0F, 0.0F);
        this.Arm3L = new ModelRenderer(this, 0, 42);
        this.Arm3L.setRotationPoint(0.0F, 8.5F, 0.0F);
        this.Arm3L.addBox(-4.5F, 0.0F, -4.5F, 9, 8, 9, 0.0F);
        this.shape54 = new ModelRenderer(this, 33, 0);
        this.shape54.setRotationPoint(-0.4F, 0.01F, 0.5F);
        this.shape54.addBox(0.0F, 0.0F, -4.0F, 5, 8, 8, 0.0F);
        this.LingL = new ModelRenderer(this, 40, 16);
        this.LingL.setRotationPoint(0.0F, 8.0F, 0.0F);
        this.LingL.addBox(-4.5F, 0.0F, -4.5F, 9, 3, 9, 0.0F);
        this.setRotateAngle(LingL, 0.0F, 1.5707963267948966F, 0.0F);
        this.Arm2L = new ModelRenderer(this, 0, 18);
        this.Arm2L.setRotationPoint(0.0F, 10.0F, 0.0F);
        this.Arm2L.addBox(-4.0F, 0.0F, -4.0F, 8, 16, 8, 0.0F);
        this.LingL.addChild(this.Ling2);
        this.Arm2L.addChild(this.Arm3L);
        this.Arm3L.addChild(this.shape54);
        this.ArmL.addChild(this.LingL);
        this.ArmL.addChild(this.Arm2L);
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) { 
        GL11.glPushMatrix();
        GL11.glTranslatef(this.ArmL.offsetX, this.ArmL.offsetY, this.ArmL.offsetZ);
        GL11.glTranslatef(this.ArmL.rotationPointX * f5, this.ArmL.rotationPointY * f5, this.ArmL.rotationPointZ * f5);
        GL11.glScaled(0.63D, 0.63D, 0.63D);
        GL11.glTranslatef(-this.ArmL.offsetX, -this.ArmL.offsetY, -this.ArmL.offsetZ);
        GL11.glTranslatef(-this.ArmL.rotationPointX * f5, -this.ArmL.rotationPointY * f5, -this.ArmL.rotationPointZ * f5);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.9990000000000001F);
        this.ArmL.render(f5);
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
