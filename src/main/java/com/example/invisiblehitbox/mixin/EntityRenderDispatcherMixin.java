package com.example.invisiblehitbox.mixin;

import com.example.invisiblehitbox.InvisibleHitboxClient;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

    // require = 1 (modo diagnostico): si el objetivo no existe en esta version, el juego
    // falla con un mensaje que dice exactamente que no se encontro.
    @WrapOperation(
            method = "extractEntity",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;isInvisible()Z"),
            require = 1
    )
    private boolean invisiblehitbox$treatAsVisible(Entity entity, Operation<Boolean> original) {
        if (InvisibleHitboxClient.enabled) {
            return false;
        }
        return original.call(entity);
    }
}
