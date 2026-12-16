package com.majruszsenchantments;

import com.majruszlibrary.annotation.Dist;
import com.majruszlibrary.annotation.OnlyIn;
import com.majruszlibrary.item.CustomEnchantment;
import com.majruszlibrary.item.ItemHelper;
import com.majruszlibrary.modhelper.ModHelper;
import com.majruszlibrary.registry.Custom;
import com.majruszlibrary.registry.RegistryGroup;
import com.majruszlibrary.registry.RegistryObject;
import com.majruszsenchantments.curses.*;
import com.majruszsenchantments.data.Config;
import com.majruszsenchantments.enchantments.*;
import com.majruszsenchantments.particles.DodgeParticle;
import com.majruszsenchantments.particles.SmelterParticle;
import com.majruszsenchantments.particles.TelekinesisParticle;
import com.majruszsenchantments.particles.TelekinesisParticleType;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class MajruszsEnchantments {
    public static final String MOD_ID = "majruszsenchantments";
    public static final ModHelper HELPER = ModHelper.create( MOD_ID );

    // Configs
    static {
        HELPER.config( Config.class ).autoSync().create();
    }

    // Registry Groups
    public static final RegistryGroup< ParticleType< ? > > PARTICLES = HELPER.create( BuiltInRegistries.PARTICLE_TYPE );

    // Enchantments list
    private static final List< CustomEnchantment > ALL_ENCHANTMENTS = new ArrayList<>();

    private static CustomEnchantment register( String name, Function< ResourceLocation, CustomEnchantment > factory ) {
        CustomEnchantment enchantment = factory.apply( HELPER.getLocation( name ) );
        ALL_ENCHANTMENTS.add( enchantment );
        return enchantment;
    }

    public static List< CustomEnchantment > getAllEnchantments() {
        return Collections.unmodifiableList( ALL_ENCHANTMENTS );
    }

    // Enchantments
    public static final CustomEnchantment DEATH_WISH = register( "death_wish", DeathWishEnchantment::create );
    public static final CustomEnchantment DODGE = register( "dodge", DodgeEnchantment::create );
    public static final CustomEnchantment ENLIGHTENMENT = register( "enlightenment", EnlightenmentEnchantment::create );
    public static final CustomEnchantment FISHING_FANATIC = register( "fishing_fanatic", FishingFanaticEnchantment::create );
    public static final CustomEnchantment FUSE_CUTTER = register( "fuse_cutter", FuseCutterEnchantment::create );
    public static final CustomEnchantment GOLD_FUELLED = register( "gold_fuelled", GoldFuelledEnchantment::create );
    public static final CustomEnchantment HARVESTER = register( "harvester", HarvesterEnchantment::create );
    public static final CustomEnchantment HORSE_FROST_WALKER = register( "horse_frost_walker", HorseFrostWalkerEnchantment::create );
    public static final CustomEnchantment HORSE_PROTECTION = register( "horse_protection", HorseProtectionEnchantment::create );
    public static final CustomEnchantment HORSE_SWIFTNESS = register( "horse_swiftness", HorseSwiftnessEnchantment::create );
    public static final CustomEnchantment HUNTER = register( "hunter", HunterEnchantment::create );
    public static final CustomEnchantment IMMORTALITY = register( "immortality", ImmortalityEnchantment::create );
    public static final CustomEnchantment LEECH = register( "leech", LeechEnchantment::create );
    public static final CustomEnchantment MAGIC_PROTECTION = register( "magic_protection", MagicProtectionEnchantment::create );
    public static final CustomEnchantment MISANTHROPY = register( "misanthropy", MisanthropyEnchantment::create );
    public static final CustomEnchantment REPULSION = register( "repulsion", RepulsionEnchantment::create );
    public static final CustomEnchantment SIXTH_SENSE = register( "sixth_sense", SixthSenseEnchantment::create );
    public static final CustomEnchantment SMELTER = register( "smelter", SmelterEnchantment::create );
    public static final CustomEnchantment TELEKINESIS = register( "telekinesis", TelekinesisEnchantment::create );

    // Curses
    public static final CustomEnchantment BREAKING = register( "breaking_curse", BreakingCurse::create );
    public static final CustomEnchantment CORROSION = register( "corrosion_curse", CorrosionCurse::create );
    public static final CustomEnchantment FATIGUE = register( "fatigue_curse", FatigueCurse::create );
    public static final CustomEnchantment INCOMPATIBILITY = register( "incompatibility_curse", IncompatibilityCurse::create );
    public static final CustomEnchantment SLIPPERY = register( "slippery_curse", SlipperyCurse::create );

    // Enchantment Categories
    public static final Predicate< ItemStack > IS_BOW_OR_CROSSBOW = itemStack->ItemHelper.isRangedWeapon( itemStack.getItem() );
    public static final Predicate< ItemStack > IS_GOLDEN = itemStack->ItemHelper.isGoldenToolOrArmor( itemStack.getItem() );
    public static final Predicate< ItemStack > IS_HORSE_ARMOR = itemStack->itemStack.getItem() instanceof AnimalArmorItem armor && armor.getBodyType() == AnimalArmorItem.BodyType.EQUESTRIAN;
    public static final Predicate< ItemStack > IS_HOE = itemStack->itemStack.getItem() instanceof HoeItem;
    public static final Predicate< ItemStack > IS_MELEE_MINECRAFT = itemStack->itemStack.getItem() instanceof SwordItem || itemStack.getItem() instanceof AxeItem;
    public static final Predicate< ItemStack > IS_MELEE = itemStack->ItemHelper.isMeleeWeapon( itemStack.getItem() );
    public static final Predicate< ItemStack > IS_SHIELD = itemStack->ItemHelper.isShield( itemStack.getItem() );
    public static final Predicate< ItemStack > IS_TOOL = itemStack->ItemHelper.isAnyTool( itemStack.getItem() );

    // Particles
    public static final RegistryObject< SimpleParticleType > DODGE_PARTICLE = PARTICLES.create( "dodge", ()->new SimpleParticleType( true ) {} );
    public static final RegistryObject< SimpleParticleType > SMELTER_PARTICLE = PARTICLES.create( "smelter", ()->new SimpleParticleType( true ) {} );
    public static final RegistryObject< TelekinesisParticleType > TELEKINESIS_PARTICLE = PARTICLES.create( "telekinesis", TelekinesisParticleType::new );

    private MajruszsEnchantments() {}

    @OnlyIn( Dist.CLIENT )
    public static class Client {
        static {
            HELPER.create( Custom.Particles.class, particles->{
                particles.register( DODGE_PARTICLE.get(), DodgeParticle.Factory::new );
                particles.register( SMELTER_PARTICLE.get(), SmelterParticle.Factory::new );
                particles.register( TELEKINESIS_PARTICLE.get(), TelekinesisParticle.Factory::new );
            } );
        }
    }
}
