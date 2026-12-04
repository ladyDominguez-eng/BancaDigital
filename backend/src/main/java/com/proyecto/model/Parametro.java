/*
 * QUÉ HACE: Un parámetro configurable del sistema.
 * PATRÓN: Modelo
 * PARA QUÉ SIRVE: representa un dato del negocio que se pasa entre capas.
 */
package com.proyecto.model;

public class Parametro {

    private Long id;
    private String nombre;
    private String valor;
    private String descripcion;

    public Parametro() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}