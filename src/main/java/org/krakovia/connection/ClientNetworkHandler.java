package org.krakovia.connection;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import org.krakovia.connection.opcode.OpcodeHandlerReceive;
import org.krakovia.connection.opcode.OpcodeHandlerSend;

public class ClientNetworkHandler extends SimpleChannelInboundHandler<ByteBuf> {
    private final OpcodeHandlerReceive opcodeHandlerReceive;
    private final OpcodeHandlerSend opcodeHandlerSend;

    private final Session session;

    public ClientNetworkHandler(Session session, OpcodeHandlerSend opcodeHandlerSend, OpcodeHandlerReceive opcodeHandlerReceive) {
        this.opcodeHandlerSend = opcodeHandlerSend;
        this.opcodeHandlerReceive = opcodeHandlerReceive;
        this.session = session;

    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) {
        session.setCHANNEL(ctx.channel());
        opcodeHandlerSend.C_Login();
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, ByteBuf msg) {
        short opcode = msg.readUnsignedByte();

        opcodeHandlerReceive.processOpcode(opcode, msg);
    }

    @Override
    public void handlerRemoved(ChannelHandlerContext ctx) {
        System.err.println("Error client network: handlerRemoved.");
        ctx.close();
    }
    @Override
    public void channelInactive(ChannelHandlerContext ctx) {
        System.err.println("Error client network: channelInactive.");
        ctx.close();
    }
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        System.err.println("Error client network: " + cause.getMessage());
        ctx.close();
    }
}