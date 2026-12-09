package org.krakovia.map.tile;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import org.krakovia.ClanEnum;

public class Tile {
    private final int TILE_SIZE = 32;

    private final TileType type;
    private ClanEnum clan;
    private final Texture[] texture;
    private float textureCount;
    private int textureStep;
    private final boolean animate;
    private Rectangle collisionBox;
    private Vector2 position;
    private final boolean solid;
    private int damage;

    public Tile(TileType type, ClanEnum clan, Texture[] texture, boolean solid, boolean animate) {
        this.type = type;
        this.clan = clan;
        this.texture = texture;
        this.solid = solid;
        this.animate = animate;
    }

    public void render(Batch batch, float x, float y) {
        batch.draw(texture[textureStep], x, y);
    }

    public void render(Batch batch) {
        batch.begin();

        render(batch, position.x, position.y);
        batch.end();
    }

    public void update(float delta) {
        if (!animate) return;
        textureCount += delta;

        if (textureStep >= 3) {
            textureStep = 0;
        }


        if (textureCount >= 0.1f) {
            textureCount = 0f;
            textureStep ++;
        }

    }

    public TileType getType() {
        return type;
    }

    public void dispose(){
        for(Texture texture : texture){
            texture.dispose();
        }
    }

    public Texture[] getTexture() {
        return texture;
    }

    public boolean isSolid() {
        return solid;
    }

    private void setCollisionBox(Vector2 position) {
        collisionBox = new Rectangle(position.x, position.y, TILE_SIZE, TILE_SIZE);
    }

    public Vector2 getPosition() {
        return position;
    }

    public void setPosition(Vector2 position) {
        this.position = position;
        setCollisionBox(position);
    }

    public Rectangle getCollisionBox() {
        return collisionBox;
    }

    public boolean isAnimate() {
        return animate;
    }

    public ClanEnum getClan() {
        return clan;
    }

    public void setClan(ClanEnum clan) {
        this.clan = clan;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }
}
