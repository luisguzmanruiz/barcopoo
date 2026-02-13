package main;

import processing.core.PApplet;
import models.Barco;

public class NuevoPoo extends PApplet {

    // 🔹 Declaración global del barco
    private Barco barco;

    public static void main(String[] args) {
        PApplet.main("main.NuevoPoo");
    }

    @Override
    public void settings() {
        size(800, 600);
    }

    @Override
    public void setup() {
        // 🔹 Inicializamos el barco
        barco = new Barco(300, 400);
    }

    @Override
    public void draw() {

        background(135, 206, 250); // cielo

        fill(0, 119, 190);
        rect(0, height/2, width, height/2); // agua

        barco.mover(width, height);
        barco.dibujar(this);
    }

    @Override
    public void keyPressed() {

        if (keyCode == LEFT) {
            barco.setDireccion(-3, 0);
        }

        if (keyCode == RIGHT) {
            barco.setDireccion(3, 0);
        }

        if (keyCode == UP) {
            barco.setDireccion(0, -3);
        }

        if (keyCode == DOWN) {
            barco.setDireccion(0, 3);
        }
    }

    @Override
    public void keyReleased() {
        barco.setDireccion(0, 0);
    }
}