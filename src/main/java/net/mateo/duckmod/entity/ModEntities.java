package net.mateo.duckmod.entity;

import net.mateo.duckmod.DuckMod;
import net.mateo.duckmod.block.ModBlocks;
import net.mateo.duckmod.entity.custom.DuckEggProjectileEntity;
import net.mateo.duckmod.entity.custom.DuckEntity;
import net.mateo.duckmod.entity.custom.GooseEntity;
import net.mateo.duckmod.entity.custom.NestBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, DuckMod.MOD_ID);

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, DuckMod.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<DuckEntity>> DUCK =
            ENTITY_TYPES.register("duck",
                    () -> EntityType.Builder.<DuckEntity>of(DuckEntity::new, MobCategory.CREATURE)
                            .sized(1.00F, 1.00F)
                            .build("duck"));

    public static final DeferredHolder<EntityType<?>, EntityType<GooseEntity>> GOOSE =
            ENTITY_TYPES.register("goose",
                    () -> EntityType.Builder.<GooseEntity>of(GooseEntity::new, MobCategory.CREATURE)
                            .sized(5.00F, 5.00F)
                            .build("goose"));

    public static final DeferredHolder<EntityType<?>, EntityType<DuckEggProjectileEntity>> DUCK_EGG_PROJECTILE =
            ENTITY_TYPES.register("duck_egg_projectile",
                    () -> EntityType.Builder.<DuckEggProjectileEntity>of(DuckEggProjectileEntity::new, MobCategory.MISC)
                            .sized(0.25F, 0.25F)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .build("duck_egg_projectile"));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NestBlockEntity>> NEST_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("nest_block_entity", () ->
                    BlockEntityType.Builder.of(NestBlockEntity::new,
                            ModBlocks.NEST_BLOCK.get()).build(null));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
        BLOCK_ENTITY_TYPES.register(eventBus);
    }
}
