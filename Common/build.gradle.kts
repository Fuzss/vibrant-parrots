plugins {
    id("fuzs.multiloader.multiloader-convention-plugins-common")
}

dependencies {
    modCompileOnlyApi(sharedLibs.puzzleslib.common)
}

multiloader {
    mixins {
        mixin(
            "ParrotMixin", "PlayerMixin", "ServerPlayerMixin", "ShoulderRidingEntityMixin", "SpawnEggItemMixin"
        )
        clientMixin("EntityRenderersMixin")
    }
}
