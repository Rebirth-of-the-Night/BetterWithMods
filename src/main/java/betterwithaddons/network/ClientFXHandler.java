package betterwithaddons.network;

import betterwithaddons.BetterWithAddons;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientFXHandler {

    public static void handle(MessageFireBlastFX message) {
        Minecraft mc = Minecraft.getMinecraft();
        mc.addScheduledTask(() -> {
            World world = mc.world;
            BetterWithAddons.proxy.makeFireBlastFX(world, message.x, message.y, message.z, message.size, message.time);
        });
    }

    public static void handle(MessageFireExplosionFX message) {
        Minecraft mc = Minecraft.getMinecraft();
        mc.addScheduledTask(() -> {
            World world = mc.world;
            BetterWithAddons.proxy.makeFireExplosionFX(world, message.x, message.y, message.z, message.size, message.radius, message.time, message.count);
        });
    }
}
