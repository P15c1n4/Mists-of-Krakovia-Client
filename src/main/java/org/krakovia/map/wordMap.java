package org.krakovia.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import org.krakovia.entity.enemy.EnemyMapModel;
import org.krakovia.entity.enemy.EnemyTemplateModel;
import org.krakovia.map.tile.Tile;
import org.krakovia.map.tile.TileFactory;

public class wordMap {
    private java.util.Map<Short,EnemyMapModel> enemyMapModels;
    private java.util.Map<Short , EnemyTemplateModel> enemyTemplateModels;

    private byte id;
    private final Tile[][] tiles;
    private final int TILE_SIZE = 32;
    private final int width;
    private final int height;
    private final TileFactory tileFactory;
    private MapExtraData mapExtraData;

    public wordMap() {
        tileFactory = new TileFactory();
        tiles = null;
        width = 0;
        height = 0;
    }

    public wordMap(byte id, String path) {
        this.id = id;

        tileFactory = new TileFactory();

        FileHandle file = Gdx.files.internal(path);
        String[] lines = file.readString().split("\n");

        height = lines.length;
        width = lines[0].trim().split(" ").length;
        tiles = new Tile[height][width];

        for (int y = 0; y < height; y++) {
            String[] tokens = lines[y].trim().split(" ");

            for (int x = 0; x < width; x++) {
                int tileId = Integer.parseInt(tokens[x]);
                tiles[y][x] = tileFactory.makeTale(tileId);
                tiles[y][x].setPosition(new Vector2(x * TILE_SIZE, y * TILE_SIZE));
            }
        }
    }

    public void render(SpriteBatch batch, float delta) {
        batch.begin();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Tile tile = tiles[y][x];
                if (tile != null) {
                    tile.update(delta);
                    tile.render(batch, x * TILE_SIZE, (height - 1 - y) * TILE_SIZE);
                }
            }
        }
        batch.end();
    }

    public Tile getMapTile(int x, int y) {
        int revertValueY = (tiles.length - 1) - y;

        if(revertValueY < 0 || revertValueY >= height || x < 0 || x >= width){
            return null;
        }

        return tiles[revertValueY][x];
    }

    public void disposeMapTile(int x, int y) {
        Tile tile = getMapTile(x, y);
        tile.dispose();
    }

    public void dispose() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                tiles[i][j].dispose();
            }
        }
    }

    public byte getId() {
        return id;
    }

    public void setId(byte id) {
        this.id = id;
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    public MapExtraData getTeleportModel() {
        return mapExtraData;
    }

    public void setTeleportModel(MapExtraData mapExtraData) {
        this.mapExtraData = mapExtraData;
    }

    public EnemyMapModel[] getEnemyList(){
        return mapExtraData.getEnemy_list();
    }
}
