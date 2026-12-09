package org.krakovia.connection;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import org.krakovia.connection.crypto.CryptoUtils;

public class PacketEncryptEncoder extends MessageToByteEncoder<ByteBuf> {

    @Override
    protected void encode(ChannelHandlerContext ctx, ByteBuf msg, ByteBuf out) throws Exception {

        ByteBuf encrypted = CryptoUtils.encrypt(msg, ctx.alloc());
        try {
            out.writeShort(encrypted.readableBytes());
            out.writeBytes(encrypted);
        } finally {
            encrypted.release();
        }
    }

}