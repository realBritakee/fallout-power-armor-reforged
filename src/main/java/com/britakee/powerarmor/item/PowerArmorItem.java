package com.britakee.powerarmor.item;

import com.britakee.powerarmor.FalloutPowerArmor;
import com.britakee.powerarmor.client.model.T45Models;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

/** An armor piece that is drawn with the mod's own model instead of the vanilla armor shape. */
public class PowerArmorItem extends ArmorItem {
    private final String armorTexture;

    /** @param armorTexture file name (without .png) in textures/models/armor */
    public PowerArmorItem(ArmorMaterial material, Type type, Properties properties, String armorTexture) {
        super(material, type, properties);
        this.armorTexture = armorTexture;
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String layer) {
        return FalloutPowerArmor.MOD_ID + ":textures/models/armor/" + armorTexture + ".png";
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack,
                                                          EquipmentSlot slot, HumanoidModel<?> original) {
                return T45Models.forSlot(slot);
            }
        });
    }
}
