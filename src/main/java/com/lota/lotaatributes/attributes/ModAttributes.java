package com.lota.lotaatributes.attributes;

import com.lota.lotaatributes.LotaAttributesMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = LotaAttributesMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES = 
            DeferredRegister.create(ForgeRegistries.ATTRIBUTES, LotaAttributesMod.MOD_ID);

    public static final RegistryObject<Attribute> HEAVY_WEAPONS_DAMAGE = ATTRIBUTES.register(
            "heavy_weapons_damage",
            () -> createDamageAttribute("heavy_weapons_damage")
    );

    public static final RegistryObject<Attribute> BLADES_DAMAGE = ATTRIBUTES.register(
            "blades_damage",
            () -> createDamageAttribute("blades_damage")
    );

    public static final RegistryObject<Attribute> KATANAS_DAMAGE = ATTRIBUTES.register(
            "katanas_damage",
            () -> createDamageAttribute("katanas_damage")
    );

    public static final RegistryObject<Attribute> MAGICAL_ITEMS_DAMAGE = ATTRIBUTES.register(
            "magical_items_damage",
            () -> createDamageAttribute("magical_items_damage")
    );

    public static final RegistryObject<Attribute> THROWING_DAMAGE = ATTRIBUTES.register(
            "throwing_damage",
            () -> createDamageAttribute("throwing_damage")
    );

    public static final RegistryObject<Attribute> DUAL_KATANA_DAMAGE = ATTRIBUTES.register(
            "dual_katana_damage",
            () -> createDamageAttribute("dual_katana_damage")
    );

    /**
     * Stealth attribute - reduces monster aggression range.
     * Value represents percentage reduction (0-90%).
     */
    public static final RegistryObject<Attribute> STEALTH = create("stealth", 90d);

    /**
     * Evasion attribute - chance to dodge attacks.
     * Uses diminishing returns formula: evasionChance = (evasion * 0.05) / (1 + evasion * 0.05) * 0.8
     */
    public static final RegistryObject<Attribute> EVASION = create("evasion", 100d);

    private static Attribute createDamageAttribute(String name) {
        String descriptionId = "attribute.name.lotaatributes.%s".formatted(name);
        return new RangedAttribute(descriptionId, 0d, -100d, 1024d).setSyncable(true);
    }

    private static RegistryObject<Attribute> create(String name, double maxValue) {
        String descriptionId = "attribute.name.lotaatributes.%s".formatted(name);
        return ATTRIBUTES.register(
                name, () -> new RangedAttribute(descriptionId, 0d, 0d, maxValue).setSyncable(true));
    }

    @SubscribeEvent
    public static void attachAttributes(EntityAttributeModificationEvent event) {
        ATTRIBUTES.getEntries().stream()
                .map(RegistryObject::get)
                .forEach(attribute -> event.add(EntityType.PLAYER, attribute));
    }
}
