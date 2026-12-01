package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.utils.Utils;
import jdk.jshell.execution.Util;

import java.util.Random;

public class Barco {
    private int fila;
    private int columna;
    private boolean esVertical;
    private int longitud;
    private int vidas;
    private String color;

    public Barco(int fila, int columna, boolean esVertical, int longitud, int vidas, String color) {
        this.fila = fila;
        this.columna = columna;
        this.esVertical = esVertical;
        this.longitud = longitud;

        if (longitud < Utils.LONG_MIN_BARCO) {
            this.longitud = Utils.LONG_MIN_BARCO;
        }
        if (longitud > Utils.LONG_MAX_BARCO) {
            this.longitud = Utils.LONG_MAX_BARCO;
        }

        this.vidas = vidas;
        this.color = color;
    }

    public Barco() {
        Random generador = new Random();
        this.fila = generador.nextInt(0, Utils.ALTURA_TABLERO);
        this.columna = generador.nextInt(0, Utils.ANCHURA_TABLERO);

        if (generador.nextInt(0,2) == 0) {
            this.esVertical = true;
        } else {
            this.esVertical = false;
        }

        this.longitud = generador.nextInt(Utils.LONG_MIN_BARCO, Utils.LONG_MAX_BARCO + 1);
        this.vidas = Utils.VIDAS_BARCO;

        int numAleatorio = generador.nextInt(0,4);

        switch (numAleatorio) {
            case 0: this.color = Utils.ROJO; break;
            case 1: this.color = Utils.AMARILLO; break;
            case 2: this.color = Utils.CIAN; break;
            case 3: this.color = Utils.MAGENTA; break;
            case 4: this.color = Utils.VERDE; break;
        }
    }

    @Override
    public String toString() {
        return this.color + "Barco: {" +
                "fila: " + fila +
                ", columna: " + columna +
                ", esVertical: " + esVertical +
                ", longitud: " + longitud +
                ", vidas: " + vidas +
                '}' + Utils.RESET;
    }
}
