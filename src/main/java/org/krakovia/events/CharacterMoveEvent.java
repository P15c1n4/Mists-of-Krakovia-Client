package org.krakovia.events;

import org.krakovia.GameScreen;
import org.krakovia.entity.Character;

public class CharacterMoveEvent implements GameEvent{
    private final long CHARACTER_ID;
    private final byte DIRECTION;
    private final float X;
    private final float Y;

    public CharacterMoveEvent(long characterId, byte direction, float x, float y) {
        this.CHARACTER_ID = characterId;
        this.DIRECTION = direction;
        this.X = x;
        this.Y = y;
    }

    @Override
    public void execute(GameScreen gameScreen) {
        Character character = gameScreen.getCharacter(CHARACTER_ID);
        if(character == null){
            System.err.println("Event Error (CharacterMoveEvent): Character not found : " + CHARACTER_ID);
            return;
        }

        character.setDirection(DIRECTION);
        character.setPosition(X, Y);
    }
}
