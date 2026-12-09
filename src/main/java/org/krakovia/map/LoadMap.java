package org.krakovia.map;

import org.krakovia.entity.enemy.EnemyMapModel;
import org.krakovia.entity.enemy.EnemyMapWrapper;
import org.krakovia.entity.enemy.EnemyTemplateModel;
import org.krakovia.entity.enemy.EnemyTemplateWrapper;
import org.krakovia.utils.UTILS;

import java.util.HashMap;
import java.util.Map;

public class LoadMap {
    private final HashMap<Byte, EnemyMapWrapper> enemyMapWrappers;
    private final EnemyTemplateWrapper enemyTemplateWrapper;

    //TODO: TA FEIA ESSA CLASSE, LOAD MUITO BAGUNÇADO, TUDO MANUAL, HASHMAP DENTRO DE HASHMAP, DA N... REFAZ AI...
    public LoadMap() {
        this.enemyTemplateWrapper = UTILS.loadEnemyTemplateWrapper("enemy/enemy_template.json");

        this.enemyMapWrappers = new HashMap<>();
        EnemyMapWrapper enemyMap1Wrapper = UTILS.loadEnemyMapWrapper("maps/enemy_map_1.json");
        enemyMapWrappers.put(enemyMap1Wrapper.getMapId(), enemyMap1Wrapper);
    }

    public wordMap loadNewMap(byte mapId) {
        switch (mapId) {
            case 2:
                return new wordMap(mapId,"maps/map_2.kmap");

            default:
                return new wordMap(mapId,"maps/map_1.kmap");
        }
    }
    public Map<Short, EnemyMapModel> loadEnemyMapModel(byte mapId){
        return enemyMapWrappers.get(mapId).getEnemyList();
    }
    public Map<Short, EnemyTemplateModel> loadEnemyTemplateModel(){
        return enemyTemplateWrapper.getEnemyTemplateModels();
    }

}
