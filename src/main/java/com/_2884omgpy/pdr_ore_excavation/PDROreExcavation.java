package com._2884omgpy.pdr_ore_excavation;

import com._2884omgpy.pdr_ore_excavation.init.ModCreativeModeTabs;
import com._2884omgpy.pdr_ore_excavation.init.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(PDROreExcavation.MOD_ID)
public class PDROreExcavation
{
    public static final String MOD_ID = "pdr_ore_excavation";
    public PDROreExcavation(IEventBus modEventBus, ModContainer modContainer)
    {
        ModItems.register(modEventBus);             //物品注册
        ModCreativeModeTabs.register(modEventBus);  //创造模式物品栏注册
    }
}
