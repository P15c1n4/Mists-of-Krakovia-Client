package org.krakovia;

import org.krakovia.entity.Entity;
import org.krakovia.map.wordMap;
import org.krakovia.map.tile.Tile;


public class CollisionCheck {
    //private final GameScreen gameScreen;
    private final int TILE_SIZE = 32;

    //private final LoadMap loadMap;

    public CollisionCheck() {
        //this.gameScreen = gameScreen;
        //this.loadMap = loadMap;
    }

//    TODO: LEGADO? TEM QUE VERIRIFICAR.
//    public boolean checkCollision(Entity entity, float delta, int newDirection) {
//        int oldDirection = entity.getDirection();
//
//        entity.setDirection(newDirection);
//        boolean result = checkCollision(entity, delta);
//        entity.setDirection(oldDirection);
//
//        return result;
//
//    }

    public boolean checkMapCollision(wordMap wordMap, Entity entity, float delta) {
        return checkMapCollision(wordMap, entity, entity.getDirection(),delta);
    }

    public boolean checkMapCollision(wordMap wordMap, Entity entity, int direction, float delta) {
        float collisionBoxMarginLeft = (TILE_SIZE - entity.getCollisionBox().width) / 2;

        int entityLeftWorldX = (int) (entity.getPosition().x + collisionBoxMarginLeft);
        int entityRightWorldX = (int) (entity.getPosition().x + collisionBoxMarginLeft + entity.getCollisionBox().width);

        //TODO: 0 É A CAIXA DE COLISÃO Q NÃO TEM VALOR Y INFERIOR, MAS NÃO PODE SER IGUAL A (collisionBoxMarginLeft) POR ELE DIVIDE IGUALMENTE E 20 Q É A ALTURA N DIVIDE IGUALMENTE CUPIM DE BYTE DO CARALHO!
        int entityDownWorldY =  (int) (entity.getPosition().y + 0);
        int entityTopWorldY =  (int) (entity.getPosition().y + 0 + entity.getCollisionBox().height);

        int entityLeftCol = entityLeftWorldX / TILE_SIZE;
        int entityRightCol = entityRightWorldX / TILE_SIZE;
        int entityTopRow = entityTopWorldY / TILE_SIZE;
        int entityDownRow = entityDownWorldY / TILE_SIZE;

        Tile tile1;
        Tile tile2;

        switch (direction){
            //UP
            case 0:
                entityTopRow = (int) (entityTopWorldY + entity.getSpeed() * delta) / TILE_SIZE;
                tile1 = wordMap.getMapTile(entityLeftCol, entityTopRow);
                tile2 = wordMap.getMapTile(entityRightCol, entityTopRow);

                if(tile1 == null || tile2 == null) return false;
                //if(checkTeleport(entity, tile1,tile2)) return true;

                return tile1.isSolid() || tile2.isSolid();

            //RIGHT
            case 1:
                entityRightCol = (int) (entityRightWorldX + entity.getSpeed() * delta) / TILE_SIZE;
                tile1 = wordMap.getMapTile(entityRightCol, entityTopRow);
                tile2 =  wordMap.getMapTile(entityRightCol, entityDownRow);

                if(tile1 == null || tile2 == null) return false;
                //if(checkTeleport(entity, tile1,tile2)) return true;

                return tile1.isSolid() || tile2.isSolid();

            //LEFT
            case 2:
                entityDownRow = (int) (entityDownWorldY - entity.getSpeed() * delta) / TILE_SIZE;
                tile1 = wordMap.getMapTile(entityLeftCol, entityDownRow);
                tile2 =  wordMap.getMapTile(entityRightCol, entityDownRow);

                if(tile1 == null || tile2 == null) return false;
                //if(checkTeleport(entity, tile1,tile2)) return true;

                return tile1.isSolid() || tile2.isSolid();

            //RIGHT
            case 3:
                entityLeftCol = (int) (entityLeftWorldX - entity.getSpeed() * delta) / TILE_SIZE;
                tile1 = wordMap.getMapTile(entityLeftCol, entityTopRow);
                tile2 =  wordMap.getMapTile(entityLeftCol, entityDownRow);

                if(tile1 == null || tile2 == null) return false;
                //if(checkTeleport(entity, tile1,tile2)) return true;

                return tile1.isSolid() || tile2.isSolid();
        }

        return false;
    }

//    private boolean checkTeleport(Entity entity, Tile tile1, Tile tile2) {
//        if(entity.getEntityType() != EntityType.PLAYER) return false;
//        //System.out.println("tile1: X" + tile1.getPosition().x / 32 + "\ntile1: Y" + tile1.getPosition().y / 32);
//        //System.out.println("tile1: X" + tile2.getPosition().x / 32 + "\ntile1: Y" + tile2.getPosition().y / 32);
//
//        if (tile1.getType() == TileType.TELEPORT || tile2.getType() == TileType.TELEPORT) {
//            MapExtraData MapExtraData;
//
//            if (tile1.getType() == TileType.TELEPORT) {
//                MapExtraData = gameScreen.map.getTeleportModel();
//                TeleportDataModel teleportDataModel = MapExtraData.isTeleport(tile1.getPosition());
//
//                if(teleportDataModel != null){
//                    loadMap.loadMap(teleportDataModel.getDest_map());
//                    loadMap.instantTeleport(entity, teleportDataModel.getDest_x(), teleportDataModel.getDest_y());
//                    return true;
//                }
//
//            }else{
//                MapExtraData = gameScreen.map.getTeleportModel();
//                TeleportDataModel teleportDataModel = MapExtraData.isTeleport(tile2.getPosition());
//
//                if(teleportDataModel != null) {
//                    loadMap.loadMap(teleportDataModel.getDest_map());
//                    loadMap.instantTeleport(entity, teleportDataModel.getDest_x(), teleportDataModel.getDest_y());
//                    return true;
//                }
//            }
//        }
//
//        return false;
//    }
}
