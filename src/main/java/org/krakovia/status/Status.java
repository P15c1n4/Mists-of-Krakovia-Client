//package org.krakovia.status;
//
//import org.krakovia.entity.Entity;
//
//public class Status {
//
//    public void updateHp(Entity entity, int hp, int maxHp){
//        entity.setMaxHp(maxHp);
//
//        if(entity.getHp() + hp >= maxHp) {
//            entity.setHp(entity.getMaxHp());
//            return;
//        }
//
//        entity.setHp(entity.getHp() + hp);
//    }
//
//    public void updateMp(Entity entity, int mp, int maxMp){
//        entity.setMaxMp(maxMp);
//
//        if(entity.getMp() + mp >= maxMp) {
//            entity.setHp(entity.getMaxMp());
//            return;
//        }
//
//        entity.setMp(entity.getMp() + mp);
//    }
//
//}
