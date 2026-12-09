package org.krakovia.connection.opcode;

import io.netty.buffer.ByteBuf;
import org.krakovia.GameScreen;
import org.krakovia.connection.Session;
import org.krakovia.entity.enemy.Enemy;
import org.krakovia.events.*;

public class OpcodeHandlerReceive {

    private Session session;

    public OpcodeHandlerReceive(Session session) {
        this.session = session;
    }

    public void processOpcode(short opcode, ByteBuf msg){
        OpcodeType opcodeType = OpcodeType.fromValue(opcode);

        switch (opcodeType) {
            case S_PONG:
                S_Pong();
                break;

            case S_Login:
                S_Login(msg);
                break;

            case S_SPAWN_CHARACTER:
                S_Spawn_Character(msg);
                break;

            case S_CHARACTER_MOVE:
                S_Character_Move(msg);
                break;

            case S_DESPAWN_CHARACTER:
                S_Despawn_Character(msg);
                break;

            case S_SPAWN_ENEMY:
                S_Spawn_Enemy(msg);
                break;

            default:
                System.err.println("Cant process opcode (Unknow opcode): " + opcode);
        }
    }
    //==================================================================================================================




    private void S_Pong(){
        session.calPing();
        System.out.println("MS: " + session.getPing());
    }

    private void S_Login(ByteBuf msg){
        byte map = msg.readByte();
        long characterId = msg.readLong();
        byte direction = msg.readByte();
        short speed = msg.readShort();
        float x = msg.readFloat();
        float y = msg.readFloat();
        boolean visible = msg.readBoolean();
        int hp = msg.readInt();
        int maxHp = msg.readInt();

        session.setMapId(map);
        session.setCharacterId(characterId);

        GameScreen.addToEVENT_QUEUE(new SpawnUserEvent(characterId, direction, speed, x, y, visible, hp, maxHp));

        System.out.println("Login!");
    }

    private void S_Spawn_Character(ByteBuf msg){
        long characterId =  msg.readLong();
        byte direction = msg.readByte();
        short speed = msg.readShort();
        float x = msg.readFloat();
        float y = msg.readFloat();
        boolean visible = msg.readBoolean();
        int hp = msg.readInt();
        int maxHp = msg.readInt();

        GameScreen.addToEVENT_QUEUE(new SpawnCharacterEvent(characterId, direction, speed, x, y, visible, hp, maxHp));

        System.out.println("Spawn Character!");
    }

    private void S_Character_Move(ByteBuf msg){
        long characterId =  msg.readLong();
        byte direction = msg.readByte();
        float x = msg.readFloat();
        float y = msg.readFloat();

        GameScreen.addToEVENT_QUEUE(new CharacterMoveEvent(characterId, direction, x, y));
    }

    private void S_Despawn_Character(ByteBuf msg){
        long characterId =  msg.readLong();

        GameScreen.addToEVENT_QUEUE(new DespawnCharacterEvent(characterId));
    }

    private void S_Spawn_Enemy(ByteBuf msg){
        long globalId = msg.readLong();
        short id = msg.readShort();
        short templateId = msg.readShort();
        float x = msg.readFloat();
        float y = msg.readFloat();
        byte direction = msg.readByte();
        short speed = msg.readShort();
        boolean visible = msg.readBoolean();
        boolean alive = msg.readBoolean();
        int hp = msg.readInt();
        int maxHp = msg.readInt();

        var enemy = new Enemy(globalId, id, templateId);

        enemy.setPosition(x, y);
        enemy.setDirection(direction);
        enemy.setSpeed(speed);
        enemy.setVisible(visible);
        enemy.setAlive(alive);
        enemy.setHp(hp);
        enemy.setMaxHp(maxHp);

        GameScreen.addToEVENT_QUEUE(new SpawnEnemyEvent(enemy));
    }
}
