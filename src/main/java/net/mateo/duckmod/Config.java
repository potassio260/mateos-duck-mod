package net.mateo.duckmod;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@net.neoforged.fml.common.EventBusSubscriber(modid = DuckMod.MOD_ID, bus = net.neoforged.fml.common.EventBusSubscriber.Bus.MOD)
public class Config {

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.IntValue MIN_HATCH_TIME_CFG = BUILDER
            .comment("Minimum ticks before a duck egg hatches (default: 6000 = 5 minutes)")
            .defineInRange("minHatchTimeTicks", 6000, 1, Integer.MAX_VALUE);

    private static final ModConfigSpec.IntValue MAX_HATCH_TIME_CFG = BUILDER
            .comment("Maximum ticks before a duck egg hatches (default: 9600 = 8 minutes)")
            .defineInRange("maxHatchTimeTicks", 9600, 1, Integer.MAX_VALUE);

    private static final ModConfigSpec.IntValue MAX_HEAT_CFG = BUILDER
            .comment("Maximum heat value a nest can reach (default: 100)")
            .defineInRange("nestMaxHeat", 100, 1, Integer.MAX_VALUE);

    private static final ModConfigSpec.IntValue INITIAL_HEAT_CFG = BUILDER
            .comment("Heat value a nest starts with when eggs are first laid (default: 50)")
            .defineInRange("nestInitialHeat", 50, 0, Integer.MAX_VALUE);

    private static final ModConfigSpec.DoubleValue NEST_DEFENSE_RANGE_CFG = BUILDER
            .comment("Radius in blocks within which a mother duck will hiss at / attack players (default: 3.0)")
            .defineInRange("nestDefenseRange", 3.0, 0.0, 64.0);

    private static final ModConfigSpec.BooleanValue DUCKS_SPAWN_NATURALLY_CFG = BUILDER
            .comment("Whether ducks spawn naturally in the world")
            .define("ducksSpawnNaturally", true);

    private static final ModConfigSpec.BooleanValue GEESE_SPAWN_NATURALLY_CFG = BUILDER
            .comment("Whether geese spawn naturally in the world")
            .define("geeseSpawnNaturally", true);

    static final ModConfigSpec SPEC = BUILDER.build();

    public static int minHatchTimeTicks;
    public static int maxHatchTimeTicks;
    public static int nestMaxHeat;
    public static int nestInitialHeat;
    public static double nestDefenseRange;
    public static boolean ducksSpawnNaturally;
    public static boolean geeseSpawnNaturally;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        minHatchTimeTicks    = MIN_HATCH_TIME_CFG.get();
        maxHatchTimeTicks    = MAX_HATCH_TIME_CFG.get();
        nestMaxHeat          = MAX_HEAT_CFG.get();
        nestInitialHeat      = INITIAL_HEAT_CFG.get();
        nestDefenseRange     = NEST_DEFENSE_RANGE_CFG.get();
        ducksSpawnNaturally  = DUCKS_SPAWN_NATURALLY_CFG.get();
        geeseSpawnNaturally  = GEESE_SPAWN_NATURALLY_CFG.get();
    }
}
