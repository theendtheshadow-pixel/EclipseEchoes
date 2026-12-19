package com.theendtheshadow.eclipseechoes.client;

import com.theendtheshadow.eclipseechoes.EclipseEchoes;
import com.theendtheshadow.eclipseechoes.entity.ShadowWalker;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;

public class ShadowWalkerModel extends HumanoidModel<ShadowWalker> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(EclipseEchoes.MOD_ID, "shadow_walker"), "main");

    public ShadowWalkerModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("hat", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4.5F, -8.5F, -4.5F, 9F, 9F, 9F), PartPose.ZERO);
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F)
                .texOffs(32, 0).addBox(-4.5F, -8.5F, -4.5F, 9F, 9F, 9F),
                PartPose.ZERO);
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(16, 16).addBox(-4F, 0F, -2F, 8F, 12F, 4F)
                .texOffs(32, 16).addBox(-4.5F, 1F, -2.5F, 9F, 10F, 5F),
                PartPose.ZERO);
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(40, 16).addBox(-3F, -2F, -2F, 4F, 12F, 4F)
                .texOffs(40, 32).addBox(-3.25F, -2F, -2.25F, 4.5F, 8F, 4.5F),
                PartPose.offset(-5F, 2F, 0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(40, 16).mirror().addBox(-1F, -2F, -2F, 4F, 12F, 4F).mirror(false)
                .texOffs(40, 32).mirror().addBox(-1.25F, -2F, -2.25F, 4.5F, 8F, 4.5F).mirror(false),
                PartPose.offset(5F, 2F, 0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-2F, 0F, -2F, 4F, 12F, 4F)
                .texOffs(0, 32).addBox(-2.25F, 6F, -2.25F, 4.5F, 6F, 4.5F),
                PartPose.offset(-1.9F, 12F, 0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(0, 16).mirror().addBox(-2F, 0F, -2F, 4F, 12F, 4F).mirror(false)
                .texOffs(0, 32).mirror().addBox(-2.25F, 6F, -2.25F, 4.5F, 6F, 4.5F).mirror(false),
                PartPose.offset(1.9F, 12F, 0F));
        root.getChild("head").addOrReplaceChild("hood_spikes", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-4F, -10F, -1F, 2F, 4F, 2F)
                .addBox(2F, -10F, -1F, 2F, 4F, 2F),
                PartPose.ZERO);
        root.getChild("body").addOrReplaceChild("ragged_cloak", CubeListBuilder.create()
                .texOffs(16, 48).addBox(-4F, 8F, 2F, 8F, 4F, 1F),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 64);
    }
}
