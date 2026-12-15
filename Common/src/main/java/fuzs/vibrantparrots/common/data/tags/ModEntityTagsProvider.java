package fuzs.vibrantparrots.common.data.tags;

import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import fuzs.vibrantparrots.common.init.ModRegistry;
import fuzs.vibrantparrots.common.init.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypeIds;

public class ModEntityTagsProvider extends AbstractTagsProvider<EntityType<?>> {

    public ModEntityTagsProvider(DataProviderContext context) {
        super(Registries.ENTITY_TYPE, context);
    }

    @Override
    public void addTags(HolderLookup.Provider registries) {
        this.tag(EntityTypeTags.FALL_DAMAGE_IMMUNE).add(ModRegistry.PARROT_ENTITY_TYPE);
        this.tag(EntityTypeTags.FOLLOWABLE_FRIENDLY_MOBS).add(ModRegistry.PARROT_ENTITY_TYPE);
        this.tag(ModTags.EntityTypes.PARROT_ENTITY_TAG).add(EntityTypeIds.PARROT).add(ModRegistry.PARROT_ENTITY_TYPE);
    }
}
