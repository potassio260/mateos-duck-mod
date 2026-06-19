package net.mateo.duckmod.sound;

import net.mateo.duckmod.DuckMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSounds {

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, DuckMod.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> FEMALE_QUACK_1 =
            registerSoundEvent("female_quack_1");
    public static final DeferredHolder<SoundEvent, SoundEvent> FEMALE_QUACK_2 =
            registerSoundEvent("female_quack_2");

    public static final DeferredHolder<SoundEvent, SoundEvent> MALE_QUACK_1 =
            registerSoundEvent("male_quack_1");
    public static final DeferredHolder<SoundEvent, SoundEvent> MALE_QUACK_2 =
            registerSoundEvent("male_quack_2");
    public static final DeferredHolder<SoundEvent, SoundEvent> MALE_QUACK_3 =
            registerSoundEvent("male_quack_3");

    public static final DeferredHolder<SoundEvent, SoundEvent> DUCK_HISS =
            registerSoundEvent("duck_hiss");

    public static final DeferredHolder<SoundEvent, SoundEvent> DUCK_EATING =
            registerSoundEvent("duck_eating");

    public static final DeferredHolder<SoundEvent, SoundEvent> HIT_FEMALE_DUCK =
            registerSoundEvent("hit_female_duck");
    public static final DeferredHolder<SoundEvent, SoundEvent> HIT_MALE_DUCK =
            registerSoundEvent("hit_male_duck");

    public static final DeferredHolder<SoundEvent, SoundEvent> DEATH_FEMALE_DUCK_1 =
            registerSoundEvent("death_female_duck_1");
    public static final DeferredHolder<SoundEvent, SoundEvent> DEATH_FEMALE_DUCK_2 =
            registerSoundEvent("death_female_duck_2");
    public static final DeferredHolder<SoundEvent, SoundEvent> DEATH_MALE_DUCK_1 =
            registerSoundEvent("death_male_duck_1");
    public static final DeferredHolder<SoundEvent, SoundEvent> DEATH_MALE_DUCK_2 =
            registerSoundEvent("death_male_duck_2");
    public static final DeferredHolder<SoundEvent, SoundEvent> RARE_DEATH_SOUND =
            registerSoundEvent("rare_deathsound");

    private static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvent(String name) {
        return SOUND_EVENTS.register(name, () ->
                SoundEvent.createVariableRangeEvent(
                        ResourceLocation.fromNamespaceAndPath(DuckMod.MOD_ID, name)
                )
        );
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
