package betterwithaddons.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class MessageFireExplosionFX implements IMessage {
    double x, y, z;
    float size;
    int time;
    float radius;
    int count;

    public MessageFireExplosionFX() {
    }

    public MessageFireExplosionFX(double x, double y, double z, float size, float radius, int time, int count) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.size = size;
        this.radius = radius;
        this.time = time;
        this.count = count;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        x = buf.readDouble();
        y = buf.readDouble();
        z = buf.readDouble();
        size = buf.readFloat();
        radius = buf.readFloat();
        time = buf.readInt();
        count = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeDouble(x);
        buf.writeDouble(y);
        buf.writeDouble(z);
        buf.writeFloat(size);
        buf.writeFloat(radius);
        buf.writeInt(time);
        buf.writeInt(count);
    }

    public static class Handler implements IMessageHandler<MessageFireExplosionFX,IMessage>
    {
        @Override
        public IMessage onMessage(MessageFireExplosionFX message, MessageContext ctx) {
            ClientFXHandler.handle(message);

            return null;
        }
    }
}
