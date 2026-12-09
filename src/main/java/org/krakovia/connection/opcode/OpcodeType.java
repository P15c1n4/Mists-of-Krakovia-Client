package org.krakovia.connection.opcode;

public enum OpcodeType {
    C_LOGIN(1),
    C_MOVE(2),
    C_ATTACK(3),
    C_PING(100),
    S_PONG(101),
    S_Login(4),
    S_SPAWN_CHARACTER(5),
    S_CHARACTER_MOVE(6),
    S_DESPAWN_CHARACTER(7),
    S_SPAWN_ENEMY(8);

    private final int value;

    OpcodeType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static OpcodeType fromValue(int value) {
        for (OpcodeType opcode : values()) {
            if (opcode.getValue() == value) {
                return opcode;
            }
        }
        throw new IllegalArgumentException("OpcodeType invalid: " + value);
    }

}
