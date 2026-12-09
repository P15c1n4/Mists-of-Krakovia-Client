package org.krakovia.map.tile;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import org.krakovia.ClanEnum;
import org.krakovia.skill.SkillType;

public class SkillTile extends Tile {
    private long id;
    private final SkillType SKILL_TYPE;
    private int direction;
    private int speed;


    public SkillTile(TileType type, ClanEnum clan, Texture[] texture, boolean solid, boolean animate, SkillType skillType, int speed) {
        super(type, clan, texture, solid, animate);

        this.SKILL_TYPE = skillType;
        this.speed = speed;
    }


    public void update(float delta) {
        super.update(delta);

        if(SKILL_TYPE == SkillType.PROJECTILE){
            switch (direction) {
                case 0:
                    moveUp(delta);
                    break;
                case 1:
                    moveRight(delta);
                    break;
                case 2:
                    moveDown(delta);
                    break;
                case 3:
                    moveLeft(delta);
                    break;
            }
        }
    }

    public void moveUp(float delta) {
        float distance = this.speed * delta;

        Vector2 newPosition = new Vector2(getPosition().x, getPosition().y + distance);

        setPosition(newPosition);
    }
    public void moveDown(float delta) {
        float distance = this.speed * delta;

        Vector2 newPosition = new Vector2(getPosition().x, getPosition().y - distance);

        setPosition(newPosition);
    }
    public void moveLeft(float delta) {
        float distance = this.speed * delta;

        Vector2 newPosition = new Vector2(getPosition().x - distance, getPosition().y);

        setPosition(newPosition);
    }
    public void moveRight(float delta) {
        float distance = this.speed * delta;

        Vector2 newPosition = new Vector2(getPosition().x + distance, getPosition().y);

        setPosition(newPosition);
    }

    public void setDirection(int direction) {
        this.direction = direction;
    }

    public SkillType getSkillType() {
        return SKILL_TYPE;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
