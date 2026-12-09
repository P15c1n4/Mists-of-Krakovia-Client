package org.krakovia.entity.player;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import org.krakovia.connection.opcode.OpcodeHandlerSend;
import org.krakovia.entity.Character;
import org.krakovia.entity.EntityType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class UserCharacter extends Character {
    private final List<Integer> SKILLS_LEARNED;
    private final HashMap<Integer, Long> SKILLS_CD;
    private final Vector2 LAST_POSITION;

    private float deltaTextureCount;
    private float deltaPosChangeCount;
    private boolean canSendPos;

    public UserCharacter() {
        super(0);
        this.SKILLS_CD = new HashMap<>();
        this.SKILLS_LEARNED = new ArrayList<>();
        this.LAST_POSITION = new Vector2();

        updateLastPosition();
    }

    public UserCharacter(long globalId) {
        super(globalId);

        this.SKILLS_CD = new HashMap<>();
        this.SKILLS_LEARNED = new ArrayList<>();
        this.LAST_POSITION = new Vector2();

        updateLastPosition();
    }

    @Override
    public void update(float delta) {
        super.update(delta);

        if(canSendPos || !checkLastPosition()) return;

        deltaPosChangeCount += delta;
        if (deltaPosChangeCount > 0.01f){
            deltaPosChangeCount = 0f;
            canSendPos = true;
        }
    }

    public void moveUp(float delta) {
        if (delta > 0.1) return;

        setDirection(0);
        calcTextureStep(delta);

        getPosition().y += getSpeed() * delta;
        getCollisionBox().y = getPosition().y;
    }

    public void moveDown(float delta) {
        if (delta > 0.1) return;
        if(getPosition().y <= 0) return;

        setDirection(2);
        calcTextureStep(delta);

        getPosition().y -= getSpeed() * delta;
        getCollisionBox().y = getPosition().y;

    }

    public void moveLeft(float delta) {
        if (delta > 0.1) return;
        if(getPosition().x <= 0) return;

        setDirection(3);
        calcTextureStep(delta);

        getPosition().x -= getSpeed() * delta;

        float collisionBoxMarginLeft = (32 - getCollisionBox().width) / 2;
        getCollisionBox().x = getPosition().x + getCollisionBox().x + collisionBoxMarginLeft;
    }

    public void moveRight(float delta) {
        if (delta > 0.1) return;
        if(getPosition().x >= 26 * 32) return;

        setDirection(1);
        calcTextureStep(delta);

        getPosition().x += getSpeed() * delta;
        float collisionBoxMarginLeft = (32 - getCollisionBox().width) / 2;
        getCollisionBox().x = getPosition().x + getCollisionBox().x + collisionBoxMarginLeft;
    }

    private void calcTextureStep(float delta) {
        deltaTextureCount += delta;

        if (deltaTextureCount > 0.15) {
            setTextureStep(getTextureStep() + 1);
            if (getTextureStep() > 3) {
                setTextureStep(0);
            }
            deltaTextureCount = 0f;
        }
    }

    public boolean checkIfSkillOnCoolDown(int skillId) {
        Long coolDown = SKILLS_CD.get(skillId);
        if(coolDown == null){
            return false;
        }
        return coolDown > System.currentTimeMillis();
    }

    public void setSkillOnCoolDown(int skillId, int coolDown) {
        SKILLS_CD.put(skillId, System.currentTimeMillis() + coolDown);
    }

    public void learnSkill(int skillId){
        SKILLS_LEARNED.add(skillId);
    }

    public void forgetSkill(int skillId){
        SKILLS_LEARNED.remove(skillId);
    }

    public boolean checkIfKnowSkill(int skillId){
        return SKILLS_LEARNED.contains(skillId);
    }

    public List<Integer> getSKILLS_LEARNED() {
        return SKILLS_LEARNED;
    }

    public void updateLastPosition() {
        this.LAST_POSITION.x = getPosition().x;
        this.LAST_POSITION.y = getPosition().y;
        this.canSendPos = false;
    }
    private boolean checkLastPosition() {
        return ((LAST_POSITION.x != getPosition().x) || (LAST_POSITION.y != getPosition().y));
    }

    public boolean isCanSendPos() {
        return canSendPos;
    }
}
