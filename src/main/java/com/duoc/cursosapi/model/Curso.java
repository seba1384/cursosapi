package com.duoc.cursosapi.model;

// Arreglo alamcena elementos y es inmutable
// String[] nombre.arreglo = {"cadena1", "cadena2"};

//coleccion permite guardar varios elementos y puede crecer dinamicamente
// list = son recomendables para endpoints
// List <TipoDeDatos> nombre Lista = new arraylist<>();  // LISTA VACIA

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Curso {
    // id del curso
    // integer no nulo

    @NotNull(message = "no puedes dejar nulo el id")
    private Integer id;

    //validacion name /  permite que no venga en blanco o vacio
    @NotBlank(message = "el nombre no puede estar vacio")
    private String nombre;

    // nombre docente
    @NotBlank(message = "el docente no puede estar vacio")
    private String docente;

    // cantidad de hrs
    @NotNull(message = "no puedes dejar nulo la hora")
    private Integer horas;

    public Curso(){}

    public Curso(Integer id, String nombre, String docente, Integer horas) {
        this.id = id;
        this.nombre = nombre;
        this.docente = docente;
        this.horas = horas;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDocente() {
        return docente;
    }
    public void setDocente(String docente) {
        this.docente = docente;
    }
    public Integer getHoras() {
        return horas;
    }
    public void setHoras(Integer horas) {
        this.horas = horas;
    }
}
