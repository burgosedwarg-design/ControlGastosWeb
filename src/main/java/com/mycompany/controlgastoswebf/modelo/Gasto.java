package com.mycompany.controlgastoswebf.modelo;

public class Gasto {

    private String nombre;
    private String categoria;
    private double monto;
    private String descripcion;

    // Constructor
    public Gasto(String nombre, String categoria, double monto, String descripcion) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.monto = monto;
        this.descripcion = descripcion;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getMonto() {
        return monto;
    }

    public String getDescripcion() {
        return descripcion;
    }
}