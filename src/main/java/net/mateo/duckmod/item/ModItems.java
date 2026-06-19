package net.mateo.duckmod.item;

import net.mateo.duckmod.DuckMod;
import net.mateo.duckmod.entity.ModEntities;
import net.mateo.duckmod.item.custom.ThrowableEggItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, DuckMod.MOD_ID);

    public static final DeferredHolder<Item, Item> RAW_DUCK = ITEMS.register("raw_duck",
            () -> new Item(new Item.Properties().food(ModFoods.RAW_DUCK)));

    public static final DeferredHolder<Item, Item> COOKED_DUCK = ITEMS.register("cooked_duck",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_DUCK)));

    public static final DeferredHolder<Item, Item> DUCK_EGG = ITEMS.register("duck_egg",
            () -> new ThrowableEggItem(new Item.Properties()));

    public static final DeferredHolder<Item, Item> DUCK_SPAWN_EGG = ITEMS.register("duck_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.DUCK, 0x2B1A17, 0x074710, new Item.Properties()));

    public static final DeferredHolder<Item, Item> GOOSE_SPAWN_EGG = ITEMS.register("goose_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.GOOSE, 0xFFFFFF, 0xD3D3D3, new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
