package betterwithaddons.client.models;

import betterwithaddons.block.ModBlocks;
import betterwithaddons.item.ModItems;
import betterwithaddons.util.IHasVariants;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;

import java.util.List;

public class ItemModels
{
    public static void register()
    {
        ModItems.LIST.forEach(ItemModels::registerItem);
        ModBlocks.LIST.forEach(ItemModels::registerBlock);

        ModelLoaderRegistry.registerLoader(ModelToolShard.LoaderToolShard.INSTANCE);
        ModelLoaderRegistry.registerLoader(new ModelRopeSideways.Loader());
        ModelLoaderRegistry.registerLoader(new ModelRopePost.Loader());
    }

    private static void registerBlock(Block block)
    {
        if(Item.getItemFromBlock(block) == Items.AIR)
            return;

        if(block instanceof IHasVariants)
        {
            List<ModelResourceLocation> variants = ((IHasVariants) block).getVariantModels();

            for(int i = 0; i < variants.size(); i++)
                if(variants.get(i) != null)
                    ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(block), i, variants.get(i));
        }
        else
        {
            ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(block), 0, new ModelResourceLocation(block.getRegistryName(), "inventory"));
        }
    }

    private static void registerItem(Item item)
    {
        if(item instanceof ItemBlock && ModBlocks.LIST.contains(((ItemBlock) item).getBlock()))
            return;

        if(item instanceof IHasVariants)
        {
            List<ModelResourceLocation> variants = ((IHasVariants) item).getVariantModels();

            for(int i = 0; i < variants.size(); i++)
                if(variants.get(i) != null)
                    ModelLoader.setCustomModelResourceLocation(item, i, variants.get(i));
        }
        else
        {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
        }

    }
}