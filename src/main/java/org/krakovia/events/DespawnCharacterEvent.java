package org.krakovia.events;

import org.krakovia.GameScreen;

public class DespawnCharacterEvent implements GameEvent {

    private final long CHARACTER_ID;

    public DespawnCharacterEvent(long characterId) {
        this.CHARACTER_ID = characterId;
    }

    @Override
    public void execute(GameScreen gameScreen) {
        gameScreen.characterDispose(CHARACTER_ID);
    }
}
