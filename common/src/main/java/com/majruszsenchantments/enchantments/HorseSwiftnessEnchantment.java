package com.majruszsenchantments.enchantments;

import com.majruszlibrary.annotation.AutoInstance;
import com.majruszlibrary.data.Reader;
import com.majruszlibrary.entity.AttributeHandler;
import com.majruszlibrary.events.OnItemEquipped;
import com.majruszlibrary.events.base.Condition;
import com.majruszlibrary.item.CustomEnchantment;
import com.majruszlibrary.item.EnchantmentHelper;
import com.majruszlibrary.item.EquipmentSlots;
import com.majruszlibrary.math.Range;
import com.majruszsenchantments.MajruszsEnchantments;
import com.majruszsenchantments.common.Handler;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;

@AutoInstance
public class HorseSwiftnessEnchantment extends Handler {
    final AttributeHandler attribute;
    float multiplier = 0.125f;

    public static CustomEnchantment create( ResourceLocation id ) {
        return new CustomEnchantment( id )
                .category( MajruszsEnchantments.IS_HORSE_ARMOR )
                .slots( EquipmentSlots.ARMOR )
                .maxLevel( 4 )
                .minLevelCost( level->level * 6 )
                .maxLevelCost( level->level * 6 + 15 );
    }

    public HorseSwiftnessEnchantment() {
        super( MajruszsEnchantments.HORSE_SWIFTNESS, HorseSwiftnessEnchantment.class, false );

        this.attribute = new AttributeHandler( "%s_speed".formatted( this.key.location().getPath() ), ()->Attributes.MOVEMENT_SPEED, AttributeModifier.Operation.ADD_MULTIPLIED_BASE );

        OnItemEquipped.listen( this::updateSpeed )
                .addCondition( Condition.isLogicalServer() )
                .addCondition( data->data.entity instanceof Animal );

        this.config.define( "speed_multiplier_per_level", Reader.number(), s->this.multiplier, ( s, v )->this.multiplier = Range.of( 0.0f, 10.0f ).clamp( v ) );
    }

    private void updateSpeed( OnItemEquipped data ) {
        this.attribute.setValue( this.multiplier * EnchantmentHelper.getLevelSum( this.key, data.entity ) ).apply( data.entity );
    }
}
