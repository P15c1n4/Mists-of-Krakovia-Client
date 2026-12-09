package org.krakovia.skill;

import org.krakovia.entity.Character;
import org.krakovia.entity.player.UserCharacter;

public class SpellCast {

    public SpellCast() {
    }

    public void playerSpawnSpell(UserCharacter player, int spellId){
        if(!player.checkIfKnowSkill(spellId)) return;
        if(!player.checkIfSkillOnCoolDown(spellId)) return;

        //TODO: ENVIAR REQUEST PARA O SERVIDOR (SERVER-SIDE, TEM Q FAZER CLIENT DEPOIS)

//        SkillModel skillModel= skillData.getSkillById(spellId);
//        skillModel.setClan(ClanEnum.SKILL_ALLY);
//
//        SkillTile skill = tileFactory.makeSkillTale(skillModel);
//        skill.setDamage(skillModel.getDamage());
//
//        int playerDirection = player.getDirection();
//        Vector2 playerPosition = player.getPosition();
//
//        Vector2 newSkillPosition = new Vector2();
//
//        switch (playerDirection){
//            case 0:
//                newSkillPosition.x = playerPosition.x;
//                newSkillPosition.y = (playerPosition.y + skillModel.getRange());
//                break;
//            case 1:
//                newSkillPosition.x = playerPosition.x + skillModel.getRange();
//                newSkillPosition.y = playerPosition.y;
//                break;
//            case 2:
//                newSkillPosition.x = playerPosition.x;
//                newSkillPosition.y = playerPosition.y - skillModel.getRange();
//                break;
//            case 3:
//                newSkillPosition.x = playerPosition.x - skillModel.getRange();
//                newSkillPosition.y = playerPosition.y;
//                break;
//        }
//
//        skill.setPosition(newSkillPosition);
//        skillAlive.add(skill.get);
//        player.setSkillOnCoolDown(skillModel.getId(), skillModel.getCooldown());

    }

//    public void entitySpawnSpell(Entity entity, int spellId){
//        SkillModel skillModel = skillData.getSkillById(spellId);
//        skillModel.setClan(ClanEnum.SKILL_ENEMY);
//
//        SkillTile object = tileFactory.makeSkillTale(skillModel);
//
//        object.setClan(skillModel.getClan());
//        object.setDamage(skillModel.getDamage());
//
//        int objectDirection = entity.getDirection();
//
//        object.setDirection(objectDirection);
//
//        Vector2 objectPosition = new Vector2(entity.getPosition().x, entity.getPosition().y);
//
//        if(skillModel.getRange() > 0){
//            switch (objectDirection){
//                case 0:
//                    objectPosition.x = entity.getPosition().x;
//                    objectPosition.y = (entity.getPosition().y + skillModel.getRange());
//                    break;
//                case 1:
//                    objectPosition.x = entity.getPosition().x + skillModel.getRange();
//                    objectPosition.y = entity.getPosition().y;
//                    break;
//                case 2:
//                    objectPosition.x = entity.getPosition().x;
//                    objectPosition.y = entity.getPosition().y - skillModel.getRange();
//                    break;
//                case 3:
//                    objectPosition.x = entity.getPosition().x - skillModel.getRange();
//                    objectPosition.y = entity.getPosition().y;
//                    break;
//            }
//        }
//
//        object.setPosition(objectPosition);
//
//        gameScreen.skillAlive.add(object);
//    }

//    public void spawnSpell(int spellId, ClanEnum clanEnum, float x, float y){
//        SkillModel skillModel = skillData.getSkillById(spellId);
//        skillModel.setClan(clanEnum);
//
//        SkillTile object = tileFactory.makeSkillTale(skillModel);
//        object.setPosition(new Vector2(x, y));
//
//        gameScreen.skillAlive.add(object);
//    }

//    public SkillModel getSkillModel(int spellId){
//        return skillData.getSkillById(spellId);
//    }
}
