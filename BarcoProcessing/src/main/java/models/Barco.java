package models;

import java.util.ArrayList;
import processing.core.PApplet;

public class Barco {

    private ArrayList<Figura> partes;
    private float direccionX = 0;
    private float direccionY = 0;

    public Barco(float x, float y){

        partes = new ArrayList<>();

        // 🔶 Base del barco (café)
        partes.add(new Caja(
                new Posicion(x, y),
                new Dimension(220, 60),
                new Borde(2, 0),
                0x8B4513
        ));

        // 🔷 Cabina blanca
        partes.add(new Caja(
                new Posicion(x + 70, y - 50),
                new Dimension(80, 50),
                new Borde(2, 0),
                0xFFFFFF
        ));

        // 🟫 Chimenea
        partes.add(new Caja(
                new Posicion(x + 100, y - 100),
                new Dimension(20, 50),
                new Borde(1, 0),
                0x333333
        ));

        // 💨 Vapor 1
        partes.add(new Elipse(
                new Posicion(x + 110, y - 120),
                new Dimension(25, 25),
                new Borde(1, 0),
                0xDDDDDD
        ));

        // 💨 Vapor 2
        partes.add(new Elipse(
                new Posicion(x + 125, y - 150),
                new Dimension(20, 20),
                new Borde(1, 0),
                0xEEEEEE
        ));

        // 💨 Vapor 3
        partes.add(new Elipse(
                new Posicion(x + 140, y - 175),
                new Dimension(15, 15),
                new Borde(1, 0),
                0xFFFFFF
        ));
    }

    public void dibujar(PApplet p){
        for(Figura f : partes){
            f.dibujar(p);
        }
    }

public void mover(int anchoVentana, int altoVentana){

    // Tomamos la base (primer elemento del ArrayList)
    Figura base = partes.get(0);
    Posicion posBase = base.getPosicion();

    float nuevaX = posBase.getX() + direccionX;
    float nuevaY = posBase.getY() + direccionY;

    float anchoBase = 220; // ancho que pusimos en el constructor
    float altoBase = 60;   // alto que pusimos en el constructor

    // 🔒 Limites horizontales
    if(nuevaX >= 0 && nuevaX + anchoBase <= anchoVentana){
        for(Figura f : partes){
            Posicion p = f.getPosicion();
            p.setX(p.getX() + direccionX);
        }
    }

    // 🔒 Limites verticales
    if(nuevaY >= 0 && nuevaY + altoBase <= altoVentana){
        for(Figura f : partes){
            Posicion p = f.getPosicion();
            p.setY(p.getY() + direccionY);
        }
    }
}

    public void setDireccion(float dx, float dy){
        direccionX = dx;
        direccionY = dy;
    }

    public void setColor(int r, int g, int b){
        for(Figura f : partes){
            f.setColor(r, g, b);
        }
    }
}