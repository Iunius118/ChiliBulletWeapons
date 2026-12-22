package com.github.iunius118.chilibulletweapons;

import com.github.iunius118.chilibulletweapons.item.ModItems;
import com.github.iunius118.chilibulletweapons.platform.ForgeChiliBulletWeaponsConfig;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(Constants.MOD_ID)
public class ChiliBulletWeapons {
    public static BusGroup modBusGroup;

    public ChiliBulletWeapons(FMLJavaModLoadingContext context) {
        modBusGroup = context.getModBusGroup();
        // Use Forge to bootstrap the Common mod.
        //Constants.LOG.info("Hello Forge world!");
        CommonClass.init();

        // Register config handler
        context.registerConfig(ModConfig.Type.COMMON, ForgeChiliBulletWeaponsConfig.COMMON_SPEC,
                Constants.MOD_ID + ".toml");

        // Register mod event listeners
        FMLCommonSetupEvent.getBus(modBusGroup).addListener(this::onCommonSetup);

        // Register event listeners
        BuildCreativeModeTabContentsEvent.BUS.addListener(this::onCreativeModeTabBuildContents);

        if (FMLEnvironment.dist.isClient()) {
            // Init client
            ChiliBulletWeaponsClient.onInitializeClient(modBusGroup);
        }
    }

    private void onCommonSetup(final FMLCommonSetupEvent event) {
        // Register compostable items
        ComposterBlock.COMPOSTABLES.putAll(ModItems.COMPOSTABLES);
    }

    private void onCreativeModeTabBuildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(Constants.CreativeModeTabs.MAIN)) {
            // Add items to the main mod creative mode tab
            ModItems.getCreativeModeTabItems().forEach(i -> {
                if (i != null) event.accept(i);
            });
        }
    }
}
