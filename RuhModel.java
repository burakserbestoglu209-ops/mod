package com.ruhdas.client;

import com.ruhdas.RuhEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Every species shares the same skeleton names, so one class animates them all. */
public class RuhModel extends HierarchicalModel<RuhEntity> {
    private final ModelPart root, body, head, earL, earR, legFL, legFR, legHL, legHR, wingL, wingR, tail1, tail2, tail3;

    public RuhModel(ModelPart root) {
        this.root = root;
        body = root.getChild("body");
        head = root.getChild("head");
        earL = head.getChild("earL");
        earR = head.getChild("earR");
        legFL = root.getChild("legFL");
        legFR = root.getChild("legFR");
        legHL = root.getChild("legHL");
        legHR = root.getChild("legHR");
        wingL = root.getChild("wingL");
        wingR = root.getChild("wingR");
        tail1 = root.getChild("tail1");
        tail2 = tail1.getChild("tail2");
        tail3 = tail2.getChild("tail3");
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(RuhEntity entity, float swing, float amount, float age, float headYaw, float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float time = age + entity.getId() * 7;
        head.yRot = headYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD;

        float step = Mth.cos(swing * 0.6662F) * 1.2F * amount;
        legFL.xRot = step;
        legHR.xRot = step;
        legFR.xRot = -step;
        legHL.xRot = -step;

        float breath = Mth.sin(time * 0.1F) * 0.25F;
        body.y += breath;
        head.y += breath;

        float twitch = Math.max(0.0F, Mth.sin(time * 0.07F) - 0.95F) * 4.0F;
        earL.zRot += twitch;
        earR.zRot -= twitch;

        float flap = Mth.sin(time * (amount > 0.1F ? 0.8F : 0.12F)) * (amount > 0.1F ? 0.6F : 0.15F);
        wingL.zRot -= flap;
        wingR.zRot += flap;

        tail1.yRot = Mth.sin(time * 0.12F) * 0.22F;
        tail2.yRot = Mth.sin(time * 0.12F - 0.8F) * 0.22F;
        tail3.yRot = Mth.sin(time * 0.12F - 1.6F) * 0.25F;
    }
}
