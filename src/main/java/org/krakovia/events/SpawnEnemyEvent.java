package org.krakovia.events;

import com.badlogic.gdx.math.Rectangle;
import org.krakovia.GameScreen;
import org.krakovia.entity.enemy.Enemy;
import org.krakovia.entity.enemy.EnemyMapModel;
import org.krakovia.entity.enemy.EnemyMapWrapper;
import org.krakovia.entity.enemy.EnemyTemplateModel;

public class SpawnEnemyEvent implements GameEvent {

    private final Enemy ENEMY;

    public SpawnEnemyEvent(Enemy enemy) {
        this.ENEMY = enemy;
    }

    @Override
    public void execute(GameScreen gameScreen) {
        EnemyTemplateModel enemyTemplateModel = gameScreen.getEnemyTemplateModels().get(ENEMY.getTemplateId());
        EnemyMapModel enemyMapModel = gameScreen.getEnemyMapModels().get(ENEMY.getId());

        float cX = ENEMY.getPosition().x + enemyTemplateModel.getBoxLeftX();
        float cY = ENEMY.getPosition().y + enemyTemplateModel.getDownBoxY();

        Rectangle collisionBox = new Rectangle(cX, cY, enemyTemplateModel.getBoxRightX(), enemyTemplateModel.getUpBoxY());

        ENEMY.montTexture(enemyTemplateModel.getTexture());
        ENEMY.setCollisionBox(collisionBox);
        ENEMY.setEntityType(enemyTemplateModel.getType());
        ENEMY.setName(enemyMapModel.getName());
        gameScreen.spawnEnemy(ENEMY);
    }
}
