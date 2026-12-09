package org.krakovia.entity.enemy;

import com.google.gson.annotations.SerializedName;

import java.util.Map;

public class EnemyTemplateWrapper {

    private float version;

    @SerializedName("enemy_templates")
    private Map<Short, EnemyTemplateModel> EnemyTemplateModels;

    public EnemyTemplateWrapper() {
    }

    public float getVersion() {
        return version;
    }

    public void setVersion(float version) {
        this.version = version;
    }

    public Map<Short, EnemyTemplateModel> getEnemyTemplateModels() {
        return EnemyTemplateModels;
    }

    public void setEnemyTemplateModels(Map<Short, EnemyTemplateModel> enemyTemplateModels) {
        EnemyTemplateModels = enemyTemplateModels;
    }

}
