package org.krakovia.connection;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import org.krakovia.connection.opcode.OpcodeHandlerReceive;
import org.krakovia.connection.opcode.OpcodeHandlerSend;

public class Network {

    //private static final String HOST = "krakovia.sys-dev.space";
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 8784;

    private EventLoopGroup eventLoopGroup;
    private Channel channel;


    public void connect(Session session, OpcodeHandlerSend opcodeHandlerSend, OpcodeHandlerReceive opcodeHandlerReceive) {
        eventLoopGroup = new NioEventLoopGroup();

        Bootstrap bootstrap = new Bootstrap();
        bootstrap.group(eventLoopGroup)
                .channel(NioSocketChannel.class)
                .option(ChannelOption.TCP_NODELAY, true)
                .handler(new ChannelInitializer<Channel>() {
                    @Override
                    protected void initChannel(Channel ch) {
                        ch.pipeline().addLast(new PacketEncryptDecoder());
                        ch.pipeline().addLast(new PacketFrameDecode());
                        ch.pipeline().addLast(new PacketEncryptEncoder());
                        ch.pipeline().addLast(new ClientNetworkHandler(session, opcodeHandlerSend, opcodeHandlerReceive));
                    }
                });

        new Thread(() -> {
            try {
                ChannelFuture future = bootstrap.connect(HOST, PORT).sync();
                channel = future.channel();
                channel.closeFuture().sync();

            } catch (InterruptedException e) {
                System.err.println("Connection error: " + e.getMessage());
            } finally {
                disconnect();
            }
        }, "NettyClientThread").start();
    }

    public void disconnect() {
        if (eventLoopGroup != null) {
            eventLoopGroup.shutdownGracefully();
        }
        System.out.println("Server disconnected.");
    }
}