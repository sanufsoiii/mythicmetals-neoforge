package com.mythicmetals.armor;

import com.mythicmetals.misc.RegistryHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class MetallurgiumArmor extends HallowedArmor {

    public MetallurgiumArmor(ArmorItem.Type type, Properties settings) {
        this(MythicArmorMaterials.METALLURGIUM, type, settings);
    }

    public MetallurgiumArmor(ArmorMaterial material, ArmorItem.Type type, Properties settings) {
        super(material, type, settings);
    }

    @NotNull
    @Override
    public final ResourceLocation getArmorTexture(ItemStack stack, EquipmentSlot slot) {
        return RegistryHelper.id("textures/models/metallurgium_model.png");
    }
}
