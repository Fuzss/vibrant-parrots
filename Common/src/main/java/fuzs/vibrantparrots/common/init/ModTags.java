package fuzs.vibrantparrots.common.init;

import fuzs.vibrantparrots.common.VibrantParrots;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> PARROT_EGGS_ITEM_TAG = register("parrot_eggs");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, VibrantParrots.id(name));
        }
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> PARROT_ENTITY_TAG = register("parrot");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, VibrantParrots.id(name));
        }
    }

    public static class DamageTypes {
        public static final TagKey<DamageType> DISMOUNTS_PARROTS_DAMAGE_TYPE_TAG = register("dismounts_parrots");

        private static TagKey<DamageType> register(String name) {
            return TagKey.create(Registries.DAMAGE_TYPE, VibrantParrots.id(name));
        }
    }
}
