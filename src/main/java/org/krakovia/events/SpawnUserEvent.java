package org.krakovia.events;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import org.krakovia.GameScreen;
import org.krakovia.entity.EntityType;
import org.krakovia.entity.player.UserCharacter;
import org.krakovia.utils.UTILS;

public class SpawnUserEvent implements GameEvent{
    private final long GLOBAL_ID;
    private final byte DIRECTION;
    private final int SPEED;
    private final float X;
    private final float Y;
    private final boolean VISIBLE;
    private final int HP;
    private final int MAX_HP;

    //Spawn your character!
    public SpawnUserEvent(long globalId, byte direction, int speed, float x, float y, boolean visible, int hp, int maxHp) {
        this.GLOBAL_ID = globalId;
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

        UserCharacter userCharacter = new UserCharacter(GLOBAL_ID);

        userCharacter.setDirection(DIRECTION);
        userCharacter.setSpeed(SPEED);
        userCharacter.setPosition(position);
        userCharacter.setCollisionBox(collisionBox);
        userCharacter.setAlive(true);
        userCharacter.setVisible(true);
        userCharacter.setHp(HP);
        userCharacter.setMaxHp(MAX_HP);
        userCharacter.setEntityType(EntityType.PLAYER);

        userCharacter.montTexture("assets/player_32.png");

        gameScreen.setPlayer(userCharacter);
        gameScreen.spawnCharacter(userCharacter);
    }
}
