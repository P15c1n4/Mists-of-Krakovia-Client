package org.krakovia.events;

import org.krakovia.GameScreen;

public interface GameEvent {

    void execute(GameScreen gameScreen);
}
