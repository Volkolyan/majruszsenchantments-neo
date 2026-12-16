package com.majruszsenchantments.enchantments;

import com.majruszlibrary.annotation.AutoInstance;
import com.majruszlibrary.item.CustomEnchantment;
import com.majruszlibrary.item.EquipmentSlots;
import com.majruszsenchantments.MajruszsEnchantments;
import com.majruszsenchantments.common.Handler;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.enchantment.Enchantments;

import java.util.Set;

@AutoInstance
public class MagicProtectionEnchantment extends Handler {
    public static CustomEnchantment create( ResourceLocation id ) {
        return new CustomEnchantment( id )
                .category( itemStack->itemStack.getItem() instanceof ArmorItem )
                .slots( EquipmentSlots.ARMOR )
                .maxLevel( 4 )
                .minLevelCost( level->level * 11 - 10 )
                .maxLevelCost( level->level * 11 + 1 )
                .compatibility( enchantment->!Set.of(
                        Enchantments.PROTECTION,
                        Enchantments.FIRE_PROTECTION,
                        Enchantments.BLAST_PROTECTION,
                        Enchantments.PROJECTILE_PROTECTION
                ).contains( enchantment ) );
    }

    public MagicProtectionEnchantment() {
        super( MajruszsEnchantments.MAGIC_PROTECTION, MagicProtectionEnchantment.class, false );
    }
}
