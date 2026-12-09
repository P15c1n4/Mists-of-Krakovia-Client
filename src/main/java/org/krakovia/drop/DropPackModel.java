package org.krakovia.drop;

public class DropPackModel {
    private final int id;
    private final DropModel[] packs;

    public DropPackModel(int id, DropModel[] packs) {
        this.id = id;
        this.packs = packs;
    }

    public int getId() {
        return id;
    }

    public DropModel[] getPacks() {
        return packs;
    }
}
