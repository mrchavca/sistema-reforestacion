/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author renmo
 */

package com.reforestacion.sistema.model;

import jakarta.persistence.*;

@Entity
public class Arbol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreVoluntario;
    private String tipoArbol;
    private String ubicacion;
    private int cantidad;

    // CONSTRUCTOR VACÍO (OBLIGATORIO)
    public Arbol() {}

    // CONSTRUCTOR CON PARÁMETROS
    public Arbol(String nombreVoluntario, String tipoArbol, String ubicacion, int cantidad) {
        this.nombreVoluntario = nombreVoluntario;
        this.tipoArbol = tipoArbol;
        this.ubicacion = ubicacion;
        this.cantidad = cantidad;
    }

    // GETTERS Y SETTERS

    public Long getId() {
        return id;
    }

    public String getNombreVoluntario() {
        return nombreVoluntario;
    }

    public void setNombreVoluntario(String nombreVoluntario) {
        this.nombreVoluntario = nombreVoluntario;
    }

    public String getTipoArbol() {
        return tipoArbol;
    }

    public void setTipoArbol(String tipoArbol) {
        this.tipoArbol = tipoArbol;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}