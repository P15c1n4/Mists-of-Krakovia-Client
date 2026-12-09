package org.krakovia.map;

import com.badlogic.gdx.math.Vector2;
import org.krakovia.entity.enemy.EnemyMapModel;
import org.krakovia.teleport.TeleportDataModel;

public class MapExtraData {

    private int id;
    private TeleportDataModel[]  teleport_data;
    private EnemyMapModel[] enemy_list;

    public MapExtraData() {
    }

    public MapExtraData(int id, TeleportDataModel[] teleport_data, EnemyMapModel[] enemy_list) {
        this.id = id;
        this.teleport_data = teleport_data;
        this.enemy_list = enemy_list;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public TeleportDataModel[] getTeleport_data() {
        return teleport_data;
    }

    public void setTeleport_data(TeleportDataModel[] teleport_data) {
        this.teleport_data = teleport_data;
    }

    public TeleportDataModel isTeleport(Vector2 position) {
        int newX = (int) position.x / 32;
        int newY = 19 -((int) position.y / 32);

        for(TeleportDataModel teleportDataModel : teleport_data) {
            if(teleportDataModel.getX() == newX && teleportDataModel.getY() == newY) return teleportDataModel;
        }
        return null;
    }

    public EnemyMapModel[] getEnemy_list() {
        return enemy_list;
    }

    public void setEnemy_list(EnemyMapModel[] enemy_list) {
        this.enemy_list = enemy_list;
    }
}
