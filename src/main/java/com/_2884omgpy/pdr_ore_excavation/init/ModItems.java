package com._2884omgpy.pdr_ore_excavation.init;

import com._2884omgpy.pdr_ore_excavation.PDROreExcavation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModItems
{
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, PDROreExcavation.MOD_ID);

    public static final Supplier<Item> TITANIUM_DRILL = ITEMS.register("titanium_drill", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> DYEDREAM_ALLOY_DRILL = ITEMS.register("dyedream_alloy_drill", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> BLACK_METAL_DRILL = ITEMS.register("black_metal_drill", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> SHADOW_ALLOY_DRILL = ITEMS.register("shadow_alloy_drill", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> CONGEAL_WIND_IRON_DRILL = ITEMS.register("congeal_wind_iron_drill", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> FLUFFY_WIND_ALLOY_DRILL = ITEMS.register("fluffy_wind_alloy_drill", () -> new Item(new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }
}
