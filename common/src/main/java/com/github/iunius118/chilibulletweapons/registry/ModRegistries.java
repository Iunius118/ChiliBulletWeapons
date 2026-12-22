package com.github.iunius118.chilibulletweapons.registry;

import com.github.iunius118.chilibulletweapons.Constants;
import com.github.iunius118.chilibulletweapons.advancements.ModCriteriaTriggers;
import com.github.iunius118.chilibulletweapons.component.ModDataComponents;
import com.github.iunius118.chilibulletweapons.entity.ModEntityTypes;
import com.github.iunius118.chilibulletweapons.item.ModItems;
import com.github.iunius118.chilibulletweapons.platform.Services;
import com.github.iunius118.chilibulletweapons.sounds.ModSoundEvents;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModRegistries {

    public static void registerGameObjects() {
        // Items
        Services.PLATFORM.createModObjectRegistry(BuiltInRegistries.ITEM, Constants.MOD_ID)
                .registerObjects(r -> {
                    // Plants
                    r.register(Constants.Items.BULLET_CHILI, () -> ModItems.BULLET_CHILI);
                    r.register(Constants.Items.BULLET_CHILI_SACK, () -> ModItems.BULLET_CHILI_SACK);
                    // Weapons
                    r.register(Constants.Items.CHILI_ARROW, () -> ModItems.CHILI_ARROW);
                    r.register(Constants.Items.CHILI_BULLET, () -> ModItems.CHILI_BULLET);
                    r.register(Constants.Items.GUN, () -> ModItems.GUN);
                    r.register(Constants.Items.MACHINE_GUN, () -> ModItems.MACHINE_GUN);
                    r.register(Constants.Items.UPGRADE_GUN_BAYONET, () -> ModItems.UPGRADE_GUN_BAYONET);
                    r.register(Constants.Items.UPGRADE_GUN_BARREL, () -> ModItems.UPGRADE_GUN_BARREL);
                    r.register(Constants.Items.UPGRADE_GUN_MECHANISM, () -> ModItems.UPGRADE_GUN_MECHANISM);
                });
        // Sound events
        Services.PLATFORM.createModObjectRegistry(BuiltInRegistries.SOUND_EVENT, Constants.MOD_ID)
                .registerObjects(r -> {
                    r.register(Constants.SoundEvents.GUN_SHOOT, () -> ModSoundEvents.GUN_SHOOT);
                    r.register(Constants.SoundEvents.GUN_ACTION_OPEN, () -> ModSoundEvents.GUN_ACTION_OPEN);
                    r.register(Constants.SoundEvents.GUN_ACTION_CLOSE, () -> ModSoundEvents.GUN_ACTION_CLOSE);
                    r.register(Constants.SoundEvents.GUN_UPGRADE, () -> ModSoundEvents.GUN_UPGRADE);
                });
        // Entity types
        Services.PLATFORM.createModObjectRegistry(BuiltInRegistries.ENTITY_TYPE, Constants.MOD_ID)
                .registerObjects(r -> {
                    r.register(Constants.EntityTypes.CHILI_ARROW, () -> ModEntityTypes.CHILI_ARROW);
                    r.register(Constants.EntityTypes.CHILI_BULLET, () -> ModEntityTypes.CHILI_BULLET);
                });
        // Data component types
        Services.PLATFORM.createModObjectRegistry(BuiltInRegistries.DATA_COMPONENT_TYPE, Constants.MOD_ID)
                .registerObjects(r -> {
                    r.register(Constants.DataComponentTypes.LOADING, () -> ModDataComponents.LOADING);
                    r.register(Constants.DataComponentTypes.GUN_CONTENTS, () -> ModDataComponents.GUN_CONTENTS);
                    r.register(Constants.DataComponentTypes.FIXED, () -> ModDataComponents.FIXED);
                    r.register(Constants.DataComponentTypes.DYED_GUN_COLORS, () -> ModDataComponents.DYED_GUN_COLORS);
                });
        // Trigger types
        Services.PLATFORM.createModObjectRegistry(BuiltInRegistries.TRIGGER_TYPES, Constants.MOD_ID)
                .registerObjects(r -> {
                    r.register(Constants.CriterionTriggers.EXPLODED_CHILI_ARROW,
                            () -> ModCriteriaTriggers.EXPLODED_CHILI_ARROW);
                    r.register(Constants.CriterionTriggers.SHOT_CHILI_BULLET_GUN,
                            () -> ModCriteriaTriggers.SHOT_CHILI_BULLET_GUN);
                    r.register(Constants.CriterionTriggers.UPGRADED_CHILI_BULLET_GUN,
                            () -> ModCriteriaTriggers.UPGRADED_CHILI_BULLET_GUN);
                    r.register(Constants.CriterionTriggers.KILLED_BY_CHILI_BULLET,
                            () -> ModCriteriaTriggers.KILLED_BY_CHILI_BULLET);
                });
    }

    private ModRegistries() {}
}
