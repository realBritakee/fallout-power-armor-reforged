package com.britakee.powerarmor.item;

import com.britakee.powerarmor.FalloutPowerArmor;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * Armor materials of the mod. The numbers of T45 are placeholders (iron-like) until Step 3 sets the
 * real protection values, durability and repair item.
 */
public enum PowerArmorMaterial implements ArmorMaterial {
    // Protection order: helmet, chestplate, leggings, boots.
    T45("t45", 30, 3, 8, 6, 3, 9, 1.0f, 0.1f);

    private final String name;
    private final int durabilityMultiplier;
    private final int helmet;
    private final int chestplate;
    private final int leggings;
    private final int boots;
    private final int enchantability;
    private final float toughness;
    private final float knockbackResistance;

    PowerArmorMaterial(String name, int durabilityMultiplier, int helmet, int chestplate, int leggings, int boots,
                       int enchantability, float toughness, float knockbackResistance) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.helmet = helmet;
        this.chestplate = chestplate;
        this.leggings = leggings;
        this.boots = boots;
        this.enchantability = enchantability;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        int base = switch (type) {
            case HELMET -> 11;
            case CHESTPLATE -> 16;
            case LEGGINGS -> 15;
            case BOOTS -> 13;
        };
        return base * durabilityMultiplier;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return switch (type) {
            case HELMET -> helmet;
            case CHESTPLATE -> chestplate;
            case LEGGINGS -> leggings;
            case BOOTS -> boots;
        };
    }

    @Override
    public int getEnchantmentValue() {
        return enchantability;
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ARMOR_EQUIP_IRON;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.of(Items.IRON_INGOT);
    }

    @Override
    public String getName() {
        return FalloutPowerArmor.MOD_ID + ":" + name;
    }

    @Override
    public float getToughness() {
        return toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return knockbackResistance;
    }
}
