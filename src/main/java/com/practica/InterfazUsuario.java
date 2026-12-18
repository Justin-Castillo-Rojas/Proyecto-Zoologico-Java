package com.practica;

import javax.swing.JOptionPane;

public class InterfazUsuario {

    Zoologico miZoologico;

    public InterfazUsuario(Zoologico miZoologico) {
        this.miZoologico = miZoologico;
    }

    public void mostrarMenu() {

        boolean continuar = true;

        while (continuar) {
            int eleccion = 0;
            try {
                eleccion = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "---- Menú Principal ----\n" +
                                "1. Agregar Animal\n" +
                                "2. Mover Animal\n" +
                                "3. Eliminar Animal\n" +
                                "4. Buscar Animal\n" +
                                "5. Reporte de Animales\n" +
                                "6. Salir\n" +
                                "Ingrese una opción (1-6):"));
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(null, "Valor incorrecto!");
                continue;
            }

            switch (eleccion) {
                // Caso 1: Ingresar Animal
                case 1:
                    int zona = 0;
                    try {
                        zona = Integer.parseInt(JOptionPane.showInputDialog(null,
                                "Seleccione la Zona (1-" + miZoologico.cantidadZonas + "):"));
                    } catch (NumberFormatException exception) {
                        JOptionPane.showMessageDialog(null, "Valor incorrecto!");
                        continue;
                    }

                    // Validamos que la zona exista dentro de las creadas al inicio:
                    if (zona >= 1 && zona <= miZoologico.cantidadZonas) {
                        // Convertimos la zona en índice para llevar el conteo de animales en esa zona
                        int indiceZona = zona - 1;

                        // Verificamos si esa zona específica tiene espacio disponible:
                        if (miZoologico.contadoresZona[indiceZona] < miZoologico.capacidadPorZona) {
                            String nombre = JOptionPane.showInputDialog(null, "Nombre:");
                            String especie = JOptionPane.showInputDialog(null, "Especie:");
                            int edad = 0;
                            try {
                                edad = Integer.parseInt(JOptionPane.showInputDialog(null, "Edad:"));
                            } catch (NumberFormatException exception) {
                                JOptionPane.showMessageDialog(null, "Valor incorrecto!");
                                continue;
                            }
                            if (edad <= 0) {
                                JOptionPane.showMessageDialog(null, "Error, la edad debe ser un número positivo!");
                                continue;
                            }

                            Animal animal = new Animal(nombre, especie, edad, zona);

                            // Guardamos el animal en la fila [indiceZona] y en la columna [contador]:
                            int contador = miZoologico.contadoresZona[indiceZona];
                            miZoologico.zonas[indiceZona][contador] = animal;
                            miZoologico.contadoresZona[indiceZona]++;

                            JOptionPane.showMessageDialog(null, "Animal agregado con éxito a la Zona " + zona + "!");
                        } else {
                            JOptionPane.showMessageDialog(null, "Error, la Zona " + zona + " está llena!");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Error, las zonas disponibles son (1-" + miZoologico.cantidadZonas + ")");
                    }
                    break;

                // Caso 2: Mover Animal de sitio
                case 2:
                    String nombreMover = JOptionPane.showInputDialog(null, "Nombre del animal que quieres mover:");
                    boolean encontradoMover = false;

                    // Primer ciclo recorre las zonas/filas de la matriz:
                    for (int z = 0; z < miZoologico.cantidadZonas; z++) {
                        // Segundo ciclo recorre los animales dentro de esa zona, las columnas de la matriz:
                        for (int a = 0; a < miZoologico.contadoresZona[z]; a++) {
                            if (miZoologico.zonas[z][a].nombre.equals(nombreMover)) {
                                encontradoMover = true;

                                int nuevaZona = 0;
                                try {
                                    nuevaZona = Integer.parseInt(JOptionPane.showInputDialog(null,
                                            "El animal está en la Zona " + (z + 1) + ".\n" +
                                                    "Ingrese la zona de traslado (1-" + miZoologico.cantidadZonas + "):"));
                                } catch (NumberFormatException exception) {
                                    JOptionPane.showMessageDialog(null, "Valor incorrecto!");
                                    break;
                                }

                                if (nuevaZona >= 1 && nuevaZona <= miZoologico.cantidadZonas) {
                                    int indiceNuevaZona = nuevaZona - 1;

                                    if (indiceNuevaZona == z) {
                                        JOptionPane.showMessageDialog(null, "El animal ya se encuentra en esa zona!");
                                        break;
                                    }

                                    // Verificamos si hay espacio en la nueva zona antes de moverlo:
                                    if (miZoologico.contadoresZona[indiceNuevaZona] < miZoologico.capacidadPorZona) {
                                        // Guardamos referencia del animal y actualizamos su atributo zona:
                                        Animal animalTrasladado = miZoologico.zonas[z][a];
                                        animalTrasladado.zona = nuevaZona;

                                        // Lo agregamos al final de la nueva zona:
                                        int posNueva = miZoologico.contadoresZona[indiceNuevaZona];
                                        miZoologico.zonas[indiceNuevaZona][posNueva] = animalTrasladado;
                                        miZoologico.contadoresZona[indiceNuevaZona]++;

                                        // Lo eliminamos de la zona anterior:
                                        int ultimaPosVieja = miZoologico.contadoresZona[z] - 1;
                                        miZoologico.zonas[z][a] = miZoologico.zonas[z][ultimaPosVieja];
                                        miZoologico.zonas[z][ultimaPosVieja] = null;
                                        miZoologico.contadoresZona[z]--;

                                        JOptionPane.showMessageDialog(null, "Animal trasladado a la Zona " + nuevaZona + " con éxito!");
                                    } else {
                                        JOptionPane.showMessageDialog(null, "Error, la Zona " + nuevaZona + " está llena. No se puede mover!");
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(null, "Error, las zonas disponibles son (1-" + miZoologico.cantidadZonas + ")");
                                }
                                break;
                            }
                        }
                        if (encontradoMover) {
                            break;
                        }
                    }

                    if (!encontradoMover) {
                        JOptionPane.showMessageDialog(null, "El animal no se encuentra en la lista!");
                    }
                    break;

                // Caso 3: Eliminar Animal
                case 3:
                    String nombreEliminar = JOptionPane.showInputDialog(null, "Nombre a eliminar:");
                    boolean encontradoEliminar = false;

                    for (int z = 0; z < miZoologico.cantidadZonas; z++) {
                        for (int a = 0; a < miZoologico.contadoresZona[z]; a++) {
                            if (miZoologico.zonas[z][a].nombre.equals(nombreEliminar)) {
                                // Aplicamos la misma lógica de dejar el campo en null y luego eliminandolo:
                                int ultimaPos = miZoologico.contadoresZona[z] - 1;
                                miZoologico.zonas[z][a] = miZoologico.zonas[z][ultimaPos];
                                miZoologico.zonas[z][ultimaPos] = null;
                                miZoologico.contadoresZona[z]--;

                                JOptionPane.showMessageDialog(null, "Animal eliminado exitosamente!");
                                encontradoEliminar = true;
                                break;
                            }
                        }
                        if (encontradoEliminar) {
                            break;
                        }
                    }

                    if (!encontradoEliminar) {
                        JOptionPane.showMessageDialog(null, "El animal no se encuentra en la lista!");
                    }
                    break;

                // Caso 4: Buscar Animal
                case 4:
                    String nombreBuscar = JOptionPane.showInputDialog(null, "Nombre del animal:");
                    boolean encontradoBuscar = false;

                    for (int z = 0; z < miZoologico.cantidadZonas; z++) {
                        for (int a = 0; a < miZoologico.contadoresZona[z]; a++) {
                            if (miZoologico.zonas[z][a].nombre.equals(nombreBuscar)) {
                                // Mostramos la información del Animal ingresado:
                                JOptionPane.showMessageDialog(null,
                                        "---Información del Animal---\n" +
                                                "Nombre: " + miZoologico.zonas[z][a].nombre + "\n" +
                                                "Especie: " + miZoologico.zonas[z][a].especie + "\n" +
                                                "Edad: " + miZoologico.zonas[z][a].edad + "\n" +
                                                "Zona actual: " + miZoologico.zonas[z][a].zona);
                                encontradoBuscar = true;
                                break;
                            }
                        }
                        if (encontradoBuscar) {
                            break;
                        }
                    }
                    // Si el nombre no se encuentra en la lista, mostramos advertencia:
                    if (!encontradoBuscar) {
                        JOptionPane.showMessageDialog(null, "El animal no se encuentra en la lista!");
                    }
                    break;

                // Caso 5: Reporte de animales (organizado por zonas)
                case 5:
                    String reporte = "---- Reporte de Animales ----\n\n";

                    for (int z = 0; z < miZoologico.cantidadZonas; z++) {
                        reporte += "ZONA " + (z + 1) + " (" + miZoologico.contadoresZona[z] + "/" + miZoologico.capacidadPorZona + ")\n";

                        if (miZoologico.contadoresZona[z] == 0) {
                            reporte += "   (Sin animales registrados)\n";
                        } else {
                            for (int a = 0; a < miZoologico.contadoresZona[z]; a++) {
                                reporte += "   • Nombre: " + miZoologico.zonas[z][a].nombre +
                                        " | Especie: " + miZoologico.zonas[z][a].especie +
                                        " | Edad: " + miZoologico.zonas[z][a].edad + " años\n";
                            }
                        }
                        reporte += "\n";
                    }

                    JOptionPane.showMessageDialog(null, reporte);
                    break;

                // Caso 6: Salir de la aplicación
                case 6:
                    JOptionPane.showMessageDialog(null, "Has salido del sistema!");
                    continuar = false;
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Valor incorrecto!");
            }
        }
    }
}

