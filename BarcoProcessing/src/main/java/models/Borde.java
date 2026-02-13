package models;

public class Borde {

    private float grosor;
    private int color;

    public Borde(float grosor, int color){
        this.grosor = grosor;
        this.color = color;
    }

    public float getGrosor(){ return grosor; }
    public int getColor(){ return color; }
}