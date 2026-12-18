package com.practica;

public class Zoologico {

    public String nombreZoo;
    public String localidadZoo;
    public int cantidadZonas;
    public int capacidadPorZona;

    // Definimos una matriz, siendo las filas la cantidad de zonas y las columnas la capacidad por zona
    public Animal[][] zonas;

    // Definimos un Array que guarda cuántos animales hay actualmente en cada zona
    public int[] contadoresZona;

    public Zoologico(String nombreZoo, String localidadZoo, int cantidadZonas, int capacidadPorZona) {
        this.nombreZoo = nombreZoo;
        this.localidadZoo = localidadZoo;
        this.cantidadZonas = cantidadZonas;
        this.capacidadPorZona = capacidadPorZona;

        // Creamos la matriz con las filas (zonas) y columnas (capacidad) indicadas:
        this.zonas = new Animal[cantidadZonas][capacidadPorZona];
        // Creamos un contador para cada zona (inician en 0 automáticamente):
        this.contadoresZona = new int[cantidadZonas];
    }
}


