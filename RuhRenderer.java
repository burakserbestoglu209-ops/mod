package com.ruhdas.client;

import com.ruhdas.RuhEntity;
import com.ruhdas.RuhdasMod;
import com.ruhdas.Species;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class RuhRenderer extends MobRenderer<RuhEntity, RuhModel> {
    private final ResourceLocation texture;
    private final RenderType glow;

    public static ModelLayerLocation layer(Species s) {
        return new ModelLayerLocation(new ResourceLocation(RuhdasMod.ID, s.id), "main");
    }

    public RuhRenderer(EntityRendererProvider.Context context, Species s) {
        super(context, new RuhModel(context.bakeLayer(layer(s))), s.width * 0.55F);
        texture = new ResourceLocation(RuhdasMod.ID, "textures/entity/" + s.id + ".png");
        glow = RenderType.eyes(new ResourceLocation(RuhdasMod.ID, "textures/entity/" + s.id + "_glow.png"));
        addLayer(new EyesLayer<RuhEntity, RuhModel>(this) {
            @Override
            public RenderType renderType() {
                return glow;
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(RuhEntity entity) {
        return texture;
    }
}
