package com.theendtheshadow.eclipseechoes.client;

import com.theendtheshadow.eclipseechoes.EclipseEchoes;
import com.theendtheshadow.eclipseechoes.entity.NoMoonLord;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class NoMoonLordModel extends HumanoidModel<NoMoonLord> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(EclipseEchoes.MOD_ID, "no_moon_lord"), "main");

    public NoMoonLordModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("hat", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-5F, -9F, -5F, 10F, 10F, 10F), PartPose.ZERO);
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F)
                .texOffs(32, 0).addBox(-5F, -9F, -5F, 10F, 10F, 10F),
                PartPose.ZERO);
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(16, 16).addBox(-4F, 0F, -2F, 8F, 12F, 4F)
                .texOffs(32, 16).addBox(-5F, 1F, -3F, 10F, 11F, 6F),
                PartPose.ZERO);
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(40, 16).addBox(-3F, -2F, -2.5F, 5F, 12F, 5F)
                .texOffs(40, 32).addBox(-3.5F, 4F, -3F, 6F, 6F, 6F),
                PartPose.offset(-5F, 2F, 0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(40, 16).mirror().addBox(-2F, -2F, -2.5F, 5F, 12F, 5F).mirror(false)
                .texOffs(40, 32).mirror().addBox(-2.5F, 4F, -3F, 6F, 6F, 6F).mirror(false),
                PartPose.offset(5F, 2F, 0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-2F, 0F, -2F, 4F, 12F, 4F)
                .texOffs(0, 32).addBox(-2.5F, 8F, -2.5F, 5F, 4F, 5F),
                PartPose.offset(-1.9F, 12F, 0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(0, 16).mirror().addBox(-2F, 0F, -2F, 4F, 12F, 4F).mirror(false)
                .texOffs(0, 32).mirror().addBox(-2.5F, 8F, -2.5F, 5F, 4F, 5F).mirror(false),
                PartPose.offset(1.9F, 12F, 0F));
        root.getChild("head").addOrReplaceChild("crown_horns", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-7F, -11F, -1F, 3F, 5F, 3F)
                .addBox(4F, -11F, -1F, 3F, 5F, 3F)
                .addBox(-1.5F, -12F, -4F, 3F, 4F, 3F),
                PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("mantle", CubeListBuilder.create()
                .texOffs(16, 48).addBox(-6F, 0F, -3F, 12F, 4F, 6F)
                .addBox(-5F, 10F, 2F, 10F, 5F, 2F),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 64);
    }
}
