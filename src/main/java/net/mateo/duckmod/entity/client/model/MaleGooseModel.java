package net.mateo.duckmod.entity.client.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class MaleGooseModel extends GooseModel {

    public MaleGooseModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition pierna = root.addOrReplaceChild("pierna", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        pierna.addOrReplaceChild("der2", CubeListBuilder.create()
                .texOffs(62, 40).addBox(-1.81F, 2.7334F, -4.074F, 4.0F, 0.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(78, 54).addBox(-0.712F, -1.884F, 0.376F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.4F)),
                PartPose.offset(-2.8778F, -2.7334F, 0.7098F));

        pierna.addOrReplaceChild("izq2", CubeListBuilder.create()
                .texOffs(78, 61).addBox(-1.312F, -1.884F, 0.376F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.4F))
                .texOffs(62, 47).addBox(-2.31F, 2.7334F, -4.074F, 4.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.offset(2.9422F, -2.7334F, 0.7098F));

        PartDefinition cuerpo = root.addOrReplaceChild("cuerpo", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.037F, -3.38F, -3.5625F, 8.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.037F, -7.5473F, -1.7416F));

        cuerpo.addOrReplaceChild("cuerpoarriba_r1", CubeListBuilder.create()
                .texOffs(30, 40).addBox(-4.0318F, -4.1197F, -3.8803F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.001F)),
                PartPose.offsetAndRotation(-0.0052F, -0.8261F, -2.0229F, -1.0908F, 0.0F, 0.0F));

        PartDefinition alas = cuerpo.addOrReplaceChild("alas", CubeListBuilder.create(), PartPose.offset(0.0146F, 0.8563F, 1.9665F));

        // Left wing — mirrored to share UV with the right wing
        alas.addOrReplaceChild("izq", CubeListBuilder.create()
                .texOffs(40, 0).mirror().addBox(-1.733F, -3.9404F, -1.273F, 2.0F, 5.0F, 13.0F, new CubeDeformation(-0.4F)).mirror(false)
                .texOffs(0, 70).mirror().addBox(-1.4738F, -1.5772F, 0.6018F, 2.0F, 6.0F, 6.0F, new CubeDeformation(-0.31F)).mirror(false)
                .texOffs(32, 20).mirror().addBox(-1.589F, -3.4384F, -0.447F, 2.0F, 6.0F, 14.0F, new CubeDeformation(-0.35F)).mirror(false)
                .texOffs(54, 56).mirror().addBox(-1.445F, -1.5484F, 3.483F, 2.0F, 6.0F, 10.0F, new CubeDeformation(-0.3F)).mirror(false)
                .texOffs(16, 72).mirror().addBox(-1.6178F, -2.8852F, -0.8062F, 2.0F, 6.0F, 6.0F, new CubeDeformation(-0.36F)).mirror(false),
                PartPose.offset(4.7336F, 0.0F, -2.91F));

        alas.addOrReplaceChild("der", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-0.497F, -3.9404F, -1.273F, 2.0F, 5.0F, 13.0F, new CubeDeformation(-0.4F))
                .texOffs(0, 70).addBox(-0.7562F, -1.5772F, 0.6018F, 2.0F, 6.0F, 6.0F, new CubeDeformation(-0.31F))
                .texOffs(16, 72).addBox(-0.6122F, -2.8852F, -0.8062F, 2.0F, 6.0F, 6.0F, new CubeDeformation(-0.36F))
                .texOffs(32, 20).addBox(-0.641F, -3.4384F, -0.447F, 2.0F, 6.0F, 14.0F, new CubeDeformation(-0.35F))
                .texOffs(54, 56).addBox(-0.785F, -1.5484F, 3.483F, 2.0F, 6.0F, 10.0F, new CubeDeformation(-0.3F)),
                PartPose.offset(-4.6068F, 0.0F, -2.91F));

        // Extra pivot for male-specific wing detail (no cubes, just a pivot point)
        alas.addOrReplaceChild("der3", CubeListBuilder.create(), PartPose.offset(-4.6068F, 0.0F, -2.91F));

        // Longer neck than female
        PartDefinition cuello = cuerpo.addOrReplaceChild("cuello", CubeListBuilder.create(), PartPose.offset(-0.1548F, -1.2904F, -3.9267F));

        cuello.addOrReplaceChild("cuello2_r1", CubeListBuilder.create()
                .texOffs(80, 26).addBox(-2.8222F, -3.72F, 0.72F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.251F)),
                PartPose.offsetAndRotation(1.941F, -6.9946F, -0.7116F, 0.0873F, 0.0F, 0.0F));

        cuello.addOrReplaceChild("cuello3_r1", CubeListBuilder.create()
                .texOffs(80, 22).addBox(-2.8222F, -3.72F, 0.72F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.251F)),
                PartPose.offsetAndRotation(1.94F, -8.9097F, -0.5414F, 0.3491F, 0.0F, 0.0F));

        cuello.addOrReplaceChild("cuello1_r1", CubeListBuilder.create()
                .texOffs(72, 72).addBox(-2.8222F, -6.78F, 0.72F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.251F)),
                PartPose.offsetAndRotation(1.94F, -2.5086F, -2.4102F, -0.2618F, 0.0F, 0.0F));

        // Head sits higher due to longer neck; has a distinctive knob on top
        PartDefinition cabeza = cuello.addOrReplaceChild("cabeza", CubeListBuilder.create()
                .texOffs(70, 12).addBox(-1.3822F, -2.2013F, -1.5141F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F))
                .texOffs(78, 68).addBox(-0.3822F, 0.3607F, -4.3181F, 1.0F, 0.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(40, 18).addBox(-1.5322F, -1.2593F, -0.6863F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(39, 17).addBox(-0.4072F, -1.7593F, -3.1863F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(44, 18).addBox(0.7678F, -1.2593F, -0.6863F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -12.5656F, -0.4298F, 0.0524F, -0.0436F, -0.0023F));

        cabeza.addOrReplaceChild("Bocaarriba", CubeListBuilder.create()
                .texOffs(64, 30).addBox(-0.8822F, -1.5589F, -6.1337F, 2.0F, 2.0F, 6.0F, new CubeDeformation(-0.3F)),
                PartPose.offset(0.0F, 0.1696F, 1.3156F));

        cuerpo.addOrReplaceChild("cola", CubeListBuilder.create()
                .texOffs(32, 72).addBox(-3.09F, -2.3109F, -2.254F, 6.0F, 6.0F, 2.0F, new CubeDeformation(-0.25F))
                .texOffs(48, 72).addBox(-0.7236F, -2.2245F, -1.8704F, 3.0F, 6.0F, 3.0F, new CubeDeformation(-0.221F))
                .texOffs(60, 72).addBox(-2.6636F, -2.2245F, -1.8704F, 3.0F, 6.0F, 3.0F, new CubeDeformation(-0.22F)),
                PartPose.offset(-0.0049F, -0.4488F, 9.6115F));

        PartDefinition punta_cola = cuerpo.addOrReplaceChild("punta_cola", CubeListBuilder.create(), PartPose.offset(0.0F, -1.94F, 9.7F));

        punta_cola.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                .texOffs(84, 19).addBox(1.963F, 1.0F, -1.0F, -1.0F, -1.0F, 1.0F, new CubeDeformation(-1.0F)),
                PartPose.offsetAndRotation(-1.65F, 0.25F, 1.0F, -0.9163F, 0.0F, 0.0F));

        PartDefinition extra = cuerpo.addOrReplaceChild("extra", CubeListBuilder.create(), PartPose.offset(0.0F, 1.6F, 0.0F));

        extra.addOrReplaceChild("cuerpoextra_r1", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-1.8822F, -1.916F, -4.024F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.05F)),
                PartPose.offsetAndRotation(-0.1548F, -2.5825F, -2.3115F, -1.0908F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }
}
