//package org.krakovia.status;
//
//import org.krakovia.ClanEnum;
//import org.krakovia.entity.Entity;
//import org.krakovia.entity.enemy.Enemy;
//import org.krakovia.entity.enemy.EnemyBoss;
//import org.krakovia.entity.player.Character;
//import org.krakovia.map.tile.SkillTile;
//
//import java.util.ArrayList;
//
//public class Damage {
//
//    public Damage() {
//    }
//
//
//    private void spellDamage(Entity entity, SkillTile skillTile) {
//        if (entity.checkCollision(skillTile.getCollisionBox()) && !entity.isInvincible()) {
//            entity.setDamage(skillTile.getDamage());
//        }
//    }
//    public void spellDamage(Character character, ArrayList<SkillTile> skillTiles) {
//        for (SkillTile skillTile : skillTiles) {
//            if(skillTile.getClan() == ClanEnum.SKILL_ENEMY) spellDamage(character, skillTile);
//        }
//    }
//    public void spellDamage(Enemy enemy, ArrayList<SkillTile> skillTiles) {
//        for (SkillTile skillTile : skillTiles) {
//            if(skillTile.getClan() == ClanEnum.SKILL_ALLY) spellDamage(enemy, skillTile);
//        }
//    }
//    public void spellDamage(EnemyBoss enemy, ArrayList<SkillTile> skillTiles) {
//        for (SkillTile skillTile : skillTiles) {
//            if(skillTile.getClan() == ClanEnum.SKILL_ALLY) spellDamage(enemy, skillTile);
//        }
//    }
//}