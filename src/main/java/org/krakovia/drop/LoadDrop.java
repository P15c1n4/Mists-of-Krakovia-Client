package org.krakovia.drop;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.google.gson.Gson;

public class LoadDrop {

    private Gson gson;

    public LoadDrop() {
        this.gson = new Gson();
    }

    public DropData loadDropData() {
        FileHandle file = Gdx.files.internal("dataSheet/drop.json");
        return gson.fromJson(file.readString(), DropData.class);
    }
}
