/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fotografias.modelo;

/**
 *
 * @author maria
 */
public class Fotografo {
    private int idFotografo;
    private String nombre;
    private String primerAp;
    private String segundoAp;
    private String telefono;
    private String direccion;
    private String tipoFotografo;
    
    public Fotografo(){}

    public Fotografo(int idFotografo, String nombre, String primerAp, String segundoAp, String telefono, String direccion, String tipoFotografo) {
        this.idFotografo = idFotografo;
        this.nombre = nombre;
        this.primerAp = primerAp;
        this.segundoAp = segundoAp;
        this.telefono = telefono;
        this.direccion = direccion;
        this.tipoFotografo = tipoFotografo;
    }

    public int getIdFotografo() {
        return idFotografo;
    }

    public void setIdFotografo(int idFotografo) {
        this.idFotografo = idFotografo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrimerAp() {
        return primerAp;
    }

    public void setPrimerAp(String primerAp) {
        this.primerAp = primerAp;
    }

    public String getSegundoAp() {
        return segundoAp;
    }

    public void setSegundoAp(String segundoAp) {
        this.segundoAp = segundoAp;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTipoFotografo() {
        return tipoFotografo;
    }

    public void setTipoFotografo(String tipoFotografo) {
        this.tipoFotografo = tipoFotografo;
    }

    @Override
    public String toString() {
        return "Fotografo{" + "idFotografo=" + idFotografo + ", nombre=" + nombre 
                + ", primerAp=" + primerAp + ", segundoAp=" + segundoAp 
                + ", telefono=" + telefono + ", direccion=" + direccion 
                + ", tipoFotografo=" + tipoFotografo + '}';
    }
    
    
}
