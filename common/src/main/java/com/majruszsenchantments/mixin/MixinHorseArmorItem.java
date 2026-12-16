package com.majruszsenchantments.mixin;

import com.majruszsenchantments.data.Config;
import net.minecraft.world.item.AnimalArmorItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin( AnimalArmorItem.class )
public abstract class MixinHorseArmorItem extends MixinItem {
    @Override
    protected void getEnchantmentValue( CallbackInfoReturnable< Integer > callback ) {
        if( Config.IS_HORSE_ARMOR_ENCHANTABLE && ( ( AnimalArmorItem )( Object )this ).getBodyType() == AnimalArmorItem.BodyType.EQUESTRIAN ) {
            callback.setReturnValue( 1 );
        }
    }

    @Override
    protected void isEnchantable( ItemStack itemStack, CallbackInfoReturnable< Boolean > callback ) {
        if( ( ( AnimalArmorItem )( Object )this ).getBodyType() == AnimalArmorItem.BodyType.EQUESTRIAN ) {
            callback.setReturnValue( itemStack.getMaxStackSize() == 1 );
        }
    }
}
