package jojobadv.Models;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

@SideOnly(Side.CLIENT)
public class ModelSampleStand extends ModelBase
{
    public ModelRenderer head;
    public ModelRenderer head2;
    public ModelRenderer body;
    public ModelRenderer leg1;
    public ModelRenderer leg2;
    public ModelRenderer leg3;
    public ModelRenderer leg4;

    public ModelSampleStand()
    {
        this(0.0F);
    }

    /**Modelを登録するメソッド*/
    public ModelSampleStand(float size)
    {
        byte b0 = 4;
        this.head = new ModelRenderer(this, 0, 0);
        this.head.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, size);
        this.head.setRotationPoint(0.0F, (float)b0, 0.0F);
        this.head2 = new ModelRenderer(this, 32, 0);
        this.head2.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, size + 0.5F);
        this.head2.setRotationPoint(0.0F, (float)b0, 0.0F);
        this.body = new ModelRenderer(this, 16, 16);
        this.body.addBox(-4.0F, 0.0F, -2.0F, 8, 12, 4, size);
        this.body.setRotationPoint(0.0F, (float)b0, 0.0F);
        this.leg1 = new ModelRenderer(this, 0, 16);
        this.leg1.addBox(-2.0F, 0.0F, -2.0F, 4, 6, 4, size);
        this.leg1.setRotationPoint(-2.0F, (float)(12 + b0), 4.0F);
        this.leg2 = new ModelRenderer(this, 0, 16);
        this.leg2.addBox(-2.0F, 0.0F, -2.0F, 4, 6, 4, size);
        this.leg2.setRotationPoint(2.0F, (float)(12 + b0), 4.0F);
        this.leg3 = new ModelRenderer(this, 0, 16);
        this.leg3.addBox(-2.0F, 0.0F, -2.0F, 4, 6, 4, size);
        this.leg3.setRotationPoint(-2.0F, (float)(12 + b0), -4.0F);
        this.leg4 = new ModelRenderer(this, 0, 16);
        this.leg4.addBox(-2.0F, 0.0F, -2.0F, 4, 6, 4, size);
        this.leg4.setRotationPoint(2.0F, (float)(12 + b0), -4.0F);
    }

    /**Modelをレンダリングするメソッド*/
    public void render(Entity entity, float f1, float f2, float f3, float yaw, float pitch, float size)
    {
        this.setRotationAngles(f1, f2, f3, yaw, pitch, size, entity);
        this.head.render(size);
        this.body.render(size);
        this.leg1.render(size);
        this.leg2.render(size);
        this.leg3.render(size);
        this.leg4.render(size);
    }

    /**頭、足、腕などの角度を設定するメソッド*/
    public void setRotationAngles(float f1, float f2, float f3, float yaw, float pitch, float size, Entity entity)
    {
        this.head.rotateAngleY = yaw / (180F / (float)Math.PI);
        this.head.rotateAngleX = pitch / (180F / (float)Math.PI);
        this.leg1.rotateAngleX = MathHelper.cos(f1 * 0.6662F) * 1.4F * f2;
        this.leg2.rotateAngleX = MathHelper.cos(f1 * 0.6662F + (float)Math.PI) * 1.4F * f2;
        this.leg3.rotateAngleX = MathHelper.cos(f1 * 0.6662F + (float)Math.PI) * 1.4F * f2;
        this.leg4.rotateAngleX = MathHelper.cos(f1 * 0.6662F) * 1.4F * f2;
    }
}


