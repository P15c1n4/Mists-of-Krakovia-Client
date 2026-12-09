package org.krakovia.entity.enemy;

import com.google.gson.annotations.SerializedName;
import org.krakovia.entity.EntityType;

public class EnemyTemplateModel {
    @SerializedName("template_id")
    private short templateId;
    private String texture;
    @SerializedName("box_left_x")
    private byte boxLeftX;
    @SerializedName("box_right_x")
    private byte boxRightX;
    @SerializedName("up_box_y")
    private byte upBoxY;
    @SerializedName("down_box_y")
    private byte downBoxY;
    private EntityType type;


    public EnemyTemplateModel() {
    }

    public short getTemplateId() {
        return templateId;
    }

    public void setTemplateId(short templateId) {
        this.templateId = templateId;
    }

    public byte getBoxLeftX() {
        return boxLeftX;
    }

    public void setBoxLeftX(byte boxLeftX) {
        this.boxLeftX = boxLeftX;
    }

    public byte getBoxRightX() {
        return boxRightX;
    }

    public void setBoxRightX(byte boxRightX) {
        this.boxRightX = boxRightX;
    }

    public byte getUpBoxY() {
        return upBoxY;
    }

    public void setUpBoxY(byte upBoxY) {
        this.upBoxY = upBoxY;
    }

    public byte getDownBoxY() {
        return downBoxY;
    }

    public void setDownBoxY(byte downBoxY) {
        this.downBoxY = downBoxY;
    }

    public EntityType getType() {
        return type;
    }

    public void setType(EntityType type) {
        this.type = type;
    }

    public String getTexture() {
        return texture;
    }

    public void setTexture(String texture) {
        this.texture = texture;
    }
}
