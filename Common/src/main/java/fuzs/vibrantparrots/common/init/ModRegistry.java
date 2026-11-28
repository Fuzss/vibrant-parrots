package fuzs.vibrantparrots.common.init;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fuzs.puzzleslib.api.attachment.v4.DataAttachmentRegistry;
import fuzs.puzzleslib.api.attachment.v4.DataAttachmentType;
import fuzs.puzzleslib.api.block.v1.ColorCollection;
import fuzs.puzzleslib.api.init.v3.registry.RegistryManager;
import fuzs.puzzleslib.api.init.v3.tags.TagFactory;
import fuzs.puzzleslib.api.network.v3.PlayerSet;
import fuzs.puzzleslib.api.network.v4.codec.ExtraStreamCodecs;
import fuzs.vibrantparrots.common.VibrantParrots;
import fuzs.vibrantparrots.common.advancements.criterion.ParrotPredicate;
import fuzs.vibrantparrots.common.world.entity.animal.parrot.ParrotVariant;
import fuzs.vibrantparrots.common.world.entity.animal.parrot.VibrantParrot;
import fuzs.vibrantparrots.common.world.entity.projectile.throwableitemprojectile.ThrownParrotEgg;
import fuzs.vibrantparrots.common.world.item.ParrotCageItem;
import fuzs.vibrantparrots.common.world.item.ParrotEggItem;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.Parrot;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.EitherHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.Optional;
import java.util.OptionalInt;

public class ModRegistry {
    public static final ResourceKey<Registry<ParrotVariant>> PARROT_VARIANT_REGISTRY = ResourceKey.createRegistryKey(
            VibrantParrots.id("parrot_variant"));
    public static final RegistrySetBuilder REGISTRY_SET_BUILDER = new RegistrySetBuilder().add(PARROT_VARIANT_REGISTRY,
            ParrotVariants::bootstrap);

    static final RegistryManager REGISTRIES = RegistryManager.from(VibrantParrots.MOD_ID);
    public static final Holder.Reference<DataComponentType<Either<Parrot.Variant, EitherHolder<ParrotVariant>>>> PARROT_VARIANT_DATA_COMPONENT_TYPE = REGISTRIES.registerDataComponentType(
            "parrot/variant",
            (DataComponentType.Builder<Either<Parrot.Variant, EitherHolder<ParrotVariant>>> builder) -> {
                return builder.persistent(Codec.either(Parrot.Variant.CODEC,
                                EitherHolder.codec(PARROT_VARIANT_REGISTRY, ParrotVariant.CODEC)))
                        .networkSynchronized(ByteBufCodecs.either(ExtraStreamCodecs.fromEnum(Parrot.Variant::values),
                                EitherHolder.streamCodec(PARROT_VARIANT_REGISTRY, ParrotVariant.STREAM_CODEC)));
            });
    /**
     * @see DataComponents#ENTITY_DATA
     */
    public static final Holder.Reference<DataComponentType<EntityType<?>>> ENTITY_TYPE_DATA_COMPONENT_TYPE = REGISTRIES.registerDataComponentType(
            "entity_type",
            (DataComponentType.Builder<EntityType<?>> builder) -> {
                return builder.persistent(BuiltInRegistries.ENTITY_TYPE.byNameCodec());
            });
    public static final Holder.Reference<EntityDataSerializer<Holder<ParrotVariant>>> PARROT_VARIANT_ENTITY_DATA_SERIALIZER = REGISTRIES.registerEntityDataSerializer(
            "parrot/variant",
            () -> {
                return EntityDataSerializer.forValueType(ParrotVariant.STREAM_CODEC);
            });
    /**
     * @see EntityType#PARROT
     */
    public static final Holder.Reference<EntityType<VibrantParrot>> PARROT_ENTITY_TYPE = REGISTRIES.registerEntityType(
            "parrot",
            () -> {
                return EntityType.Builder.of(VibrantParrot::new, MobCategory.CREATURE)
                        .sized(0.5F, 0.9F)
                        .eyeHeight(0.54F)
                        .passengerAttachments(0.4625F)
                        .clientTrackingRange(8);
            });
    /**
     * @see EntityType#EGG
     */
    public static final Holder.Reference<EntityType<ThrownParrotEgg>> PARROT_EGG_ENTITY_TYPE = REGISTRIES.registerEntityType(
            "parrot_egg",
            () -> {
                return EntityType.Builder.<ThrownParrotEgg>of(ThrownParrotEgg::new, MobCategory.MISC)
                        .sized(0.25F, 0.25F)
                        .clientTrackingRange(4)
                        .updateInterval(10);
            });
    public static final Holder.Reference<Item> BIRD_CAGE_ITEM = REGISTRIES.registerSimpleItem("bird_cage",
            () -> new Item.Properties().stacksTo(16));
    public static final Holder.Reference<Item> PARROT_CAGE_ITEM = REGISTRIES.whenOnFabricLike()
            .registerItem("parrot_cage", ParrotCageItem::new, ModRegistry::parrotCageProperties);
    public static final ColorCollection<Holder.Reference<Item>> PARROT_EGG_ITEM = ColorCollection.zipMap(ColorCollection.prefixWithColor(
                    ColorCollection.create("parrot_egg")),
            ParrotVariants.VARIANTS,
            (String name, Either<Parrot.Variant, EitherHolder<ParrotVariant>> variant) -> {
                return REGISTRIES.registerItem(name,
                        ParrotEggItem::new,
                        () -> new Item.Properties().stacksTo(16)
                                .component(PARROT_VARIANT_DATA_COMPONENT_TYPE.value(), variant));
            });
    public static final Holder.Reference<MapCodec<ParrotPredicate>> PARROT_ENTITY_SUB_PREDICATE_TYPE = REGISTRIES.register(
            Registries.ENTITY_SUB_PREDICATE_TYPE,
            "parrot",
            () -> ParrotPredicate.CODEC);
    public static final Holder.Reference<CreativeModeTab> CREATIVE_MODE_TAB = REGISTRIES.registerCreativeModeTab(
            PARROT_CAGE_ITEM);
    public static final ResourceKey<LootTable> PARROT_LAY_LOOT_TABLE = REGISTRIES.registerLootTable(
            "gameplay/parrot_lay");

