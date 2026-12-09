package org.krakovia.entity.enemy;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import org.krakovia.entity.Entity;
import org.krakovia.entity.EntityType;

public class Enemy extends Entity {

    private short id;
    private short templateId;
    private long aggroTargetId;


    public Enemy(long globalId, short id, short templateId) {
        super(globalId);

        this.id = id;
        this.templateId = templateId;

        //this.aggroBox = new  Rectangle(position.x - 48f, position.y - 48f, 64f + 64f, 64f + 64f);
    }

    @Override
    public void update(float delta) {
        super.update(delta);
//
//        deltaShotCount += delta;
//
//        shot();
//        updateAggro();
//
//        aggroBox.setPosition(super.getPosition().x - 48f, super.getPosition().y - 48);
//
//        if(hunting) {
//            switch (calcAggroDirection(delta)) {
//                case 0:
//                    moveUp(delta);
//                    break;
//                case 1:
//                    moveRight(delta);
//                    break;
//                case 2:
//                    moveDown(delta);
//                    break;
//                case 3:
//                    moveLeft(delta);
//                    break;
//            }
//            return;
//        }
//
//        deltaMovingCountMove += delta;
//        if(moving) {
//            switch (getDirection()) {
//                case 0:
//                    moveUp(delta);
//                    break;
//                case 1:
//                    moveRight(delta);
//                    break;
//                case 2:
//                    moveDown(delta);
//                    break;
//                case 3:
//                    moveLeft(delta);
//                    break;
//            }
//            if (deltaMovingCountMove >= 1f) moving = false;
//
//           return;
//        }
//
//        if (deltaMovingCountMove < 2f) return;
//
//        deltaMovingCountMove = 0f;
//
//        moving = true;
//
//        int newDirection = new Random().nextInt(4);
//
//        switch (newDirection) {
//            case 0:
//                moveUp(delta);
//                break;
//            case 1:
//                moveRight(delta);
//                break;
//            case 2:
//                moveDown(delta);
//                break;
//            case 3:
//                moveLeft(delta);
//                break;
//        }
    }

    public void debugRenderer(ShapeRenderer sr, Camera camera) {
        super.debugRenderer(sr, camera);

        sr.begin(ShapeRenderer.ShapeType.Line);
        sr.setColor(Color.BLUE);
        //sr.rect(getAggroBox().x, getAggroBox().y, getAggroBox().width, getAggroBox().height);
        sr.end();

        sr.begin(ShapeRenderer.ShapeType.Line);
        sr.setColor(Color.WHITE);
        sr.rect(getPosition().x - 184f, getPosition().y - 184f, 400, 400);
        sr.end();
    }

    public long getAggroTargetId() {
        return aggroTargetId;
    }

    public void setAggroTargetId(long aggroTargetId) {
        this.aggroTargetId = aggroTargetId;
    }

    public short getId() {
        return id;
    }

    public short getTemplateId() {
        return templateId;
    }

//    private void updateAggro() {
//        if (!hunting) {
//            Character newCharacter = getGameScreen().aggro.checkAggro(this);
//
//            if (newCharacter != null) {
//                character = newCharacter;
//                hunting = true;
//                setSpeed(40f);
//            }
//        }else{
//            if (getGameScreen().aggro.checkDistance(this,getGameScreen().player,200f)) {
//                character = null;
//                hunting = false;
//                setSpeed(20f);
//            }
//        }
//    }
//
//    private int calcAggroDirection(float delta) {
//        deltaMovingCountMove += delta;
//        if (deltaMovingCountMove < 0.5f){
//            return getDirection();
//        }else {
//            deltaMovingCountMove = 0f;
//        }
//
//        float dx = getGameScreen().player.getPosition().x - getPosition().x;
//        float dy = getGameScreen().player.getPosition().y - getPosition().y;
//
//        boolean prioritizeX = Math.abs(dx) > Math.abs(dy);
//
//        if (prioritizeX) {
//            if (dx > 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 1)) {
//                return 1;
//            } else if (dx < 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 3)) {
//                return 3;
//            }
//
//            if (dy > 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 0)) {
//                return 0;
//            } else if (dy < 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 2)) {
//                return 2;
//            }
//        } else {
//            if (dy > 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 0)) {
//                return 0;
//            } else if (dy < 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 2)) {
//                return 2;
//            }
//
//            if (dx > 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 1)) {
//                return 1;
//            } else if (dx < 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 3)) {
//                return 3;
//            }
//        }
//
//        return new Random().nextInt(4);
//    }
//
//    public Rectangle getAggroBox() {
//        return aggroBox;
//    }
//
//    private void shot() {
//        if (deltaShotCount >= 5f) {
//            deltaShotCount = 0f;
//
//            if (hunting) {
//                spellCast.entitySpawnSpell(this, 10);
//            }
//        }
//    }
//
//    public void setDamage(int damage) {
//        super.setDamage(damage);
//
//        if(getHp() <= 0) dropItem();
//    }
//
//    private void dropItem(){
//        DropModel[] dropModels = dropPackModel.getPacks();
//
//        for (DropModel dropModel : dropModels) {
//            float result = new Random().nextFloat(1f + dropModel.getRate());
//            if (result > 1f) {
//                for (int itemId : dropModel.getDrop()) {
//                    ItemTile item = getGameScreen().tileFactory.makeItemTale(itemId);
//                    item.setPosition(getPosition());
//                    getGameScreen().itemList.add(item);
//                }
//            }
//        }
//    }
//
//    public Character getPlayer() {
//        return character;
//    }
}
