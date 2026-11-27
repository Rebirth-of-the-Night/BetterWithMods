package betterwithmods.mixin.library;

import betterwithmods.library.core.ASMHooks;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(StructureComponent.class)
public abstract class StructureComponentMixin {

    @ModifyVariable(
            method = "setBlockState",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/gen/structure/StructureBoundingBox;isVecInside(Lnet/minecraft/util/math/Vec3i;)Z"),
            argsOnly = true
    )
    private IBlockState bwl_fireStructureSetBlockEvent(
            IBlockState state,
            @Local(argsOnly = true) World world,
            @Local BlockPos pos,
            @Local(argsOnly = true, ordinal = 0) int x,
            @Local(argsOnly = true, ordinal = 1) int y,
            @Local(argsOnly = true, ordinal = 2) int z
    ) {
        return ASMHooks.onStructureSetBlock((StructureComponent) (Object) this, world, pos, x, y, z, state);
    }
}
