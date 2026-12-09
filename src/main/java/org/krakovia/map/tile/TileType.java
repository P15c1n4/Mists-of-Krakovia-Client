package org.krakovia.map.tile;

public enum TileType {
    TELEPORT(0),
    ROCK(1),
    WOOD(2),
    GRASS(3),
    EARTH(4),
    WATER(5),
    TREE(6),
    FIREBALL1(7),
    FIREBALL2(8),
    FIREBALL3(9),
    SLIME_SHOT1(10),
    RED_BOOK1(11),
    RED_BOOK2(12),
    GRASS_HEAL(13),
    ELECTRIC_ORB1(14),
    ELECTRIC_ORB2(15),
    ALIEN_CAGE(16);

    private final int code;

    TileType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static TileType getByCode(int code) {
        for (TileType type : TileType.values()) {
            if (type.getCode() == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("Cant find tile type: " + code);
    }
}
