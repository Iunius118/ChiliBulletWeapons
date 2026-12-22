package com.github.iunius118.chilibulletweapons;

import com.github.iunius118.chilibulletweapons.item.ModItems;
import com.github.iunius118.chilibulletweapons.mixin.CreativeModeTabAccessor;
import com.github.iunius118.chilibulletweapons.platform.FabricChiliBulletWeaponsConfig;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.Toml4jConfigSerializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.ComposterBlock;

public class ChiliBulletWeapons implements ModInitializer {

    @Override
    public void onInitialize() {
        // Register TOML type config
        AutoConfig.register(FabricChiliBulletWeaponsConfig.class, Toml4jConfigSerializer::new);

        // Use Fabric to bootstrap the Common mod.
        //Constants.LOG.info("Hello Fabric world!");
        CommonClass.init();
        initModCreativeModeTabs();

        // Register compostable items
        ComposterBlock.COMPOSTABLES.putAll(ModItems.COMPOSTABLES);
    }

    private void initModCreativeModeTabs() {
        CreativeModeTabEvents.modifyOutputEvent(Constants.CreativeModeTabs.MAIN).register(entries -> {
            // ** Only on Fabric, change the title to CBW **
            BuiltInRegistries.CREATIVE_MODE_TAB.getOptional(Constants.CreativeModeTabs.MAIN).ifPresent(tab ->
                    ((CreativeModeTabAccessor) tab)
                            .setDisplayName(Component.translatable(Constants.CreativeModeTabs.TITLE_CBW_MAIN)));

            // Add items to the main mod creative mode tab
            ModItems.getCreativeModeTabItems().forEach(i -> {
                if (i != null) entries.accept(i);
            });
        });
    }
}
