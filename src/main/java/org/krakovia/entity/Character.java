package org.krakovia.entity;


public class Character extends Entity {

    public Character() {
        super(0);
    }

    public Character(long globalId) {
        super(globalId);
    }

    public void resetTextureStep() {
        setTextureStep(0);

    }


}
