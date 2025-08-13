package org.example.modelos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Jugadores {
    private Integer id, numCamiseta, numLesiones;
    private String nombre, posicion;
    private List<String> equipos;
    private LocalDate fechaRegistro=LocalDate.now() ;
    public Jugadores() {
    }

    public Jugadores(Integer id, Integer numCamiseta, Integer numLesiones, String nombre, String posicion, List<String> equipos) {
        this.id = id;
        this.numCamiseta = numCamiseta;
        this.numLesiones = numLesiones;
        this.nombre = nombre;
        this.posicion = posicion;
        this.equipos = equipos;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getNumCamiseta() {
        return numCamiseta;
    }

    public void setNumCamiseta(Integer numCamiseta) {
        this.numCamiseta = numCamiseta;
    }

    public Integer getNumLesiones() {
        return numLesiones;
    }

    public void setNumLesiones(Integer numLesiones) {
        this.numLesiones = numLesiones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public List<String> getEquipos() {
        return equipos;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public void setEquipos(List<String> equipos) {
        this.equipos = equipos;


    }
}
