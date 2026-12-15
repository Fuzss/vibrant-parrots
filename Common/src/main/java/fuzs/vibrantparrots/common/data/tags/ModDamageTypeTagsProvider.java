package fuzs.vibrantparrots.common.data.tags;

import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import fuzs.vibrantparrots.common.init.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;

public class ModDamageTypeTagsProvider extends AbstractTagsProvider<DamageType> {

    public ModDamageTypeTagsProvider(DataProviderContext context) {
        super(Registries.DAMAGE_TYPE, context);
    }

    @Override
    public void addTags(HolderLookup.Provider registries) {
        this.tag(ModTags.DamageTypes.DISMOUNTS_PARROTS_DAMAGE_TYPE_TAG).addTag(DamageTypeTags.PANIC_CAUSES);
    }
}
