package org.krakovia.entity;

public enum EntityType {
    CHARACTER(0),
    PLAYER(1),
    ENEMY(2),
    ENEMY_BOSS(3);


    private final int code;

    EntityType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static EntityType getByCode(int code) {
        for (EntityType type : EntityType.values()) {
            if (type.getCode() == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("Cant find EntityType type: " + code);
    }
}
