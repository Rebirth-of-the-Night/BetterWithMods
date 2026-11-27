package betterwithmods.mixin.library;

import betterwithmods.library.core.ASMHooks;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(EntityLiving.class)
public abstract class EntityLivingMixin {

    @WrapMethod(method = "dropEquipment")
    private void bwl_fireDropEquipmentEvent(boolean wasRecentlyHit, int lootingModifier, Operation<Void> original) {
        if (!ASMHooks.onEntityDropEquipment((Entity) (Object) this, wasRecentlyHit, lootingModifier))
            original.call(wasRecentlyHit, lootingModifier);
    }
}
