package com.mythicmetals.armor;

import com.mythicmetals.misc.RegistryHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class BanglumArmor extends HallowedArmor {

    public BanglumArmor(ArmorItem.Type type, Properties settings) {
        this(MythicArmorMaterials.LEGENDARY_BANGLUM, type, settings);
    }

    public BanglumArmor(ArmorMaterial material, ArmorItem.Type type, Properties settings) {
        super(material, type, settings);
    }

    @NotNull
    @Override
    public ResourceLocation getArmorTexture(ItemStack stack, EquipmentSlot slot) {
        return RegistryHelper.id("textures/models/banglum_model.png");
    }
}
