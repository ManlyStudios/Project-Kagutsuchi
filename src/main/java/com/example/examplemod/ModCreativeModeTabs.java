package com.example.examplemod;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(BuiltInRegistries.CREATIVE_MODE_TAB, ProjectKagutsuchi.MOD_ID);
    public static final Supplier<CreativeModeTab> TAB = CREATIVE_TABS.register(
            "tab",
            () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + ProjectKagutsuchi.MOD_ID + ".tab"))
            .icon(() -> new ItemStack(ModItems.GOLD_COIN.get()))
            .displayItems((parameters, output) -> {
                output.accept(ModItems.GOLD_COIN.get());
                output.accept(ModItems.STEEL_INGOT.get());
            })
            .build()
    );

    public static void register(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
    }
}
