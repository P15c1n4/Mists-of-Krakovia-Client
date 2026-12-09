package org.krakovia.connection;

import org.krakovia.connection.opcode.OpcodeHandlerSend;

public class AliveMonitor extends Thread {
    private static volatile boolean running = true;
    private final Session session;
    private final OpcodeHandlerSend opcodeHandlerSend;

    public AliveMonitor(Session session, OpcodeHandlerSend opcodeHandlerSend) {
        super("AliveMonitor");
        this.session = session;
        this.opcodeHandlerSend = opcodeHandlerSend;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(5000);

                //for (int i = 0; i < 50000; i++) {
                    opcodeHandlerSend.C_Ping();
                    //OpcodeHandlerSend.C_Login(session);
                //}

                session.resetTotalPing();
                session.updateLastPing();

            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public static void stopMonitor() {
        running = false;
        //interrupt();
    }
}