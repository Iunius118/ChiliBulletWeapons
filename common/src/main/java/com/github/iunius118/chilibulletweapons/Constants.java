package com.github.iunius118.chilibulletweapons;

import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Constants {
    public static final String MOD_ID = "chilibulletweapons";
    public static final String MOD_NAME = "Chili Bullet Weapons";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

    public static class Blocks {
        // CBW Chili Peppers And Foods
        public static final ResourceKey<Block> CHILI_PEPPER = createKey("chili_pepper");

        private static ResourceKey<Block> createKey(String path) {
            return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, path));
        }
    }

    public static class Items {
        // CBW Chili Peppers And Foods
        public static final ResourceKey<Item> CHILI_SEEDS = createKey("chili_seeds");
        public static final ResourceKey<Item> CURVED_GREEN_CHILI = createKey("curved_green_chili");
        public static final ResourceKey<Item> CURVED_CHILI = createKey("curved_chili");
        public static final ResourceKey<Item> FERROCAPSICUMIUM_INGOT = createKey("ferrocapsicumium_ingot");
        public static final ResourceKey<Item> FERROCAPSICUMIUM_BLOCK = createKey("ferrocapsicumium_block");

        // Plants
        public static final ResourceKey<Item> BULLET_CHILI = createKey("bullet_chili");
        public static final ResourceKey<Item> BULLET_CHILI_SACK = createKey("bullet_chili_sack");

        // Weapons
        public static final ResourceKey<Item> CHILI_ARROW = createKey("chili_arrow");
        public static final ResourceKey<Item> CHILI_BULLET = createKey("chili_bullet");
        public static final ResourceKey<Item> GUN = createKey("gun");
        public static final ResourceKey<Item> MACHINE_GUN = createKey("machine_gun");
        public static final ResourceKey<Item> UPGRADE_GUN_BAYONET = createKey("upgrade_gun_bayonet");
        public static final ResourceKey<Item> UPGRADE_GUN_BARREL = createKey("upgrade_gun_barrel");
        public static final ResourceKey<Item> UPGRADE_GUN_MECHANISM = createKey("upgrade_gun_mechanism");

        // Creative tab icon
        public static final ResourceKey<Item> ICON_MAIN = createKey("icon_main");

        private static ResourceKey<Item> createKey(String path) {
            return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, path));
        }
    }

    public static class EntityTypes {
        public static final ResourceKey<EntityType<?>> CHILI_ARROW = createKey("chili_arrow");
        public static final ResourceKey<EntityType<?>> CHILI_BULLET = createKey("chili_bullet");

        private static ResourceKey<EntityType<?>> createKey(String path) {
            return ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, path));
        }
    }

    public static class SoundEvents {
        public static final ResourceKey<SoundEvent> GUN_SHOOT = createKey("item_gun_shoot");
        public static final ResourceKey<SoundEvent> GUN_ACTION_OPEN = createKey("item_gun_action_open");
        public static final ResourceKey<SoundEvent> GUN_ACTION_CLOSE = createKey("item_gun_action_close");
        public static final ResourceKey<SoundEvent> GUN_UPGRADE = createKey("item_gun_upgrade");

        private static ResourceKey<SoundEvent> createKey(String path) {
            return ResourceKey.create(Registries.SOUND_EVENT, Identifier.fromNamespaceAndPath(MOD_ID, path));
        }
    }

    public static class DataComponentTypes {
        public static final ResourceKey<DataComponentType<?>> LOADING = createKey("loading");
        public static final ResourceKey<DataComponentType<?>> GUN_CONTENTS = createKey("gun_contents");
        public static final ResourceKey<DataComponentType<?>> FIXED = createKey("fixed");
        public static final ResourceKey<DataComponentType<?>> DYED_GUN_COLORS = createKey("dyed_gun_colors");

        // Deprecated
        public static final ResourceKey<DataComponentType<?>> QUICK_LOADING = createKey("quick_loading");
        public static final ResourceKey<DataComponentType<?>> PIERCING = createKey("piercing");
        public static final ResourceKey<DataComponentType<?>> MULTISHOT = createKey("multishot");
        public static final ResourceKey<DataComponentType<?>> BAYONETED = createKey("bayoneted");

        private static ResourceKey<DataComponentType<?>> createKey(String path) {
            return ResourceKey.create(Registries.DATA_COMPONENT_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, path));
        }
    }

    public static class CriterionTriggers {
        public static final ResourceKey<CriterionTrigger<?>> EXPLODED_CHILI_ARROW =
                createKey("exploded_chili_arrow");
        public static final ResourceKey<CriterionTrigger<?>> SHOT_CHILI_BULLET_GUN =
                createKey("shot_chili_bullet_gun");
        public static final ResourceKey<CriterionTrigger<?>> UPGRADED_CHILI_BULLET_GUN =
                createKey("upgraded_chili_bullet_gun");
        public static final ResourceKey<CriterionTrigger<?>> KILLED_BY_CHILI_BULLET =
                createKey("killed_by_chili_bullet");

        private static ResourceKey<CriterionTrigger<?>> createKey(String path) {
            return ResourceKey.create(Registries.TRIGGER_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, path));
        }
    }

    public static class CreativeModeTabs {
        public static final ResourceKey<CreativeModeTab> MAIN = createKey("main");

        // Translation keys
        public static final String TITLE_CBW_MAIN = "itemGroup.%s.main".formatted(Constants.MOD_ID);

        private static ResourceKey<CreativeModeTab> createKey(String path) {
            return ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(MOD_ID, path));
        }
    }

    public static class ItemProperties {
        public static final Identifier PROPERTY_GUN = CommonClass.modLocation("gun");
    }

    public static class ItemTintSources {
        public static final Identifier DYED_GUN = CommonClass.modLocation("dyed_gun");
    }

    public static class ChiliBulletGun {
        // Data components
        public static final int MAX_QUICK_LOADING = 3;
        public static final int MAX_PIERCING  = 5;
        public static final int BASIC_PIERCING  = 3;
        // Capacity
        public static final int CAPACITY_BASIC = 1;
        public static final int CAPACITY_MULTISHOT = 4;
        // Reload duration
        public static final int RELOAD_BASIC = 14;
        public static final int RELOAD_MULTISHOT = 22;
        public static final int RELOAD_MACHINE_GUN = 2;
        public static final int RELOAD_PER_QUICK_CHARGE = 2;
        public static final int RELOAD_BAYONET_ADDITIONAL = 2;
        // Power
        public static final float POWER_BASIC = 3F;
        public static final float POWER_PIERCING = 4F;
        // Inaccuracy
        public static final float INACCURACY_BASIC = 1F;
        public static final float INACCURACY_PIERCING = 0.5F;
        public static final float INACCURACY_MULTISHOT_CORRECTION = 4F;
        // Bayonet specs
        public static final float BAYONET_ATTACK_DAMAGE = 5F;
        public static final float BAYONET_ATTACK_SPEED = -2.8F;
        // Enchantment
        public static final int ENCHANTMENT_VALUE = 15;
        // Description keys
        public static final String DESCRIPTION_PISTOL = "item.chilibulletweapons.gun.pistol";
        public static final String DESCRIPTION_RIFLE = "item.chilibulletweapons.gun.rifle";
        public static final String DESCRIPTION_VOLLEY_GUN = "item.chilibulletweapons.gun.volley_gun";
        public static final String DESCRIPTION_BAYONETED_PISTOL = "item.chilibulletweapons.gun.bayoneted.pistol";
        public static final String DESCRIPTION_BAYONETED_RIFLE = "item.chilibulletweapons.gun.bayoneted.rifle";
        public static final String DESCRIPTION_BAYONETED_VOLLEY_GUN =
                "item.chilibulletweapons.gun.bayoneted.volley_gun";
        // Item tooltip keys
        public static final String TOOLTIP_BARREL_INFO = "tooltip.chilibulletweapons.barrel_info";
        public static final String TOOLTIP_QUICK_LOAD = "tooltip.chilibulletweapons.quick_load";
    }

    public static class UpgradeGunPart {
        // Item tooltip keys
        public static final String TOOLTIP_UPGRADE_GUN_1 = "tooltip.chilibulletweapons.upgrade_gun_1";
        public static final String TOOLTIP_UPGRADE_GUN_2 = "tooltip.chilibulletweapons.upgrade_gun_2";
        public static final String TOOLTIP_UPGRADE_GUN_3 = "tooltip.chilibulletweapons.upgrade_gun_3";
    }

    public static class ChiliArrow {
        public static final double FUSE_SPEED = 0.8D;
        public static final float DEFAULT_DAMAGE_MULTIPLIER = 1.0F;
        public static final float MAX_DAMAGE_MULTIPLIER = 8.0F;
    }

    public static class ChiliBullet {
        public static final double DEFAULT_BASE_DAMAGE = 0.85D;
        public static final float GRAVITY = 0.03F;
        public static final byte LIFETIME = 40;
        public static final float CRIT_RATE = 0.1F;
        public static final double CRIT_DAMAGE_MULTIPLIER =
                ChiliBulletGun.POWER_PIERCING * ChiliBulletGun.POWER_PIERCING;
    }
}