    static final TagFactory TAGS = TagFactory.make(VibrantParrots.MOD_ID);
    public static final TagKey<Item> PARROT_EGGS_ITEM_TAG = TAGS.registerItemTag("parrot_eggs");
    public static final TagKey<EntityType<?>> PARROTS_ENTITY_TAG = TAGS.registerEntityTypeTag("parrots");
    public static final TagKey<DamageType> DISMOUNTS_PARROTS_DAMAGE_TYPE_TAG = TAGS.registerDamageTypeTag(
            "dismounts_parrots");

    public static final DataAttachmentType<Entity, Optional<Holder<ParrotVariant>>> LEFT_SHOULDER_PARROT_ATTACHMENT_TYPE = DataAttachmentRegistry.<Optional<Holder<ParrotVariant>>>entityBuilder()
            .defaultValue(EntityType.PLAYER, Optional.empty())
            .networkSynchronized(ParrotVariant.STREAM_CODEC.apply(ByteBufCodecs::optional), PlayerSet::nearEntity)
            .build(VibrantParrots.id("left_shoulder_parrot"));
    public static final DataAttachmentType<Entity, Optional<Holder<ParrotVariant>>> RIGHT_SHOULDER_PARROT_ATTACHMENT_TYPE = DataAttachmentRegistry.<Optional<Holder<ParrotVariant>>>entityBuilder()
            .defaultValue(EntityType.PLAYER, Optional.empty())
            .networkSynchronized(ParrotVariant.STREAM_CODEC.apply(ByteBufCodecs::optional), PlayerSet::nearEntity)
            .build(VibrantParrots.id("right_shoulder_parrot"));
    public static final DataAttachmentType<Entity, OptionalInt> EGG_TIME_ATTACHMENT_TYPE = DataAttachmentRegistry.<OptionalInt>entityBuilder()
            .defaultValue(Parrot.class, OptionalInt.empty())
            .persistent(ExtraCodecs.optionalEmptyMap(ExtraCodecs.NON_NEGATIVE_INT)
                    .xmap((Optional<Integer> optional) -> {
                        return optional.map(OptionalInt::of).orElseGet(OptionalInt::empty);
                    }, (OptionalInt optional) -> {
                        return optional.isPresent() ? Optional.of(optional.getAsInt()) : Optional.empty();
                    }))
            .build(VibrantParrots.id("egg_time"));
    public static final DataAttachmentType<Entity, Boolean> FRESHLY_SPAWNED_ATTACHMENT_TYPE = DataAttachmentRegistry.<Boolean>entityBuilder()
            .persistent(Codec.BOOL)
            .build(VibrantParrots.id("freshly_spawned"));

    public static void bootstrap() {
        // NO-OP
    }

    public static Item.Properties parrotCageProperties() {
        return new Item.Properties().stacksTo(1).component(DataComponents.BUCKET_ENTITY_DATA, CustomData.EMPTY);
    }
}
