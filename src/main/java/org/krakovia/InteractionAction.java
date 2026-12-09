package org.krakovia;

import org.krakovia.entity.Character;
import org.krakovia.map.tile.Tile;

public class InteractionAction {

    public InteractionAction() {
    }

    public void checkType(Character character, Tile tile) {
        switch (tile.getType()) {
//            case GRASS_HEAL:
//                character.setHp(character.getMaxHp());
//                character.setPositionRespawn(new Vector2(character.getPosition().x, character.getPosition().y));
        }
    }

}
