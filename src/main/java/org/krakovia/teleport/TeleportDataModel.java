package org.krakovia.teleport;


public class TeleportDataModel {
    private int x;
    private int y;

    private int dest_map;
    private int dest_x;
    private int dest_y;

    public TeleportDataModel() {
    }

    public TeleportDataModel(int x, int y, int dest_map, int dest_x, int dest_y) {
        this.x = x;
        this.y = y;
        this.dest_map = dest_map;
        this.dest_x = dest_x;
        this.dest_y = dest_y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getDest_map() {
        return dest_map;
    }

    public void setDest_map(int dest_map) {
        this.dest_map = dest_map;
    }

    public int getDest_x() {
        return dest_x;
    }

    public void setDest_x(int dest_x) {
        this.dest_x = dest_x;
    }

    public int getDest_y() {
        return dest_y;
    }

    public void setDest_y(int dest_y) {
        this.dest_y = dest_y;
    }
}
