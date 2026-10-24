package betterwithmods.module.compat.bop;

import betterwithmods.module.CompatFeature;
import betterwithmods.module.hardcore.needs.HCSeeds;
import betterwithmods.module.tweaks.MobSpawning;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@SuppressWarnings("unused")
public class BiomesOPlenty extends CompatFeature {

    public BiomesOPlenty() {
        super("biomesoplenty");
    }

    @Override
    public void init(FMLInitializationEvent event) {
        MobSpawning.NETHER.addBlock(new ItemStack(getBlock(new ResourceLocation(modid, "grass")), 1, 1));
        MobSpawning.NETHER.addBlock(new ItemStack(getBlock(new ResourceLocation(modid, "grass")), 1, 6));
        MobSpawning.NETHER.addBlock(getBlock(new ResourceLocation(modid, "flesh")));
        MobSpawning.NETHER.addBlock(getBlock(new ResourceLocation(modid, "ash_block")));

        //noinspection deprecation
        HCSeeds.BLOCKS_TO_STOP.add(getBlock(new ResourceLocation(modid, "plant_0")).getStateFromMeta(0));
        //noinspection deprecation
        HCSeeds.BLOCKS_TO_STOP.add(getBlock(new ResourceLocation(modid, "plant_0")).getStateFromMeta(1));
        //noinspection deprecation
        HCSeeds.BLOCKS_TO_STOP.add(getBlock(new ResourceLocation(modid, "plant_0")).getStateFromMeta(7));
        //noinspection deprecation
        HCSeeds.BLOCKS_TO_STOP.add(getBlock(new ResourceLocation(modid, "plant_0")).getStateFromMeta(8));
    }

}
