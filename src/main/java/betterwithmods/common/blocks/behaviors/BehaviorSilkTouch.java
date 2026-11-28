package betterwithmods.common.blocks.behaviors;

import betterwithmods.api.tile.dispenser.IBehaviorCollect;
import betterwithmods.common.blocks.BlockBDispenser;
import betterwithmods.util.InvUtils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;


/**
 * Created by primetoxinz on 5/25/17.
 */
public class BehaviorSilkTouch implements IBehaviorCollect {

    public static ItemStack getBlockSilkTouchDrop(IBlockState state) {
        return state.getBlock().getSilkTouchDrop(state);
    }

    @Override
    public NonNullList<ItemStack> collect(IBlockSource source) {
        NonNullList<ItemStack> list = NonNullList.create();
        if (BlockBDispenser.permitState(source.getBlockState())) {
            list = InvUtils.asNonnullList(getBlockSilkTouchDrop(source.getBlockState()));
            breakBlock(source.getWorld(), source.getBlockState(), source.getBlockPos());
        }
        return list;
    }
}
