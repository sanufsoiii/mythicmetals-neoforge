package com.mythicmetals.armor;

import com.mythicmetals.misc.RegistryHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class HallowedArmor extends ArmorItem {

    public final ArmorItem.Type type;

    public HallowedArmor(ArmorItem.Type type, Properties settings) {
        this(MythicArmorMaterials.HALLOWED, type, settings);
    }

    public HallowedArmor(ArmorMaterial material, ArmorItem.Type slot, Properties settings) {
        super(RegistryHelper.getEntry(material), slot, settings);
        this.type = slot;
    }

    @NotNull
    public ResourceLocation getArmorTexture(ItemStack stack, EquipmentSlot slot) {
        return RegistryHelper.id("textures/models/hallowed_model.png");
    }

    // NeoForge: HumanoidArmorLayer asks the item for the armor texture (Fabric: passed to ArmorRenderer.renderPart).
    @Override
    public ResourceLocation getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, ArmorMaterial.Layer layer, boolean innerModel) {
        return getArmorTexture(stack, slot);
    }
}
