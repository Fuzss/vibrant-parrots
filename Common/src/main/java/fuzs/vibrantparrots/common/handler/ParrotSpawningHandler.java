package fuzs.vibrantparrots.common.handler;

import fuzs.vibrantparrots.common.VibrantParrots;
import fuzs.vibrantparrots.common.config.ServerConfig;
import fuzs.vibrantparrots.common.init.ModRegistry;
import fuzs.vibrantparrots.common.world.entity.animal.parrot.VibrantParrot;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Parrot;
import org.jetbrains.annotations.Nullable;

public class ParrotSpawningHandler {
    private static final int VANILLA_PARROT_VARIANTS = Parrot.Variant.values().length;

    public static void onEntityLoad(Entity entity, ServerLevel serverLevel, boolean isLoadedFromDisk, @Nullable MobSpawnType spawnReason) {
        if (!(entity instanceof Parrot parrot) || !ModRegistry.FRESHLY_SPAWNED_ATTACHMENT_TYPE.getOrDefault(entity,
                Boolean.FALSE)) {
            return;
        }

        ModRegistry.FRESHLY_SPAWNED_ATTACHMENT_TYPE.remove(entity);
        if (!isLoadedFromDisk && isValidForParrotConversion(entity, serverLevel, spawnReason)) {
            VibrantParrot converted = parrot.convertTo(ModRegistry.PARROT_ENTITY_TYPE.value(), false);
            if (converted != null) {
                DifficultyInstance difficulty = serverLevel.getCurrentDifficultyAt(parrot.blockPosition());
                converted.finalizeSpawn(serverLevel, difficulty, spawnReason, null);
            }
        }
    }

    private static boolean isValidForParrotConversion(Entity entity, ServerLevel serverLevel, @Nullable MobSpawnType spawnReason) {
        if (entity.getType() != EntityType.PARROT) {
            return false;
        }

        // Tamed or named parrots are a player's pet; make sure to never convert them.
        if (entity instanceof TamableAnimal tamableAnimal && tamableAnimal.isTame() || entity.hasCustomName()) {
            return false;
        }

        if (spawnReason == null || !VibrantParrots.CONFIG.get(ServerConfig.class).volatileSpawnReasons.contains(
                spawnReason)) {
            return false;
        }

        return getSpawnAsCustomEntityOdds(serverLevel);
    }

    public static boolean getSpawnAsCustomEntityOdds(ServerLevel serverLevel) {
        int parrotVariants = serverLevel.registryAccess().registryOrThrow(ModRegistry.PARROT_VARIANT_REGISTRY).size();
        return serverLevel.getRandom().nextFloat() < parrotVariants / (float) (parrotVariants
                + VANILLA_PARROT_VARIANTS);
    }
}
