package com.britakee.powerarmor.client.model;

import com.britakee.powerarmor.FalloutPowerArmor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Builds the T-45 armor models: one shared baked model, split into a humanoid model per armor slot. */
public final class T45Models {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(FalloutPowerArmor.MOD_ID, "t45"), "main");

    private static final String MODEL_FILE = "/assets/" + FalloutPowerArmor.MOD_ID + "/models/armor/t45.bbmodel";
    private static final Map<EquipmentSlot, HumanoidModel<LivingEntity>> CACHE = new EnumMap<>(EquipmentSlot.class);

    private T45Models() {
    }

    public static LayerDefinition createLayer() {
        BbModel model = load();
        MeshDefinition mesh = new MeshDefinition();
        for (BbModel.Group group : model.roots()) {
            addGroup(mesh.getRoot(), group);
        }
        return LayerDefinition.create(mesh, model.textureWidth(), model.textureHeight());
    }

    /** The humanoid model that draws only the part of the T-45 belonging to this slot. */
    public static HumanoidModel<LivingEntity> forSlot(EquipmentSlot slot) {
        return CACHE.computeIfAbsent(slot, T45Models::bake);
    }

    /** Called when resources reload: the baked parts belong to the old model set. */
    public static void clearCache() {
        CACHE.clear();
    }

    private static HumanoidModel<LivingEntity> bake(EquipmentSlot slot) {
        ModelPart whole = Minecraft.getInstance().getEntityModels().bakeLayer(LAYER);
        return switch (slot) {
            case HEAD -> humanoid(whole.getChild("helm"), empty(), empty(), empty(), empty(), empty());
            case CHEST -> humanoid(empty(), whole.getChild("body"),
                    whole.getChild("RightArm"), whole.getChild("LeftArm"), empty(), empty());
            case LEGS -> humanoid(empty(), empty(), empty(), empty(),
                    whole.getChild("RightLeg"), whole.getChild("LeftLeg"));
            case FEET -> humanoid(empty(), empty(), empty(), empty(),
                    whole.getChild("RightBoot"), whole.getChild("LeftBoot"));
            default -> throw new IllegalArgumentException("Not an armor slot: " + slot);
        };
    }

    private static ModelPart empty() {
        return new ModelPart(List.of(), Map.of());
    }

    private static HumanoidModel<LivingEntity> humanoid(ModelPart head, ModelPart body, ModelPart rightArm,
                                                        ModelPart leftArm, ModelPart rightLeg, ModelPart leftLeg) {
        return new HumanoidModel<>(new ModelPart(List.of(), Map.of(
                "head", head, "hat", empty(), "body", body,
                "right_arm", rightArm, "left_arm", leftArm,
                "right_leg", rightLeg, "left_leg", leftLeg)));
    }

    private static void addGroup(PartDefinition parent, BbModel.Group group) {
        CubeListBuilder cubes = CubeListBuilder.create();
        for (BbModel.Cube cube : group.cubes()) {
            cubes.texOffs(cube.u(), cube.v())
                    .addBox(cube.x(), cube.y(), cube.z(), cube.width(), cube.height(), cube.depth());
        }
        PartDefinition part = parent.addOrReplaceChild(group.name(), cubes,
                PartPose.offsetAndRotation(group.x(), group.y(), group.z(), group.rotX(), group.rotY(), group.rotZ()));
        for (BbModel.Group child : group.children()) {
            addGroup(part, child);
        }
    }

    private static BbModel load() {
        try (InputStream stream = T45Models.class.getResourceAsStream(MODEL_FILE)) {
            if (stream == null) {
                throw new IllegalStateException("Missing model file " + MODEL_FILE);
            }
            try (Reader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
                return BbModel.parse(reader);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + MODEL_FILE, e);
        }
    }
}
