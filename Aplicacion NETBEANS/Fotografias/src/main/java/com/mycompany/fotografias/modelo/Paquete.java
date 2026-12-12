/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fotografias.modelo;

/**
 *
 * @author maria
 */
public class Paquete {
    private int numPaquete;
    private String descripcion;
    private String contenido;
    private double precio;
    
    public Paquete(){}

    public Paquete(int numPaquete, String descripcion, String contenido, double precio) {
        this.numPaquete = numPaquete;
        this.descripcion = descripcion;
        this.contenido = contenido;
        this.precio = precio;
    }

    public int getNumPaquete() {
        return numPaquete;
    }

    public void setNumPaquete(int numPaquete) {
        this.numPaquete = numPaquete;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Paquete{" + "numPaquete=" + numPaquete 
                + ", descripcion=" + descripcion 
                + ", contenido=" + contenido 
                + ", precio=" + precio + '}';
    }
    
    
    
    
}
