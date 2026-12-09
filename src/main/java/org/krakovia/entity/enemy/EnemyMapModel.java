package org.krakovia.entity.enemy;

import com.google.gson.annotations.SerializedName;

public class EnemyMapModel {

    private short id;
    private String name;
    @SerializedName("template_id")
    private short templateId;

    public EnemyMapModel() {
    }

    public short getId() {
        return id;
    }

    public void setId(short id) {
        this.id = id;
    }

    public short getTemplateId() {
        return templateId;
    }

    public void setTemplateId(short templateId) {
        this.templateId = templateId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
