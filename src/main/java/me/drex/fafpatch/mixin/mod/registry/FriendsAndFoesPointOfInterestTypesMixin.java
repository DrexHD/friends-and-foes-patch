package me.drex.fafpatch.mixin.mod.registry;

import com.faboslav.friendsandfoes.common.init.FriendsAndFoesPointOfInterestTypes;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.faboslav.friendsandfoes.common.registry.RegistryEntry;
import com.faboslav.friendsandfoes.common.registry.RegistryProvider;
import eu.pb4.polymer.rsm.api.RegistrySyncUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Supplier;

@Mixin(FriendsAndFoesPointOfInterestTypes.class)
public abstract class FriendsAndFoesPointOfInterestTypesMixin {
    @WrapOperation(
        method = "registerPoi",
        at = @At(
            value = "INVOKE",
            target = "Lcom/faboslav/friendsandfoes/common/registry/RegistryProvider;register(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/faboslav/friendsandfoes/common/registry/RegistryEntry;"
        )
    )
    private static RegistryEntry<PoiType> polymerify(RegistryProvider<PoiType> instance, String s, Supplier<PoiType> iSupplier, Operation<RegistryEntry<PoiType>> original) {
        var registryEntry = original.call(instance, s, iSupplier);
        RegistrySyncUtils.setServerEntry(BuiltInRegistries.POINT_OF_INTEREST_TYPE, registryEntry.get());

        return registryEntry;
    }
}
