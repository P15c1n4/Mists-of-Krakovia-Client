//package org.krakovia;
//
//import org.krakovia.entity.Entity;
//import org.krakovia.entity.enemy.Enemy;
//import org.krakovia.entity.enemy.EnemyBoss;
//import org.krakovia.entity.player.Character;
//
//public class Aggro {
//    private GameScreen gameScreen;
//
//    public Aggro(GameScreen gameScreen) {
//        this.gameScreen = gameScreen;
//    }
//
//    public boolean checkDistance(Entity entity1, Entity entity2, double distance){
//        double dx = entity2.getPosition().x - entity1.getPosition().x;
//        double dy = entity2.getPosition().y - entity1.getPosition().y;
//        return Math.sqrt(dx * dx + dy * dy) > distance;
//    }
//
//    public Character checkAggro(Enemy enemy){
//        if (gameScreen.player.checkCollision(enemy.getAggroBox())) return gameScreen.player;
//        return null;
//    }
//    public Character checkAggro(EnemyBoss EnemyBoss){
//        if (gameScreen.player.checkCollision(EnemyBoss.getAggroBox())) return gameScreen.player;
//        return null;
//    }
//}
