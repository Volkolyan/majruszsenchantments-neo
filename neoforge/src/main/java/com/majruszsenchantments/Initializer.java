package com.majruszsenchantments;

import com.majruszlibrary.modhelper.DataNeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod( MajruszsEnchantments.MOD_ID )
public class Initializer {
    public Initializer( IEventBus modEventBus ) {
        DataNeoForge.EVENT_BUSES.put( MajruszsEnchantments.MOD_ID, modEventBus );
        MajruszsEnchantments.HELPER.register();
    }
}
