package com.practica;

public class Animal {

    //Creamos la clase Animal y definimos los atributos que tiene cada Animal:
    public String nombre;
    public String especie;
    public int edad;
    public int zona;

    //Definimos el constructor de objetos de tipo Animal, definiendo los
    //parámetros que necesita para poder trabajar:
    public Animal(String nombre, String especie, int edad, int zona) {
        //Los argumentos recibidos se guardan en las variables dentro de
        //esta misma clase "Animal", utilizando "this.":
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.zona = zona;
    }

}
