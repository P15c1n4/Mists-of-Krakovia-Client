package org.krakovia.drop;

public class DropModel {
    private final int id;
    private final float rate;
    private final int[] drop;

    public DropModel(int id, float rate, int[] drop) {
        this.id = id;
        this.rate = rate;
        this.drop = drop;
    }

    public int getId() {
        return id;
    }

    public float getRate() {
        return rate;
    }

    public int[] getDrop() {
        return drop;
    }
}
