package org.krakovia.skill;

public class SkillData {
    private final int version;
    private final SkillModel[] skill;

    public SkillData(int version, SkillModel[] skill) {
        this.version = version;
        this.skill = skill;
    }

    public int getVersion() {
        return version;
    }

    public SkillModel[] getSkill() {
        return skill;
    }

    public SkillModel getSkillById(int skillId) {
        for (SkillModel skill : skill) {
            if (skill.getId() == skillId)
                return skill;
        }
        return null;
    }

}
