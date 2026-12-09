package org.krakovia.map.tile;

import com.badlogic.gdx.graphics.Texture;
import org.krakovia.ClanEnum;

public class ItemTile extends Tile {
    private final long ID;
    private final boolean animate;
    private float textureCount;
    private int textureStep;

    private final int skillLearn;

    public ItemTile(long id, TileType type, ClanEnum clan, Texture[] texture, boolean solid, boolean animate, int skillLearn) {
        super(type, clan, texture, solid, animate);

        this.ID = id;
        this.animate = animate;
        this.skillLearn = skillLearn;
    }

    @Override
    public void update(float delta) {
        if (!animate) return;
        textureCount += delta;

        if (textureStep >= 3) {
            textureStep = 0;
        }
        if (textureCount >= 0.2f) {
            textureCount = 0f;
            textureStep ++;
        }
    }

    public int getSkillLearn() {
        return skillLearn;
    }

    public long getID() {
        return ID;
    }
}
