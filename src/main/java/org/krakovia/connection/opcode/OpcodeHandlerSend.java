package org.krakovia.connection.opcode;

import io.netty.buffer.ByteBuf;
import org.krakovia.connection.Session;
import org.krakovia.entity.player.UserCharacter;

public class OpcodeHandlerSend {
    private final Session session;

    public OpcodeHandlerSend(Session session) {
        this.session = session;
    }

    public void C_Ping(){
        int totalPacketSize = 3;
        int packetSize = totalPacketSize - 2;

        ByteBuf cPing = session.alloc().buffer(totalPacketSize);
        cPing.writeShort(packetSize);
        cPing.writeByte(100);

        session.sendSafe(cPing);
        session.updateLastPing();
    }

    public void C_Login(){
        int totalPacketSize = 15;
        int packetSize = totalPacketSize - 2;

        ByteBuf cLogin = session.alloc().buffer(totalPacketSize);
        cLogin.writeShort(packetSize);
        cLogin.writeByte(1);

        cLogin.writeInt(session.getUserId());
        cLogin.writeLong(session.getTicketId());

        session.sendSafe(cLogin);
    }

    public void C_MOVE(UserCharacter player){
        int totalPacketSize = 12;
        int packetSize = totalPacketSize - 2;

        ByteBuf cMove = session.alloc().buffer(totalPacketSize);
        cMove.writeShort(packetSize);
        cMove.writeByte(2);

        cMove.writeByte(player.getDirection());
        cMove.writeFloat(player.getPosition().x);
        cMove.writeFloat(player.getPosition().y);

        session.sendSafe(cMove);
    }
}
