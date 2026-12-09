package org.krakovia.events;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import org.krakovia.GameScreen;
import org.krakovia.entity.Character;
import org.krakovia.entity.EntityType;
import org.krakovia.entity.player.UserCharacter;
import org.krakovia.utils.UTILS;

public class SpawnCharacterEvent implements GameEvent{

    private final long GLOBAL_CHARACTER_ID;
    private final byte DIRECTION;
    private final int SPEED;
    private final float X;
    private final float Y;
    private final boolean VISIBLE;
    private final int HP;
    //private final int MP;
    private final int MAX_HP;
    //private final int MAX_MP;

    //Spawn another character!
    public SpawnCharacterEvent(long globalCharacterId, byte direction, int speed, float x, float y, boolean visible, int hp, int maxHp) {
        this.GLOBAL_CHARACTER_ID = globalCharacterId;
        this.DIRECTION = direction;
        this.SPEED = speed;
        this.X = x;
        this.Y = y;
        this.VISIBLE = visible;
        this.HP = hp;
        this.MAX_HP = maxHp;
    }

    @Override
    public void execute(GameScreen gameScreen) {
        int maxCollisionWidth = 16;
        int maxCollisionHeight = 20;

        var position = new Vector2(X, Y);
        var collisionBox = new Rectangle(X + (float) (maxCollisionWidth / 2), Y, maxCollisionWidth, maxCollisionHeight);

        Character character = new Character(GLOBAL_CHARACTER_ID);
        character.setDirection(DIRECTION);
        character.setSpeed(SPEED);
        character.setPosition(position);
        character.setCollisionBox(collisionBox);
        character.setAlive(true);
        character.setVisible(VISIBLE);
        character.setHp(HP);
        character.setMaxHp(MAX_HP);
        character.setEntityType(EntityType.PLAYER);
        character.montTexture("assets/player_32.png");

        gameScreen.spawnCharacter(character);
    }




}
