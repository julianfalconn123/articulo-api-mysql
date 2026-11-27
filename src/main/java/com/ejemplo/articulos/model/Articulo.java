package com.ejemplo.articulos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad JPA que representa un registro en la tabla 'articulo'.
 */
@Entity
@Table(name = "articulo")
public class Articulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private Double precio;

    // Constructor por defecto requerido por la especificación JPA
    public Articulo() {
    }

    // Constructor completo con los tres campos de la entidad
    public Articulo(Long id, String nombre, Double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long nuevoId) {
        this.id = nuevoId;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nuevoNombre) {
        this.nombre = nuevoNombre;
    }

    public Double getPrecio() {
        return this.precio;
    }

    public void setPrecio(Double nuevoPrecio) {
        this.precio = nuevoPrecio;
    }
}
