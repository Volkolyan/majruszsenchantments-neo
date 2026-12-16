package com.majruszsenchantments.enchantments;

import com.majruszlibrary.annotation.AutoInstance;
import com.majruszlibrary.data.Reader;
import com.majruszlibrary.events.OnExpOrbPickedUp;
import com.majruszlibrary.events.OnItemEquipped;
import com.majruszlibrary.item.CustomEnchantment;
import com.majruszlibrary.item.EnchantmentHelper;
import com.majruszlibrary.item.EquipmentSlots;
import com.majruszlibrary.math.Random;
import com.majruszlibrary.math.Range;
import com.majruszsenchantments.MajruszsEnchantments;
import com.majruszsenchantments.common.Handler;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ArmorItem;

@AutoInstance
public class EnlightenmentEnchantment extends Handler {
    float multiplier = 0.125f;

    public static CustomEnchantment create( ResourceLocation id ) {
        return new CustomEnchantment( id )
                .category( itemStack->itemStack.getItem() instanceof ArmorItem )
                .slots( EquipmentSlots.ARMOR )
                .maxLevel( 2 )
                .minLevelCost( level->level * 12 + 6 )
                .maxLevelCost( level->level * 12 + 26 );
    }

    public EnlightenmentEnchantment() {
        super( MajruszsEnchantments.ENLIGHTENMENT, EnlightenmentEnchantment.class, false );

        OnExpOrbPickedUp.listen( this::increaseExperience )
                .addCondition( data->EnchantmentHelper.has( this.key, data.player ) );

        OnItemEquipped.listen( this::giveAdvancement )
                .addCondition( data->data.entity instanceof ServerPlayer )
                .addCondition( data->EnchantmentHelper.getLevelSum( this.key, data.entity ) >= 8 );

        this.config.define( "experience_multiplier_per_level", Reader.number(), s->this.multiplier, ( s, v )->this.multiplier = Range.of( 0.0f, 10.0f ).clamp( v ) );
    }

    private void increaseExperience( OnExpOrbPickedUp data ) {
        data.experience += Random.round( EnchantmentHelper.getLevelSum( this.key, data.player ) * this.multiplier * data.original );
    }

    private void giveAdvancement( OnItemEquipped data ) {
        MajruszsEnchantments.HELPER.triggerAchievement( ( ServerPlayer )data.entity, "enlightenment_8" );
    }
}
