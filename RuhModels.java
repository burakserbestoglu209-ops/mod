package com.ruhdas.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class RuhModels {
    public static LayerDefinition create(int index) {
        switch (index) {
            case 0: return kozkuyruk();
            case 1: return dalgacik();
            case 2: return yosunsirt();
            case 3: return ayazdis();
            case 4: return simsekkulak();
            case 5: return kayaboynuz();
            case 6: return bulutkanat();
            case 7: return golgepati();
            case 8: return isikboynuz();
            default: return kizilpul();
        }
    }

    private static LayerDefinition kozkuyruk() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -3.000F, -4.000F, 8.000F, 6.000F, 10.000F), PartPose.offsetAndRotation(0.000F, 16.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition chest = body.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(50, 16).addBox(-3.000F, -1.500F, -5.000F, 6.000F, 5.000F, 2.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition spike0 = body.addOrReplaceChild("spike0", CubeListBuilder.create().texOffs(8, 25).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 2.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -3.000F, -1.000F, 0.785F, 0.000F, 0.000F));
        PartDefinition spike1 = body.addOrReplaceChild("spike1", CubeListBuilder.create().texOffs(16, 25).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 2.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -3.000F, 2.000F, 0.785F, 0.000F, 0.000F));
        PartDefinition spike2 = body.addOrReplaceChild("spike2", CubeListBuilder.create().texOffs(24, 25).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 2.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -3.000F, 5.000F, 0.785F, 0.000F, 0.000F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(36, 0).addBox(-4.500F, -6.000F, -6.000F, 9.000F, 7.000F, 7.000F).texOffs(66, 16).addBox(-2.000F, -2.000F, -9.000F, 4.000F, 3.000F, 3.000F).texOffs(58, 25).addBox(-1.000F, -2.500F, -9.500F, 2.000F, 1.000F, 1.000F).texOffs(108, 16).addBox(3.500F, -2.000F, -4.000F, 2.000F, 3.000F, 2.000F).texOffs(116, 16).addBox(-5.500F, -2.000F, -4.000F, 2.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(0.000F, 14.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tuft = head.addOrReplaceChild("tuft", CubeListBuilder.create().texOffs(32, 25).addBox(-0.500F, -2.000F, -1.000F, 1.000F, 2.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -6.000F, -3.000F, -0.400F, 0.000F, 0.000F));
        PartDefinition earL = head.addOrReplaceChild("earL", CubeListBuilder.create().texOffs(80, 16).addBox(-1.500F, -5.000F, -0.500F, 3.000F, 5.000F, 1.000F).texOffs(38, 25).addBox(-0.500F, -4.000F, -0.800F, 1.000F, 3.000F, 1.000F).texOffs(46, 25).addBox(-0.500F, -7.000F, -0.500F, 1.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(3.000F, -6.000F, -2.000F, 0.000F, 0.000F, 0.300F));
        PartDefinition earR = head.addOrReplaceChild("earR", CubeListBuilder.create().texOffs(88, 16).addBox(-1.500F, -5.000F, -0.500F, 3.000F, 5.000F, 1.000F).texOffs(42, 25).addBox(-0.500F, -4.000F, -0.800F, 1.000F, 3.000F, 1.000F).texOffs(50, 25).addBox(-0.500F, -7.000F, -0.500F, 1.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(-3.000F, -6.000F, -2.000F, 0.000F, 0.000F, -0.300F));
        PartDefinition legFL = r.addOrReplaceChild("legFL", CubeListBuilder.create().texOffs(68, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 6.000F, 3.000F), PartPose.offsetAndRotation(2.500F, 18.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFR = r.addOrReplaceChild("legFR", CubeListBuilder.create().texOffs(80, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 6.000F, 3.000F), PartPose.offsetAndRotation(-2.500F, 18.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHL = r.addOrReplaceChild("legHL", CubeListBuilder.create().texOffs(92, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 6.000F, 3.000F), PartPose.offsetAndRotation(2.500F, 18.000F, 4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHR = r.addOrReplaceChild("legHR", CubeListBuilder.create().texOffs(104, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 6.000F, 3.000F), PartPose.offsetAndRotation(-2.500F, 18.000F, 4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(34, 16).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 5.000F), PartPose.offsetAndRotation(0.000F, 15.000F, 5.500F, 0.350F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 16).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 5.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 4.500F, 0.450F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(96, 16).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 3.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 4.500F, 0.400F, 0.000F, 0.000F));
        PartDefinition flame = tail3.addOrReplaceChild("flame", CubeListBuilder.create().texOffs(18, 16).addBox(-2.000F, -4.000F, -2.000F, 4.000F, 5.000F, 4.000F).texOffs(0, 25).addBox(-1.000F, -7.000F, -1.000F, 2.000F, 3.000F, 2.000F).texOffs(54, 25).addBox(-0.500F, -9.000F, -0.500F, 1.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 2.500F, -1.200F, 0.000F, 0.000F));
        PartDefinition wingL = r.addOrReplaceChild("wingL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingR = r.addOrReplaceChild("wingR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static LayerDefinition dalgacik() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -3.000F, -4.000F, 8.000F, 5.000F, 9.000F), PartPose.offsetAndRotation(0.000F, 19.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition fin = body.addOrReplaceChild("fin", CubeListBuilder.create().texOffs(68, 0).addBox(-0.500F, -3.000F, -2.000F, 1.000F, 3.000F, 7.000F), PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(34, 0).addBox(-5.000F, -5.000F, -7.000F, 10.000F, 7.000F, 7.000F), PartPose.offsetAndRotation(0.000F, 18.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition gill0L = head.addOrReplaceChild("gill0L", CubeListBuilder.create().texOffs(62, 14).addBox(0.000F, -1.000F, -0.500F, 3.000F, 2.000F, 1.000F).texOffs(70, 14).addBox(3.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(5.000F, -4.000F, -3.000F, 0.000F, 0.000F, -0.550F));
        PartDefinition gill0R = head.addOrReplaceChild("gill0R", CubeListBuilder.create().texOffs(76, 14).addBox(-3.000F, -1.000F, -0.500F, 3.000F, 2.000F, 1.000F).texOffs(84, 14).addBox(-5.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(-5.000F, -4.000F, -3.000F, 0.000F, 0.000F, 0.550F));
        PartDefinition gill1L = head.addOrReplaceChild("gill1L", CubeListBuilder.create().texOffs(90, 14).addBox(0.000F, -1.000F, -0.500F, 3.000F, 2.000F, 1.000F).texOffs(98, 14).addBox(3.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(5.000F, -1.500F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition gill1R = head.addOrReplaceChild("gill1R", CubeListBuilder.create().texOffs(104, 14).addBox(-3.000F, -1.000F, -0.500F, 3.000F, 2.000F, 1.000F).texOffs(112, 14).addBox(-5.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(-5.000F, -1.500F, -3.000F, 0.000F, 0.000F, -0.000F));
        PartDefinition gill2L = head.addOrReplaceChild("gill2L", CubeListBuilder.create().texOffs(118, 14).addBox(0.000F, -1.000F, -0.500F, 3.000F, 2.000F, 1.000F).texOffs(0, 21).addBox(3.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(5.000F, 1.000F, -3.000F, 0.000F, 0.000F, 0.550F));
        PartDefinition gill2R = head.addOrReplaceChild("gill2R", CubeListBuilder.create().texOffs(6, 21).addBox(-3.000F, -1.000F, -0.500F, 3.000F, 2.000F, 1.000F).texOffs(14, 21).addBox(-5.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(-5.000F, 1.000F, -3.000F, 0.000F, 0.000F, -0.550F));
        PartDefinition gem = head.addOrReplaceChild("gem", CubeListBuilder.create().texOffs(54, 14).addBox(-1.000F, -3.000F, -1.000F, 2.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -5.000F, -4.000F, 0.000F, 0.785F, 0.000F));
        PartDefinition legFL = r.addOrReplaceChild("legFL", CubeListBuilder.create().texOffs(0, 14).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 4.000F, 3.000F), PartPose.offsetAndRotation(4.000F, 20.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFR = r.addOrReplaceChild("legFR", CubeListBuilder.create().texOffs(12, 14).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 4.000F, 3.000F), PartPose.offsetAndRotation(-4.000F, 20.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHL = r.addOrReplaceChild("legHL", CubeListBuilder.create().texOffs(24, 14).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 4.000F, 3.000F), PartPose.offsetAndRotation(4.000F, 20.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHR = r.addOrReplaceChild("legHR", CubeListBuilder.create().texOffs(36, 14).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 4.000F, 3.000F), PartPose.offsetAndRotation(-4.000F, 20.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(94, 0).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 4.000F), PartPose.offsetAndRotation(0.000F, 18.000F, 5.000F, 0.100F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(110, 0).addBox(-1.000F, -2.000F, 0.000F, 2.000F, 4.000F, 4.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 4.000F, 0.150F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(84, 0).addBox(-0.500F, -3.000F, 0.000F, 1.000F, 6.000F, 4.000F).texOffs(48, 14).addBox(-0.500F, -2.000F, 4.000F, 1.000F, 4.000F, 2.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 4.000F, 0.150F, 0.000F, 0.000F));
        PartDefinition earL = head.addOrReplaceChild("earL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition earR = head.addOrReplaceChild("earR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingL = r.addOrReplaceChild("wingL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingR = r.addOrReplaceChild("wingR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static LayerDefinition yosunsirt() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(38, 0).addBox(-6.000F, 0.000F, -5.000F, 12.000F, 2.000F, 11.000F).texOffs(0, 0).addBox(-5.000F, -5.000F, -4.000F, 10.000F, 5.000F, 9.000F).texOffs(98, 14).addBox(-3.000F, -7.000F, -2.000F, 6.000F, 2.000F, 5.000F).texOffs(0, 14).addBox(-4.000F, 2.000F, -4.000F, 8.000F, 1.000F, 9.000F), PartPose.offsetAndRotation(0.000F, 18.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition flower0 = body.addOrReplaceChild("flower0", CubeListBuilder.create().texOffs(32, 24).addBox(0.000F, 0.000F, 0.000F, 2.000F, 1.000F, 2.000F).texOffs(88, 24).addBox(0.500F, 1.000F, 0.500F, 1.000F, 1.000F, 1.000F), PartPose.offsetAndRotation(2.000F, -8.000F, -1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition flower1 = body.addOrReplaceChild("flower1", CubeListBuilder.create().texOffs(40, 24).addBox(0.000F, 0.000F, 0.000F, 2.000F, 1.000F, 2.000F).texOffs(92, 24).addBox(0.500F, 1.000F, 0.500F, 1.000F, 1.000F, 1.000F), PartPose.offsetAndRotation(-3.000F, -8.000F, 2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition flower2 = body.addOrReplaceChild("flower2", CubeListBuilder.create().texOffs(48, 24).addBox(0.000F, 0.000F, 0.000F, 2.000F, 1.000F, 2.000F).texOffs(96, 24).addBox(0.500F, 1.000F, 0.500F, 1.000F, 1.000F, 1.000F), PartPose.offsetAndRotation(4.000F, -6.000F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition flower3 = body.addOrReplaceChild("flower3", CubeListBuilder.create().texOffs(56, 24).addBox(0.000F, 0.000F, 0.000F, 2.000F, 1.000F, 2.000F).texOffs(100, 24).addBox(0.500F, 1.000F, 0.500F, 1.000F, 1.000F, 1.000F), PartPose.offsetAndRotation(-5.000F, -6.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 24).addBox(-2.000F, -2.000F, -2.000F, 4.000F, 3.000F, 3.000F).texOffs(84, 0).addBox(-3.500F, -6.000F, -7.000F, 7.000F, 6.000F, 6.000F), PartPose.offsetAndRotation(0.000F, 18.000F, -5.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition earL = head.addOrReplaceChild("earL", CubeListBuilder.create().texOffs(24, 24).addBox(-0.500F, -3.000F, -0.500F, 1.000F, 3.000F, 1.000F).texOffs(64, 24).addBox(0.000F, -4.000F, -1.000F, 4.000F, 1.000F, 2.000F), PartPose.offsetAndRotation(0.500F, -6.000F, -4.000F, 0.000F, 0.000F, -0.300F));
        PartDefinition earR = head.addOrReplaceChild("earR", CubeListBuilder.create().texOffs(28, 24).addBox(-0.500F, -3.000F, -0.500F, 1.000F, 3.000F, 1.000F).texOffs(76, 24).addBox(-4.000F, -4.000F, -1.000F, 4.000F, 1.000F, 2.000F), PartPose.offsetAndRotation(-0.500F, -6.000F, -4.000F, 0.000F, 0.000F, 0.300F));
        PartDefinition legFL = r.addOrReplaceChild("legFL", CubeListBuilder.create().texOffs(34, 14).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 4.000F, 4.000F), PartPose.offsetAndRotation(5.000F, 20.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFR = r.addOrReplaceChild("legFR", CubeListBuilder.create().texOffs(50, 14).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 4.000F, 4.000F), PartPose.offsetAndRotation(-5.000F, 20.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHL = r.addOrReplaceChild("legHL", CubeListBuilder.create().texOffs(66, 14).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 4.000F, 4.000F), PartPose.offsetAndRotation(5.000F, 20.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHR = r.addOrReplaceChild("legHR", CubeListBuilder.create().texOffs(82, 14).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 4.000F, 4.000F), PartPose.offsetAndRotation(-5.000F, 20.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(14, 24).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 3.000F), PartPose.offsetAndRotation(0.000F, 20.000F, 6.000F, -0.200F, 0.000F, 0.000F));
        PartDefinition wingL = r.addOrReplaceChild("wingL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingR = r.addOrReplaceChild("wingR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static LayerDefinition ayazdis() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.500F, -3.000F, -4.000F, 7.000F, 6.000F, 10.000F).texOffs(62, 0).addBox(-4.500F, -3.500F, -5.000F, 9.000F, 7.000F, 4.000F), PartPose.offsetAndRotation(0.000F, 15.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition ice0 = body.addOrReplaceChild("ice0", CubeListBuilder.create().texOffs(104, 16).addBox(-1.000F, -3.000F, -1.000F, 2.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, -0.500F, 0.785F, 0.000F));
        PartDefinition ice1 = body.addOrReplaceChild("ice1", CubeListBuilder.create().texOffs(64, 16).addBox(-1.000F, -4.000F, -1.000F, 2.000F, 4.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -3.000F, 3.000F, -0.500F, 0.785F, 0.000F));
        PartDefinition ice2 = body.addOrReplaceChild("ice2", CubeListBuilder.create().texOffs(0, 27).addBox(-1.000F, -2.000F, -1.000F, 2.000F, 2.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -3.000F, 6.000F, -0.500F, 0.785F, 0.000F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(34, 0).addBox(-4.000F, -5.000F, -6.000F, 8.000F, 7.000F, 6.000F).texOffs(48, 16).addBox(-2.000F, -1.000F, -10.000F, 4.000F, 3.000F, 4.000F).texOffs(24, 27).addBox(-1.000F, -1.500F, -10.500F, 2.000F, 1.000F, 1.000F).texOffs(8, 27).addBox(-2.000F, 2.000F, -9.500F, 1.000F, 2.000F, 1.000F).texOffs(12, 27).addBox(1.000F, 2.000F, -9.500F, 1.000F, 2.000F, 1.000F).texOffs(112, 16).addBox(4.000F, -1.000F, -4.000F, 2.000F, 3.000F, 2.000F).texOffs(120, 16).addBox(-6.000F, -1.000F, -4.000F, 2.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(0.000F, 12.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition earL = head.addOrReplaceChild("earL", CubeListBuilder.create().texOffs(72, 16).addBox(-1.500F, -4.000F, -0.500F, 3.000F, 4.000F, 2.000F).texOffs(16, 27).addBox(-0.500F, -6.000F, 0.000F, 1.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(2.500F, -5.000F, -3.000F, 0.000F, 0.000F, 0.220F));
        PartDefinition earR = head.addOrReplaceChild("earR", CubeListBuilder.create().texOffs(82, 16).addBox(-1.500F, -4.000F, -0.500F, 3.000F, 4.000F, 2.000F).texOffs(20, 27).addBox(-0.500F, -6.000F, 0.000F, 1.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(-2.500F, -5.000F, -3.000F, 0.000F, 0.000F, -0.220F));
        PartDefinition legFL = r.addOrReplaceChild("legFL", CubeListBuilder.create().texOffs(88, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 8.000F, 3.000F), PartPose.offsetAndRotation(2.500F, 16.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFR = r.addOrReplaceChild("legFR", CubeListBuilder.create().texOffs(100, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 8.000F, 3.000F), PartPose.offsetAndRotation(-2.500F, 16.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHL = r.addOrReplaceChild("legHL", CubeListBuilder.create().texOffs(112, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 8.000F, 3.000F), PartPose.offsetAndRotation(2.500F, 16.000F, 4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHR = r.addOrReplaceChild("legHR", CubeListBuilder.create().texOffs(0, 16).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 8.000F, 3.000F), PartPose.offsetAndRotation(-2.500F, 16.000F, 4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(32, 16).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 4.000F), PartPose.offsetAndRotation(0.000F, 13.000F, 6.000F, 0.600F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(12, 16).addBox(-2.500F, -2.500F, 0.000F, 5.000F, 5.000F, 5.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 3.500F, 0.300F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(92, 16).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 3.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 4.500F, 0.200F, 0.000F, 0.000F));
        PartDefinition wingL = r.addOrReplaceChild("wingL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingR = r.addOrReplaceChild("wingR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static LayerDefinition simsekkulak() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.500F, -3.000F, -3.000F, 7.000F, 7.000F, 8.000F), PartPose.offsetAndRotation(0.000F, 18.000F, 1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition ruff = body.addOrReplaceChild("ruff", CubeListBuilder.create().texOffs(54, 15).addBox(-3.000F, -1.000F, -1.000F, 6.000F, 4.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -1.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(30, 0).addBox(-4.000F, -6.000F, -5.000F, 8.000F, 7.000F, 7.000F).texOffs(118, 15).addBox(-1.000F, -2.000F, -6.000F, 2.000F, 1.000F, 1.000F).texOffs(0, 23).addBox(-1.000F, 0.000F, -5.500F, 2.000F, 1.000F, 1.000F).texOffs(106, 15).addBox(2.500F, -2.000F, -5.400F, 2.000F, 2.000F, 1.000F).texOffs(112, 15).addBox(-4.500F, -2.000F, -5.400F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(0.000F, 15.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition earL = head.addOrReplaceChild("earL", CubeListBuilder.create().texOffs(70, 15).addBox(-1.000F, -5.000F, -0.500F, 2.000F, 5.000F, 1.000F).texOffs(82, 15).addBox(0.000F, -8.000F, -0.500F, 2.000F, 4.000F, 1.000F).texOffs(88, 15).addBox(-1.000F, -11.000F, -0.500F, 2.000F, 4.000F, 1.000F), PartPose.offsetAndRotation(2.000F, -6.000F, -1.000F, 0.000F, 0.000F, 0.220F));
        PartDefinition earR = head.addOrReplaceChild("earR", CubeListBuilder.create().texOffs(76, 15).addBox(-1.000F, -5.000F, -0.500F, 2.000F, 5.000F, 1.000F).texOffs(94, 15).addBox(-2.000F, -8.000F, -0.500F, 2.000F, 4.000F, 1.000F).texOffs(100, 15).addBox(-1.000F, -11.000F, -0.500F, 2.000F, 4.000F, 1.000F), PartPose.offsetAndRotation(-2.000F, -6.000F, -1.000F, 0.000F, 0.000F, -0.220F));
        PartDefinition legFL = r.addOrReplaceChild("legFL", CubeListBuilder.create().texOffs(8, 15).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 5.000F, 2.000F), PartPose.offsetAndRotation(2.000F, 19.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFR = r.addOrReplaceChild("legFR", CubeListBuilder.create().texOffs(16, 15).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 5.000F, 2.000F), PartPose.offsetAndRotation(-2.000F, 19.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHL = r.addOrReplaceChild("legHL", CubeListBuilder.create().texOffs(60, 0).addBox(-1.500F, -2.000F, -2.000F, 3.000F, 5.000F, 5.000F).texOffs(92, 0).addBox(-1.500F, 3.000F, -4.000F, 3.000F, 2.000F, 6.000F), PartPose.offsetAndRotation(3.500F, 19.000F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHR = r.addOrReplaceChild("legHR", CubeListBuilder.create().texOffs(76, 0).addBox(-1.500F, -2.000F, -2.000F, 3.000F, 5.000F, 5.000F).texOffs(110, 0).addBox(-1.500F, 3.000F, -4.000F, 3.000F, 2.000F, 6.000F), PartPose.offsetAndRotation(-3.500F, 19.000F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(24, 15).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 3.000F), PartPose.offsetAndRotation(0.000F, 17.000F, 5.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 15).addBox(-0.500F, -5.000F, 0.000F, 1.000F, 5.000F, 3.000F).texOffs(38, 15).addBox(-0.500F, -7.000F, 2.000F, 1.000F, 4.000F, 3.000F).texOffs(46, 15).addBox(-0.500F, -10.000F, 0.000F, 1.000F, 4.000F, 3.000F), PartPose.offsetAndRotation(0.000F, -1.000F, 2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingL = r.addOrReplaceChild("wingL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingR = r.addOrReplaceChild("wingR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static LayerDefinition kayaboynuz() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-5.000F, -4.000F, -5.000F, 10.000F, 8.000F, 11.000F), PartPose.offsetAndRotation(0.000F, 15.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition plate0 = body.addOrReplaceChild("plate0", CubeListBuilder.create().texOffs(32, 19).addBox(-3.500F, -2.000F, -1.500F, 7.000F, 3.000F, 3.000F).texOffs(100, 30).addBox(-1.000F, -4.000F, -1.000F, 2.000F, 2.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -4.000F, -3.000F, -0.250F, 0.000F, 0.000F));
        PartDefinition plate1 = body.addOrReplaceChild("plate1", CubeListBuilder.create().texOffs(52, 19).addBox(-4.000F, -2.000F, -1.500F, 8.000F, 3.000F, 3.000F).texOffs(108, 30).addBox(-1.000F, -4.000F, -1.000F, 2.000F, 2.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -4.000F, 0.000F, -0.250F, 0.000F, 0.000F));
        PartDefinition plate2 = body.addOrReplaceChild("plate2", CubeListBuilder.create().texOffs(74, 19).addBox(-3.000F, -2.000F, -1.500F, 6.000F, 3.000F, 3.000F).texOffs(116, 30).addBox(-1.000F, -4.000F, -1.000F, 2.000F, 2.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -4.000F, 3.500F, -0.250F, 0.000F, 0.000F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(42, 0).addBox(-4.000F, -4.000F, -6.000F, 8.000F, 8.000F, 6.000F).texOffs(92, 19).addBox(-2.500F, 0.000F, -8.000F, 5.000F, 4.000F, 2.000F).texOffs(124, 30).addBox(-1.500F, 1.000F, -8.300F, 1.000F, 1.000F, 1.000F).texOffs(0, 36).addBox(0.500F, 1.000F, -8.300F, 1.000F, 1.000F, 1.000F).texOffs(48, 30).addBox(-3.000F, -5.000F, -6.500F, 6.000F, 2.000F, 3.000F).texOffs(66, 30).addBox(-1.000F, -7.000F, -6.000F, 2.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(0.000F, 13.000F, -5.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition hornL = head.addOrReplaceChild("hornL", CubeListBuilder.create().texOffs(106, 19).addBox(0.000F, -2.000F, -1.000F, 3.000F, 3.000F, 3.000F).texOffs(16, 19).addBox(2.000F, -1.000F, 0.500F, 2.000F, 6.000F, 2.000F).texOffs(0, 30).addBox(2.000F, 3.000F, -3.000F, 2.000F, 2.000F, 4.000F).texOffs(74, 30).addBox(2.000F, 1.000F, -4.000F, 2.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(4.000F, -3.000F, -3.000F, 0.000F, 0.000F, -0.100F));
        PartDefinition hornR = head.addOrReplaceChild("hornR", CubeListBuilder.create().texOffs(12, 30).addBox(-3.000F, -2.000F, -1.000F, 3.000F, 3.000F, 3.000F).texOffs(24, 19).addBox(-4.000F, -1.000F, 0.500F, 2.000F, 6.000F, 2.000F).texOffs(24, 30).addBox(-4.000F, 3.000F, -3.000F, 2.000F, 2.000F, 4.000F).texOffs(82, 30).addBox(-4.000F, 1.000F, -4.000F, 2.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(-4.000F, -3.000F, -3.000F, 0.000F, 0.000F, 0.100F));
        PartDefinition legFL = r.addOrReplaceChild("legFL", CubeListBuilder.create().texOffs(70, 0).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 7.000F, 4.000F), PartPose.offsetAndRotation(3.500F, 17.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFR = r.addOrReplaceChild("legFR", CubeListBuilder.create().texOffs(86, 0).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 7.000F, 4.000F), PartPose.offsetAndRotation(-3.500F, 17.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHL = r.addOrReplaceChild("legHL", CubeListBuilder.create().texOffs(102, 0).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 7.000F, 4.000F), PartPose.offsetAndRotation(3.500F, 17.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHR = r.addOrReplaceChild("legHR", CubeListBuilder.create().texOffs(0, 19).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 7.000F, 4.000F), PartPose.offsetAndRotation(-3.500F, 17.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(90, 30).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 3.000F), PartPose.offsetAndRotation(0.000F, 13.000F, 6.000F, 0.400F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(36, 30).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 3.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition earL = head.addOrReplaceChild("earL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition earR = head.addOrReplaceChild("earR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingL = r.addOrReplaceChild("wingL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingR = r.addOrReplaceChild("wingR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static LayerDefinition bulutkanat() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(36, 0).addBox(-4.000F, -3.000F, -3.000F, 8.000F, 8.000F, 7.000F), PartPose.offsetAndRotation(0.000F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.000F, -8.000F, -4.000F, 10.000F, 8.000F, 8.000F).texOffs(50, 16).addBox(-1.000F, -3.000F, -6.000F, 2.000F, 2.000F, 2.000F), PartPose.offsetAndRotation(0.000F, 14.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition halo = head.addOrReplaceChild("halo", CubeListBuilder.create().texOffs(0, 23).addBox(-3.000F, 0.000F, -3.000F, 6.000F, 1.000F, 1.000F).texOffs(14, 23).addBox(-3.000F, 0.000F, 2.000F, 6.000F, 1.000F, 1.000F).texOffs(10, 16).addBox(-3.000F, 0.000F, -2.000F, 1.000F, 1.000F, 4.000F).texOffs(20, 16).addBox(2.000F, 0.000F, -2.000F, 1.000F, 1.000F, 4.000F), PartPose.offsetAndRotation(0.000F, -11.000F, 0.000F, 0.150F, 0.000F, 0.000F));
        PartDefinition earL = head.addOrReplaceChild("earL", CubeListBuilder.create().texOffs(58, 16).addBox(-1.000F, -3.000F, -0.500F, 2.000F, 3.000F, 1.000F).texOffs(64, 16).addBox(0.000F, -5.000F, -0.500F, 1.000F, 3.000F, 1.000F), PartPose.offsetAndRotation(3.500F, -8.000F, -2.000F, 0.000F, 0.000F, 0.550F));
        PartDefinition earR = head.addOrReplaceChild("earR", CubeListBuilder.create().texOffs(68, 16).addBox(-1.000F, -3.000F, -0.500F, 2.000F, 3.000F, 1.000F).texOffs(74, 16).addBox(-1.000F, -5.000F, -0.500F, 1.000F, 3.000F, 1.000F), PartPose.offsetAndRotation(-3.500F, -8.000F, -2.000F, 0.000F, 0.000F, -0.550F));
        PartDefinition wingL = r.addOrReplaceChild("wingL", CubeListBuilder.create().texOffs(66, 0).addBox(0.000F, -1.000F, -3.000F, 1.000F, 7.000F, 6.000F).texOffs(94, 0).addBox(0.000F, 4.000F, -1.000F, 1.000F, 4.000F, 5.000F).texOffs(118, 0).addBox(0.000F, 6.000F, 2.000F, 1.000F, 3.000F, 4.000F), PartPose.offsetAndRotation(4.000F, 15.000F, 0.000F, 0.000F, 0.000F, -0.200F));
        PartDefinition wingR = r.addOrReplaceChild("wingR", CubeListBuilder.create().texOffs(80, 0).addBox(-1.000F, -1.000F, -3.000F, 1.000F, 7.000F, 6.000F).texOffs(106, 0).addBox(-1.000F, 4.000F, -1.000F, 1.000F, 4.000F, 5.000F).texOffs(0, 16).addBox(-1.000F, 6.000F, 2.000F, 1.000F, 3.000F, 4.000F), PartPose.offsetAndRotation(-4.000F, 15.000F, 0.000F, 0.000F, 0.000F, 0.200F));
        PartDefinition legFL = r.addOrReplaceChild("legFL", CubeListBuilder.create().texOffs(116, 16).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F).texOffs(78, 16).addBox(-1.500F, 1.000F, -2.500F, 3.000F, 1.000F, 3.000F), PartPose.offsetAndRotation(2.000F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFR = r.addOrReplaceChild("legFR", CubeListBuilder.create().texOffs(120, 16).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F).texOffs(90, 16).addBox(-1.500F, 1.000F, -2.500F, 3.000F, 1.000F, 3.000F), PartPose.offsetAndRotation(-2.000F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(30, 16).addBox(-3.000F, -0.500F, 0.000F, 6.000F, 1.000F, 4.000F), PartPose.offsetAndRotation(0.000F, 20.000F, 4.000F, -0.350F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(102, 16).addBox(-2.000F, -0.400F, 0.000F, 4.000F, 1.000F, 3.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHL = r.addOrReplaceChild("legHL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHR = r.addOrReplaceChild("legHR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static LayerDefinition golgepati() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -2.500F, -4.000F, 6.000F, 5.000F, 9.000F), PartPose.offsetAndRotation(0.000F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition ruff = body.addOrReplaceChild("ruff", CubeListBuilder.create().texOffs(90, 0).addBox(-3.500F, -2.000F, -1.000F, 7.000F, 5.000F, 2.000F), PartPose.offsetAndRotation(0.000F, 0.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(30, 0).addBox(-4.000F, -5.000F, -5.000F, 8.000F, 7.000F, 6.000F).texOffs(52, 14).addBox(-1.500F, -1.000F, -6.000F, 3.000F, 2.000F, 1.000F).texOffs(84, 14).addBox(-0.500F, -1.000F, -6.300F, 1.000F, 1.000F, 1.000F).texOffs(88, 14).addBox(-1.000F, -4.000F, -5.300F, 2.000F, 1.000F, 1.000F).texOffs(94, 14).addBox(-0.500F, -5.000F, -5.300F, 1.000F, 1.000F, 1.000F).texOffs(60, 14).addBox(4.000F, 0.000F, -3.000F, 2.000F, 2.000F, 1.000F).texOffs(66, 14).addBox(-6.000F, 0.000F, -3.000F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(0.000F, 14.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition earL = head.addOrReplaceChild("earL", CubeListBuilder.create().texOffs(36, 14).addBox(-1.500F, -3.000F, -0.500F, 3.000F, 3.000F, 1.000F).texOffs(72, 14).addBox(-1.000F, -5.000F, -0.500F, 2.000F, 2.000F, 1.000F).texOffs(98, 14).addBox(-0.500F, -6.000F, -0.500F, 1.000F, 1.000F, 1.000F), PartPose.offsetAndRotation(2.500F, -5.000F, -2.000F, 0.000F, 0.000F, 0.250F));
        PartDefinition earR = head.addOrReplaceChild("earR", CubeListBuilder.create().texOffs(44, 14).addBox(-1.500F, -3.000F, -0.500F, 3.000F, 3.000F, 1.000F).texOffs(78, 14).addBox(-1.000F, -5.000F, -0.500F, 2.000F, 2.000F, 1.000F).texOffs(102, 14).addBox(-0.500F, -6.000F, -0.500F, 1.000F, 1.000F, 1.000F), PartPose.offsetAndRotation(-2.500F, -5.000F, -2.000F, 0.000F, 0.000F, -0.250F));
        PartDefinition legFL = r.addOrReplaceChild("legFL", CubeListBuilder.create().texOffs(58, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 6.000F, 2.000F), PartPose.offsetAndRotation(2.000F, 18.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFR = r.addOrReplaceChild("legFR", CubeListBuilder.create().texOffs(66, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 6.000F, 2.000F), PartPose.offsetAndRotation(-2.000F, 18.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHL = r.addOrReplaceChild("legHL", CubeListBuilder.create().texOffs(74, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 6.000F, 2.000F), PartPose.offsetAndRotation(2.000F, 18.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHR = r.addOrReplaceChild("legHR", CubeListBuilder.create().texOffs(82, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 6.000F, 2.000F), PartPose.offsetAndRotation(-2.000F, 18.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(108, 0).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 5.000F), PartPose.offsetAndRotation(0.000F, 15.000F, 5.000F, 0.800F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 14).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 5.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 4.500F, 0.500F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(26, 14).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 3.000F).texOffs(14, 14).addBox(-1.500F, -1.500F, 3.000F, 3.000F, 3.000F, 3.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 4.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition wingL = r.addOrReplaceChild("wingL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingR = r.addOrReplaceChild("wingR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static LayerDefinition isikboynuz() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.500F, -3.000F, -4.000F, 7.000F, 6.000F, 10.000F), PartPose.offsetAndRotation(0.000F, 14.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition collar = body.addOrReplaceChild("collar", CubeListBuilder.create().texOffs(0, 16).addBox(-4.000F, -2.000F, -1.000F, 8.000F, 2.000F, 3.000F).texOffs(52, 16).addBox(-3.000F, 0.000F, -1.500F, 6.000F, 2.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -1.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(90, 0).addBox(-1.500F, -4.000F, -2.000F, 3.000F, 6.000F, 3.000F).texOffs(34, 0).addBox(-3.000F, -9.000F, -5.000F, 6.000F, 6.000F, 6.000F).texOffs(22, 16).addBox(-1.500F, -6.000F, -7.000F, 3.000F, 3.000F, 2.000F).texOffs(108, 16).addBox(-1.000F, -6.000F, -7.300F, 2.000F, 1.000F, 1.000F), PartPose.offsetAndRotation(0.000F, 12.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition earL = head.addOrReplaceChild("earL", CubeListBuilder.create().texOffs(32, 16).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F), PartPose.offsetAndRotation(3.000F, -8.000F, -1.000F, 0.000F, 0.000F, 1.150F));
        PartDefinition earR = head.addOrReplaceChild("earR", CubeListBuilder.create().texOffs(38, 16).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F), PartPose.offsetAndRotation(-3.000F, -8.000F, -1.000F, 0.000F, 0.000F, -1.150F));
        PartDefinition hornL = head.addOrReplaceChild("hornL", CubeListBuilder.create().texOffs(44, 16).addBox(0.000F, -4.000F, 0.000F, 1.000F, 4.000F, 1.000F).texOffs(114, 16).addBox(1.000F, -5.000F, 0.000F, 3.000F, 1.000F, 1.000F).texOffs(68, 16).addBox(3.000F, -8.000F, 0.000F, 1.000F, 3.000F, 1.000F).texOffs(76, 16).addBox(1.000F, -7.000F, 0.000F, 1.000F, 2.000F, 1.000F).texOffs(80, 16).addBox(3.000F, -6.000F, -2.000F, 1.000F, 1.000F, 2.000F), PartPose.offsetAndRotation(1.500F, -9.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition hornR = head.addOrReplaceChild("hornR", CubeListBuilder.create().texOffs(48, 16).addBox(-1.000F, -4.000F, 0.000F, 1.000F, 4.000F, 1.000F).texOffs(0, 21).addBox(-4.000F, -5.000F, 0.000F, 3.000F, 1.000F, 1.000F).texOffs(72, 16).addBox(-4.000F, -8.000F, 0.000F, 1.000F, 3.000F, 1.000F).texOffs(86, 16).addBox(-2.000F, -7.000F, 0.000F, 1.000F, 2.000F, 1.000F).texOffs(90, 16).addBox(-4.000F, -6.000F, -2.000F, 1.000F, 1.000F, 2.000F), PartPose.offsetAndRotation(-1.500F, -9.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition bloom = head.addOrReplaceChild("bloom", CubeListBuilder.create().texOffs(96, 16).addBox(0.000F, 0.000F, 0.000F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(3.500F, -15.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFL = r.addOrReplaceChild("legFL", CubeListBuilder.create().texOffs(58, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 8.000F, 2.000F), PartPose.offsetAndRotation(2.500F, 16.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFR = r.addOrReplaceChild("legFR", CubeListBuilder.create().texOffs(66, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 8.000F, 2.000F), PartPose.offsetAndRotation(-2.500F, 16.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHL = r.addOrReplaceChild("legHL", CubeListBuilder.create().texOffs(74, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 8.000F, 2.000F), PartPose.offsetAndRotation(2.500F, 16.000F, 4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHR = r.addOrReplaceChild("legHR", CubeListBuilder.create().texOffs(82, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 8.000F, 2.000F), PartPose.offsetAndRotation(-2.500F, 16.000F, 4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(102, 0).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 3.000F).texOffs(102, 16).addBox(-0.500F, -2.500F, 2.000F, 1.000F, 1.000F, 2.000F), PartPose.offsetAndRotation(0.000F, 12.000F, 6.000F, 0.500F, 0.000F, 0.000F));
        PartDefinition wingL = r.addOrReplaceChild("wingL", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wingR = r.addOrReplaceChild("wingR", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static LayerDefinition kizilpul() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.500F, -3.000F, -4.000F, 7.000F, 7.000F, 9.000F).texOffs(34, 16).addBox(-2.500F, -1.000F, -4.500F, 5.000F, 5.000F, 1.000F), PartPose.offsetAndRotation(0.000F, 16.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition plate0 = body.addOrReplaceChild("plate0", CubeListBuilder.create().texOffs(92, 16).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -3.000F, -2.000F, 0.700F, 0.000F, 0.000F));
        PartDefinition plate1 = body.addOrReplaceChild("plate1", CubeListBuilder.create().texOffs(98, 16).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -3.000F, 1.000F, 0.700F, 0.000F, 0.000F));
        PartDefinition plate2 = body.addOrReplaceChild("plate2", CubeListBuilder.create().texOffs(104, 16).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(0.000F, -3.000F, 4.000F, 0.700F, 0.000F, 0.000F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create().texOffs(32, 0).addBox(-4.000F, -5.000F, -6.000F, 8.000F, 6.000F, 6.000F).texOffs(0, 16).addBox(-2.500F, -2.000F, -10.000F, 5.000F, 3.000F, 4.000F).texOffs(98, 23).addBox(-1.500F, -2.300F, -10.200F, 1.000F, 1.000F, 1.000F).texOffs(102, 23).addBox(0.500F, -2.300F, -10.200F, 1.000F, 1.000F, 1.000F).texOffs(106, 23).addBox(-2.000F, 1.000F, -9.600F, 1.000F, 1.000F, 1.000F).texOffs(110, 23).addBox(1.000F, 1.000F, -9.600F, 1.000F, 1.000F, 1.000F), PartPose.offsetAndRotation(0.000F, 13.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition earL = head.addOrReplaceChild("earL", CubeListBuilder.create().texOffs(110, 16).addBox(-0.500F, -3.000F, -0.500F, 2.000F, 3.000F, 2.000F).texOffs(50, 23).addBox(0.000F, -5.000F, 0.500F, 1.000F, 3.000F, 1.000F).texOffs(66, 23).addBox(0.000F, -6.000F, 2.000F, 1.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(2.500F, -5.000F, -2.000F, -0.450F, 0.000F, 0.300F));
        PartDefinition earR = head.addOrReplaceChild("earR", CubeListBuilder.create().texOffs(118, 16).addBox(-1.500F, -3.000F, -0.500F, 2.000F, 3.000F, 2.000F).texOffs(54, 23).addBox(-1.000F, -5.000F, 0.500F, 1.000F, 3.000F, 1.000F).texOffs(70, 23).addBox(-1.000F, -6.000F, 2.000F, 1.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(-2.500F, -5.000F, -2.000F, -0.450F, 0.000F, -0.300F));
        PartDefinition wingL = r.addOrReplaceChild("wingL", CubeListBuilder.create().texOffs(0, 28).addBox(0.000F, -1.000F, -1.000F, 9.000F, 1.000F, 1.000F).texOffs(58, 23).addBox(8.000F, -3.000F, -1.000F, 1.000F, 3.000F, 1.000F).texOffs(0, 23).addBox(1.000F, 0.000F, -0.600F, 8.000F, 4.000F, 1.000F).texOffs(74, 23).addBox(2.000F, 4.000F, -0.600F, 2.000F, 2.000F, 1.000F).texOffs(80, 23).addBox(6.000F, 4.000F, -0.600F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(3.500F, 13.000F, 0.000F, 0.000F, -0.350F, -0.350F));
        PartDefinition wingR = r.addOrReplaceChild("wingR", CubeListBuilder.create().texOffs(20, 28).addBox(-9.000F, -1.000F, -1.000F, 9.000F, 1.000F, 1.000F).texOffs(62, 23).addBox(-9.000F, -3.000F, -1.000F, 1.000F, 3.000F, 1.000F).texOffs(18, 23).addBox(-9.000F, 0.000F, -0.600F, 8.000F, 4.000F, 1.000F).texOffs(86, 23).addBox(-4.000F, 4.000F, -0.600F, 2.000F, 2.000F, 1.000F).texOffs(92, 23).addBox(-8.000F, 4.000F, -0.600F, 2.000F, 2.000F, 1.000F), PartPose.offsetAndRotation(-3.500F, 13.000F, 0.000F, 0.000F, 0.350F, 0.350F));
        PartDefinition legFL = r.addOrReplaceChild("legFL", CubeListBuilder.create().texOffs(18, 16).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 5.000F, 2.000F), PartPose.offsetAndRotation(3.000F, 19.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legFR = r.addOrReplaceChild("legFR", CubeListBuilder.create().texOffs(26, 16).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 5.000F, 2.000F), PartPose.offsetAndRotation(-3.000F, 19.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHL = r.addOrReplaceChild("legHL", CubeListBuilder.create().texOffs(60, 0).addBox(-1.500F, -1.000F, -2.000F, 3.000F, 5.000F, 4.000F).texOffs(46, 16).addBox(-1.500F, 4.000F, -3.000F, 3.000F, 2.000F, 4.000F), PartPose.offsetAndRotation(3.500F, 18.000F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition legHR = r.addOrReplaceChild("legHR", CubeListBuilder.create().texOffs(74, 0).addBox(-1.500F, -1.000F, -2.000F, 3.000F, 5.000F, 4.000F).texOffs(60, 16).addBox(-1.500F, 4.000F, -3.000F, 3.000F, 2.000F, 4.000F), PartPose.offsetAndRotation(-3.500F, 18.000F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = r.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(88, 0).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 5.000F), PartPose.offsetAndRotation(0.000F, 18.000F, 4.500F, 0.050F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(106, 0).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 5.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 4.500F, 0.350F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(74, 16).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 4.000F).texOffs(86, 16).addBox(-0.500F, -4.000F, 3.000F, 1.000F, 4.000F, 2.000F).texOffs(36, 23).addBox(-0.500F, -5.000F, 4.000F, 1.000F, 2.000F, 3.000F).texOffs(44, 23).addBox(-0.500F, -7.000F, 3.000F, 1.000F, 3.000F, 2.000F), PartPose.offsetAndRotation(0.000F, 0.000F, 4.500F, 0.450F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
