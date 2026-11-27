package betterwithmods.mixin.library;

import betterwithmods.library.core.ASMHooks;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.AbstractSkeleton;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.world.DifficultyInstance;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({EntityZombie.class, EntityVex.class, AbstractSkeleton.class, EntityWitherSkeleton.class, EntityPigZombie.class})
public abstract class MobEquipmentMixin {

    @WrapMethod(method = "setEquipmentBasedOnDifficulty")
    private void bwl_fireSetEquipmentEvent(DifficultyInstance difficulty, Operation<Void> original) {
        if (!ASMHooks.onEntitySetEquipment((Entity) (Object) this, difficulty))
            original.call(difficulty);
    }
}
