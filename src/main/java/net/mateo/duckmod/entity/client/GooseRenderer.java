package net.mateo.duckmod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.mateo.duckmod.DuckMod;
import net.mateo.duckmod.entity.client.model.BabyGooseModel;
import net.mateo.duckmod.entity.client.model.GooseModel;
import net.mateo.duckmod.entity.client.model.MaleGooseModel;
import net.mateo.duckmod.entity.custom.GooseEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GooseRenderer extends MobRenderer<GooseEntity, GooseModel> {

    private static final ResourceLocation GOOSE_FEMALE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(DuckMod.MOD_ID, "textures/entity/goose.png");
    private static final ResourceLocation GOOSE_MALE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(DuckMod.MOD_ID, "textures/entity/goose_male.png");
    private static final ResourceLocation GOOSE_BABY_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(DuckMod.MOD_ID, "textures/entity/goose_baby.png");

    private final GooseModel femaleModel;
    private final MaleGooseModel maleModel;
    private final BabyGooseModel babyModel;

    public GooseRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new GooseModel(pContext.bakeLayer(ModModelLayers.GOOSE)), 0.1f);
        this.femaleModel = this.model;
        this.maleModel = new MaleGooseModel(pContext.bakeLayer(ModModelLayers.MALE_GOOSE));
        this.babyModel = new BabyGooseModel(pContext.bakeLayer(ModModelLayers.BABY_GOOSE));
    }

    @Override
    public ResourceLocation getTextureLocation(GooseEntity pEntity) {
        if (pEntity.isBaby()) return GOOSE_BABY_TEXTURE;
        return pEntity.isMale() ? GOOSE_MALE_TEXTURE : GOOSE_FEMALE_TEXTURE;
    }

    @Override
    public void render(GooseEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {
        if (pEntity.isBaby()) {
            this.model = babyModel;
            pPoseStack.scale(0.5f, 0.5f, 0.5f);
            if (pEntity.isInWaterOrRain()) {
                pPoseStack.translate(0.0D, 0.125D, 0.0D);
            }
        } else {
            this.model = pEntity.isMale() ? maleModel : femaleModel;
        }

        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}