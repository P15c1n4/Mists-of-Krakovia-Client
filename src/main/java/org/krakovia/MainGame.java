package org.krakovia;

import com.badlogic.gdx.Game;
import org.krakovia.connection.opcode.OpcodeHandlerSend;

public class MainGame extends Game {
    private OpcodeHandlerSend opcodeHandlerSend;

    public MainGame(OpcodeHandlerSend  opcodeHandlerSend) {
        this.opcodeHandlerSend = opcodeHandlerSend;
    }

    @Override
    public void create() {
        setScreen(new GameScreen(opcodeHandlerSend));
    }
}