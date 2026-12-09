//package org.krakovia.entity.enemy.script;
//
//import com.badlogic.gdx.math.Vector2;
//import org.krakovia.ClanEnum;
//import org.krakovia.entity.enemy.EnemyBoss;
//import org.krakovia.entity.player.Character;
//import org.krakovia.skill.SkillModel;
//import org.krakovia.skill.SpellCast;
//
//import java.util.HashMap;
//import java.util.Random;
//
//public class IaAlienBoss {
//    private final HashMap<Integer, Long> skillCoolDown = new HashMap<>();
//    private final EnemyBoss enemyBoss;
//    private final SpellCast spellCast;
//    private long lastSkillTime;
//
//    public IaAlienBoss(EnemyBoss enemyBoss, SpellCast spellCast) {
//        this.enemyBoss = enemyBoss;
//        this.spellCast = spellCast;
//    }
//
//
//    public void iaCheck() {
//        if(lastSkillTime != 0 && lastSkillTime > System.currentTimeMillis()) return;
//
//        int roll = new Random().nextInt(100);
//
//        if(roll <= 10) {
//            Long coolDown = skillCoolDown.get(16);
//            if (coolDown != null){
//                if(coolDown > System.currentTimeMillis()) return;
//            }
//            if(!enemyBoss.isHunting() || enemyBoss.isLock()) return;
//            cage();
//
//        }else if (roll <= 20) {
//            Long coolDown = skillCoolDown.get(14);
//            ClanEnum skillClan = ClanEnum.SKILL_ENEMY;
//
//
//            if (coolDown != null){
//                if(coolDown > System.currentTimeMillis()) return;
//            }
//
//            Character character = enemyBoss.getPlayer();
//            if(character == null) return;
//
//            if(!enemyBoss.getGameScreen().aggro.checkDistance(enemyBoss, character, 64f)){
//                orbClose(skillClan);
//            }
//            else if(!enemyBoss.getGameScreen().aggro.checkDistance(enemyBoss, character, 96f)){
//                orbRange(skillClan);
//            }
//
//        }else if (roll <= 70){
//            Long coolDown = skillCoolDown.get(15);
//            if (coolDown != null){
//                if(coolDown > System.currentTimeMillis()) return;
//            }
//            if(!enemyBoss.isHunting() || enemyBoss.isLock()) return;
//
//            orbProjectile();
//        }
//
//        lastSkillTime = System.currentTimeMillis() + 3000;
//    }
//
//    private void orbProjectile() {
//        spellCast.entitySpawnSpell(enemyBoss, 15);
//        SkillModel skillModel = spellCast.getSkillModel(15);
//
//        skillCoolDown.put(15, System.currentTimeMillis() + skillModel.getCooldown());
//    }
//
//    private void orbRange(ClanEnum skillClan){
//        Vector2 bossPos = enemyBoss.getPosition();
//        SkillModel skillModel = spellCast.getSkillModel(14);
//
//        spellCast.spawnSpell(14, skillClan, bossPos.x - 64f, bossPos.y);
//        spellCast.spawnSpell(14, skillClan, bossPos.x - 64f, bossPos.y + 64f);
//        spellCast.spawnSpell(14, skillClan,  bossPos.x, bossPos.y + 64f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x + 64f, bossPos.y + 64f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x + 64f, bossPos.y);
//        spellCast.spawnSpell(14, skillClan,  bossPos.x + 64f, bossPos.y - 64f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x + 64f, bossPos.y - 64f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x + 64f, bossPos.y - 128f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x, bossPos.y - 96f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x - 64f, bossPos.y -64);
//        spellCast.spawnSpell(14, skillClan, bossPos.x - 64f, bossPos.y -128f);
//
//        skillCoolDown.put(14, System.currentTimeMillis() + skillModel.getCooldown());
//        enemyBoss.setLockTimer(System.currentTimeMillis() + skillModel.getTimeToLive());
//        enemyBoss.setLock(true);
//    }
//    private void orbClose(ClanEnum skillClan){
//        Vector2 bossPos = enemyBoss.getPosition();
//        SkillModel skillModel = spellCast.getSkillModel(14);
//
//        spellCast.spawnSpell(14, skillClan, bossPos.x - 32f, bossPos.y);
//        spellCast.spawnSpell(14, skillClan, bossPos.x - 32f, bossPos.y + 32f);
//        spellCast.spawnSpell(14, skillClan,  bossPos.x, bossPos.y + 32f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x + 32f, bossPos.y + 32f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x + 32f, bossPos.y);
//        spellCast.spawnSpell(14, skillClan,  bossPos.x + 32f, bossPos.y - 32f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x + 32f, bossPos.y - 64f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x + 32f, bossPos.y - 96f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x, bossPos.y - 96f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x - 32f, bossPos.y -32f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x - 32f, bossPos.y -64f);
//        spellCast.spawnSpell(14, skillClan, bossPos.x - 32f, bossPos.y -96f);
//
//        skillCoolDown.put(14, System.currentTimeMillis() + skillModel.getCooldown());
//        enemyBoss.setLockTimer(System.currentTimeMillis() + skillModel.getTimeToLive());
//        enemyBoss.setLock(true);
//    }
//
//    private void cage(){
//        Vector2 playerPos = enemyBoss.getPlayer().getPosition();
//        SkillModel skillModel = spellCast.getSkillModel(16);
//
//        spellCast.spawnSpell(16, ClanEnum.SKILL_ENEMY, playerPos.x, playerPos.y);
//
//        skillCoolDown.put(16, System.currentTimeMillis() + skillModel.getCooldown());
//        enemyBoss.setLockTimer(System.currentTimeMillis() + skillModel.getTimeToLive());
//        enemyBoss.setLock(true);
//
//    }
//}
