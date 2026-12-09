package org.krakovia.entity;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import org.krakovia.utils.UTILS;

public class Entity {


    private long globalId;
    private EntityType entityType;
    private String name;

    private Texture[][] textures;
    private int maxTextureStep;
    private int textureStep;

    private boolean moving;
    private float movingDeltaTime;
    private int direction;
    private float speed;

    private Vector2 position;
    private Rectangle collisionBox;
    private boolean alive;
    private boolean visible;

    private int hp;
    private int maxHp;

    public Entity(long globalId) {
        this.globalId = globalId;
        this.maxTextureStep = 3;

        this.textures = new Texture[4][4];
        this.position =  new Vector2();
        this.collisionBox = new Rectangle();

    }

    public void update(float delta) {

    }

    public void render(SpriteBatch batch) {
        if (!visible) return;

        batch.begin();

        batch.draw(textures[direction][textureStep], position.x, position.y);

        batch.end();

    }

    public void dispose() {
        for (int i = 0; i < textures.length; i++) {
            for (int j = 0; j < textures[i].length; j++) {
                if (textures[i][j] != null) {

                    textures[i][j].dispose();
                    textures[i][j] = null;
                }
            }
        }
    }

    public void debugRenderer(ShapeRenderer sr, Camera camera) {
        sr.setProjectionMatrix(camera.combined);

        sr.begin(ShapeRenderer.ShapeType.Line);
        sr.setColor(Color.RED);
        sr.rect(collisionBox.x, collisionBox.y, collisionBox.width, collisionBox.height);
        sr.end();
    }

    //FUNCTIONS
    public boolean checkCollision(Rectangle collisionBox) {
        return this.collisionBox.overlaps(collisionBox);
    }

    //TODO: TEM Q DAR UM JEITO DE ATUALIZAR A TEXTURA DOS PLAYERS REMOTOS
    public void updateMoving(float delta){
        if(!moving) return;

        //textureStepDeltaCount += delta;
        movingDeltaTime += delta;

//        if (textureStepDeltaCount > 0.15) {
//            textureStep++;
//            if (textureStep >= MAX_TEXTURE_STEP) {
//                textureStep = 0;
//            }
//
//            textureStepDeltaCount = 0f;
//        }

        if (movingDeltaTime > 0.6f){
            movingDeltaTime = 0f;
            //textureStepDeltaCount = 0f;
            //textureStep = 0;
            moving = false;
        }
    }

    //TODO: ARRUMAR ESSA GAMBIARRA EM!!!
    public void montTexture(String texturePath){
        if(texturePath.isEmpty()) return;

        Texture textureTmp = new Texture(texturePath);

        for (int i = 0; i < 4; i++) {
            textures[2][i] = UTILS.cutTexture(textureTmp, 32 * i, 0, 32 * (i + 1), 32);
            textures[0][i] = UTILS.cutTexture(textureTmp, 32 * i, 32, 32 * (i + 1), 64);
            textures[3][i] = UTILS.cutTexture(textureTmp, 32 * i, 64, 32 * (i + 1), 96);
            textures[1][i] = UTILS.cutTexture(textureTmp, 32 * i, 96, 32 * (i + 1), 128);
        }

        textureTmp.dispose();
    }

    public long getGlobalId() {
        return globalId;
    }

    public void setGlobalId(long globalId) {
        this.globalId = globalId;
    }

    public EntityType getEntityType() {
        return entityType;
    }

    public int getDirection() {
        return direction;
    }

    public void setDirection(int direction) {
        this.direction = direction;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public void setPosition(float x, float y) {
        this.position.x = x;
        this.position.y = y;
    }

    public void setPosition(Vector2 position) {
        this.position = position;
    }

    public Vector2 getPosition() {
        return position;
    }

    public float getSpeed() {
        return speed;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public int getTextureStep() {
        return textureStep;
    }

    public void setTextureStep(int textureStep) {
        this.textureStep = textureStep;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public void setEntityType(EntityType entityType) {
        this.entityType = entityType;
    }

    public Texture[][] getTextures() {
        return textures;
    }

    public void setTextures(Texture[][] textures) {
        this.textures = textures;
    }

    public int getMaxTextureStep() {
        return maxTextureStep;
    }

    public void setMaxTextureStep(int maxTextureStep) {
        this.maxTextureStep = maxTextureStep;
    }

    public boolean isMoving() {
        return moving;
    }

    public void setMoving(boolean moving) {
        this.moving = moving;
    }

    public float getMovingDeltaTime() {
        return movingDeltaTime;
    }

    public void setMovingDeltaTime(float movingDeltaTime) {
        this.movingDeltaTime = movingDeltaTime;
    }

    public Rectangle getCollisionBox() {
        return collisionBox;
    }

    public void setCollisionBox(Rectangle collisionBox) {
        this.collisionBox = collisionBox;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
