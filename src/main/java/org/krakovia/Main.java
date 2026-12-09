package org.krakovia;

import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;
import org.krakovia.connection.AliveMonitor;
import org.krakovia.connection.Network;
import org.krakovia.connection.Session;
import org.krakovia.connection.crypto.CryptoUtils;
import org.krakovia.connection.opcode.OpcodeHandlerReceive;
import org.krakovia.connection.opcode.OpcodeHandlerSend;

import java.util.Random;


public class Main {
    public static void main(String[] args) {
        CryptoUtils.init("0000000000000010".getBytes());
        var network = new Network();
        var session = new Session();
        session.setUserId(new Random().nextInt(9000000));
        session.setTicketId(new Random().nextLong(900000000));

        var opcodeHandlerSend = new OpcodeHandlerSend(session);
        var opcodeHandlerReceive = new OpcodeHandlerReceive(session);
        network.connect(session, opcodeHandlerSend, opcodeHandlerReceive);

        var aliveMonitor = new AliveMonitor(session, opcodeHandlerSend);
        aliveMonitor.start();

        var config = new LwjglApplicationConfiguration();
        config.title = "Krakovia";
        config.foregroundFPS = 60;
        config.width = 1280;
        config.height = 720;
        new LwjglApplication(new MainGame(opcodeHandlerSend), config);
    }
}