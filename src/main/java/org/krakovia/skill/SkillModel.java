package org.krakovia.skill;

import com.google.gson.annotations.SerializedName;
import org.krakovia.ClanEnum;

public class SkillModel {
    private final int id;

    @SerializedName("skill_type")
    private final SkillType skillType;
    private final int speed;
    private final int direction;

    private ClanEnum clan;

    public SkillModel(int id, int cooldown, SkillType skillType, int direction, int speed) {

        this.id = id;
        this.skillType = skillType;
        this.direction = direction;
        this.speed = speed;
    }

    public int getId() {
        return id;
    }

    public SkillType getSkillType() {
        return skillType;
    }

    public int getSpeed() {
        return speed;
    }

    public int getDirection() {
        return direction;
    }

    public ClanEnum getClan() {
        return clan;
    }

    public void setClan(ClanEnum clan) {
        this.clan = clan;
    }
}
