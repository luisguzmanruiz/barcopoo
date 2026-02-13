package models;

import processing.core.PApplet;

public abstract class Figura implements InterfaceFiguras {

    protected Posicion posicion;
    protected Dimension dimension;
    protected Borde borde;
    protected int color;

    public Figura(Posicion posicion, Dimension dimension, Borde borde, int color){
        this.posicion = posicion;
        this.dimension = dimension;
        this.borde = borde;
        this.color = color;
    }

    protected void configurar(PApplet p){
        p.strokeWeight(borde.getGrosor());
        p.stroke(borde.getColor());
        p.fill(color);
    }

    public void setColor(int r, int g, int b){
        this.color = (r << 16) | (g << 8) | b;
    }

    public Posicion getPosicion(){ return posicion; }
    public Dimension getDimension(){ return dimension; }
}