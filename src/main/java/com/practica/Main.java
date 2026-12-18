package com.practica;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        // Pureba de actualización GitHub

        // Ingresamos los datos del zoologico:
        String nombreZoo = JOptionPane.showInputDialog(null, "Ingrese el nombre del Zoo:");
        String localidadZoo = JOptionPane.showInputDialog(null, "Ingrese la localidad del Zoo:");

        // Solicitamos una cantidad de zonas (1 a 4):
        int cantidadZonas = 0;
        boolean zonasCorrectas = true;
        while (zonasCorrectas) {
            try {
                cantidadZonas = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "Ingrese la cantidad de zonas que tendrá el Zoo (1-4):"));
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(null, "Valor incorrecto!");
                continue;
            }
            // Podrá tener máximo 4 zonas
            if (cantidadZonas >= 1 && cantidadZonas <= 4) {
                zonasCorrectas = false;
            } else {
                JOptionPane.showMessageDialog(null, "Error, la cantidad de zonas debe ser entre 1 y 4!");
            }
        }

        // Solicitamos la capacidad máxima por cada zona:
        int capacidadPorZona = 0;
        boolean capacidadCorrecta = true;
        while (capacidadCorrecta) {
            try {
                capacidadPorZona = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "Ingrese la capacidad máxima de animales por zona:"));
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(null, "Valor incorrecto!");
                continue;
            }

            if (capacidadPorZona > 0) {
                // Creamos el Zoologico pasándole la cantidad de zonas y la capacidad por cada zona:
                Zoologico miZoologico = new Zoologico(nombreZoo, localidadZoo, cantidadZonas, capacidadPorZona);

                // Creamos el objeto de tipo InterfazUsuario, el cuál trabajará con el zoologico antes creado
                InterfazUsuario interfaz = new InterfazUsuario(miZoologico);
                interfaz.mostrarMenu();
                capacidadCorrecta = false;
            } else {
                JOptionPane.showMessageDialog(null, "Error, la capacidad por zona debe ser un número positivo!");
            }
        }
    }
}
