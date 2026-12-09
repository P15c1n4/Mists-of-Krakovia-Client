package org.krakovia.connection;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;

public class Session {
    private Channel CHANNEL;
    private int userId;
    private long ticketId;
    private String userName;
    private int totalPing;

    private byte mapId;
    private long characterId;

    private long lastPingTime = System.currentTimeMillis();
    private static int ping;

    public Session() {
    }

    public void updateLastPing() {
        lastPingTime = System.currentTimeMillis();
    }

    public long getLastPingTime() {
        return lastPingTime;
    }

    public Channel getCHANNEL() {
        return CHANNEL;
    }

    public void setCHANNEL(Channel CHANNEL) {
        this.CHANNEL = CHANNEL;
    }

    public int getUserId() {
        return userId;
    }

    public long getTicketId() {
        return ticketId;
    }

    public String getUserName() {
        return userName;
    }

    public int getMapId() {
        return mapId;
    }

    public long getCharacterId() {
        return characterId;
    }

    public void setCharacterId(long characterId) {
        this.characterId = characterId;
    }

    public void sendSafe(ByteBuf packet) {
        if (CHANNEL.isActive()) {
            CHANNEL.eventLoop().execute(() -> CHANNEL.writeAndFlush(packet));
        } else {
            System.err.println("Error sending packet (Session Safe Packet)");
            packet.release();
            System.exit(1);
        }
    }

    public ByteBufAllocator alloc(){
        return  CHANNEL.alloc();
    }

    public void resetTotalPing() {
        this.totalPing = 0;
    }

    public void setMapId(byte mapId) {
        this.mapId = mapId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setTicketId(long ticketId) {
        this.ticketId = ticketId;
    }

    public static int getPing() {
        return ping;
    }

    public void calPing() {
        this.ping = (int) (System.currentTimeMillis() - lastPingTime);
    }
}
