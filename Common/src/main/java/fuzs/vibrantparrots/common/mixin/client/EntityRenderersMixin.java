package fuzs.vibrantparrots.common.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import fuzs.vibrantparrots.common.client.renderer.entity.VanillaParrotRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.HashMap;
import java.util.Map;

@Mixin(EntityRenderers.class)
abstract class EntityRenderersMixin {

    @ModifyReturnValue(method = "createEntityRenderers", at = @At("RETURN"))
    private static Map<EntityType<?>, EntityRenderer<?, ?>> createEntityRenderers(Map<EntityType<?>, EntityRenderer<?, ?>> renderers, EntityRendererProvider.Context context) {
        renderers = new HashMap<>(renderers);
        renderers.put(EntityTypes.PARROT, new VanillaParrotRenderer(context));
        return renderers;
    }
}
