
package com.xanecraft.thehaunting;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSounds {

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, TheHaunting.MOD_ID);

    public static final Supplier<SoundEvent> DISTANT_FOOTSTEPS =
            SOUND_EVENTS.register(
                    "distant_footsteps",
                    () -> SoundEvent.createVariableRangeEvent(
                            Identifier.fromNamespaceAndPath(
                                    TheHaunting.MOD_ID,
                                    "distant_footsteps"
                            )
                    )
            );

    public static final Supplier<SoundEvent> KNOCKING =
            SOUND_EVENTS.register(
                    "knocking",
                    () -> SoundEvent.createVariableRangeEvent(
                            Identifier.fromNamespaceAndPath(
                                    TheHaunting.MOD_ID,
                                    "knocking"
                            )
                    )
            );

    public static final Supplier<SoundEvent> WHISPERS =
            SOUND_EVENTS.register(
                    "whispers",
                    () -> SoundEvent.createVariableRangeEvent(
                            Identifier.fromNamespaceAndPath(
                                    TheHaunting.MOD_ID,
                                    "whispers"
                            )
                    )
            );

    public static final Supplier<SoundEvent> DISTANT_SCREAM =
            SOUND_EVENTS.register(
                    "distant_scream",
                    () -> SoundEvent.createVariableRangeEvent(
                            Identifier.fromNamespaceAndPath(
                                    TheHaunting.MOD_ID,
                                    "distant_scream"
                            )
                    )
            );
}
