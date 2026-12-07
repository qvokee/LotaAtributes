package com.lota.lotaatributes.events;

import com.lota.lotaatributes.attributes.ModAttributes;
import com.lota.lotaatributes.data.WeaponCategories;
import com.lota.lotaatributes.data.WeaponType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class DamageEventHandler {
    @SubscribeEvent
    public void onLivingDamage(LivingDamageEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) {
            return;
        }

        var weapon = player.getMainHandItem();
        if (weapon.isEmpty()) {
            return;
        }

        WeaponType weaponType = WeaponCategories.getWeaponType(weapon);
        if (weaponType == WeaponType.NONE) {
            return;
        }

        AttributeInstance attributeInstance = switch (weaponType) {
            case HEAVY_WEAPONS -> player.getAttribute(ModAttributes.HEAVY_WEAPONS_DAMAGE.get());
            case BLADES -> player.getAttribute(ModAttributes.BLADES_DAMAGE.get());
            case KATANAS -> player.getAttribute(ModAttributes.KATANAS_DAMAGE.get());
            case MAGICAL_ITEMS -> player.getAttribute(ModAttributes.MAGICAL_ITEMS_DAMAGE.get());
            case THROWING -> player.getAttribute(ModAttributes.THROWING_DAMAGE.get());
            case NONE -> null;
        };

        if (attributeInstance == null) {
            return;
        }

        // Applying the bonus at the final damage stage keeps each attribute point equal to one visible point of damage.
        float newDamage = event.getAmount() + (float) attributeInstance.getValue();

        // Dual katana bonus stacks on top of the katana category so it can be balanced separately.
        if (WeaponCategories.isDualKatana(weapon)) {
            AttributeInstance dualKatanaAttribute = player.getAttribute(ModAttributes.DUAL_KATANA_DAMAGE.get());
            if (dualKatanaAttribute != null) {
                newDamage += (float) dualKatanaAttribute.getValue();
            }
        }

        if (newDamage < 0) {
            newDamage = 0;
        }

        event.setAmount(newDamage);
    }
}
