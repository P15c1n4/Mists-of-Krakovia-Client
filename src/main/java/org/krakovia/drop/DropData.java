package org.krakovia.drop;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class DropData {
    private final int version;

    @SerializedName("drops_packs")
    private final ArrayList<DropPackModel> dropsPacks;

    public DropData(int version, ArrayList<DropPackModel> dropsPacks) {
        this.version = version;
        this.dropsPacks = dropsPacks;
    }

    public int getVersion() {
        return version;
    }

    public ArrayList<DropPackModel> getDropsPacks() {
        return dropsPacks;
    }

    public DropPackModel getDropPackModelById(int id) {
        for(DropPackModel dropPackModel : dropsPacks){
            if(dropPackModel.getId() == id) return dropPackModel;
        }
        return null;
    }
}
