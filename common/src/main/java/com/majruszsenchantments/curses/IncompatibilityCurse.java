package com.majruszsenchantments.curses;

import com.majruszlibrary.annotation.AutoInstance;
import com.majruszlibrary.item.CustomEnchantment;
import com.majruszlibrary.item.EquipmentSlots;
import com.majruszsenchantments.MajruszsEnchantments;
import com.majruszsenchantments.common.Handler;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

@AutoInstance
public class IncompatibilityCurse extends Handler {
    public static CustomEnchantment create( ResourceLocation id ) {
        return new CustomEnchantment( id )
                .category( ItemStack::isDamageableItem )
                .slots( EquipmentSlots.ALL )
                .curse()
                .minLevelCost( level->10 )
                .maxLevelCost( level->50 )
                .compatibility( enchantment->false );
    }

    public IncompatibilityCurse() {
        super( MajruszsEnchantments.INCOMPATIBILITY, IncompatibilityCurse.class, true );
    }
}
