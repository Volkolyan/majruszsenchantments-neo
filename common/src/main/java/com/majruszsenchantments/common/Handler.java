package com.majruszsenchantments.common;

import com.majruszlibrary.data.Reader;
import com.majruszlibrary.data.SerializableObject;
import com.majruszlibrary.data.Serializables;
import com.majruszlibrary.item.CustomEnchantment;
import com.majruszsenchantments.data.Config;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;

public class Handler {
    protected final CustomEnchantment enchantment;
    protected final ResourceKey< Enchantment > key;
    protected final SerializableObject< ? > config;
    protected boolean isEnabled = true;

    public Handler( CustomEnchantment enchantment, Class< ? extends Handler > clazz, boolean isCurse ) {
        this.enchantment = enchantment;
        this.key = enchantment.getKey();
        this.config = Serializables.getStatic( clazz );
        this.config.define( "is_enabled", Reader.bool(), s->this.isEnabled, ( s, v )->{
            this.isEnabled = v;
            this.enchantment.setEnabled( this.isEnabled );
        } );

        Class< ? > parent = isCurse ? Config.Curses.class : Config.Enchantments.class;
        Serializables.getStatic( parent )
                .define( enchantment.getKey().location().getPath(), clazz );
    }
}
