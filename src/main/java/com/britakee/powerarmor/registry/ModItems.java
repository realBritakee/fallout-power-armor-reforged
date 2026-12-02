package com.britakee.powerarmor.registry;

import com.britakee.powerarmor.FalloutPowerArmor;
import com.britakee.powerarmor.item.PowerArmorItem;
import com.britakee.powerarmor.item.PowerArmorMaterial;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public final class ModItems {
    private static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FalloutPowerArmor.MOD_ID);

    public static final RegistryObject<Item> T45_HELMET = armor("t45_helmet", ArmorItem.Type.HELMET, "t45_helmet");
    public static final RegistryObject<Item> T45_CHESTPLATE = armor("t45_chestplate", ArmorItem.Type.CHESTPLATE, "t45_chestplate");
    public static final RegistryObject<Item> T45_LEGGINGS = armor("t45_leggings", ArmorItem.Type.LEGGINGS, "t45_legs_boots");
    public static final RegistryObject<Item> T45_BOOTS = armor("t45_boots", ArmorItem.Type.BOOTS, "t45_legs_boots");

    private ModItems() {
    }

    /** Every item of the mod, in the order the creative tab shows them. */
    public static List<RegistryObject<Item>> all() {
        return List.of(T45_HELMET, T45_CHESTPLATE, T45_LEGGINGS, T45_BOOTS);
    }

    public static void register(IEventBus modBus) {
        ITEMS.register(modBus);
    }

    private static RegistryObject<Item> armor(String id, ArmorItem.Type type, String texture) {
        return ITEMS.register(id, () -> new PowerArmorItem(PowerArmorMaterial.T45, type, new Item.Properties(), texture));
    }
}
