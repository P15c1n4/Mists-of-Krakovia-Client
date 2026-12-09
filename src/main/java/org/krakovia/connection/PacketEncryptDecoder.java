package org.krakovia.connection;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import org.krakovia.connection.crypto.CryptoUtils;

import java.util.List;

public class PacketEncryptDecoder extends ByteToMessageDecoder {

    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        if (in.readableBytes() < 2) return;

        in.markReaderIndex();
        int packetSize = in.readUnsignedShort();

        if (in.readableBytes() < packetSize) {
            in.resetReaderIndex();
            return;
        }

        ByteBuf encrypted = in.readBytes(packetSize);
        try {
            ByteBuf decrypted = CryptoUtils.decrypt(encrypted, ctx.alloc());
            out.add(decrypted);

        } catch (IllegalArgumentException e) {
            System.err.println("Error decrypting message: " + e.getMessage());

        } finally {
            encrypted.release();
        }
    }
}