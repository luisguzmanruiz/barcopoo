package models;

public class Dimension {

    private float horizontal;
    private float vertical;

    public Dimension(float horizontal, float vertical){
        this.horizontal = horizontal;
        this.vertical = vertical;
    }

    public float getHorizontal(){ return horizontal; }
    public float getVertical(){ return vertical; }

    public void setHorizontal(float horizontal){ this.horizontal = horizontal; }
    public void setVertical(float vertical){ this.vertical = vertical; }
}