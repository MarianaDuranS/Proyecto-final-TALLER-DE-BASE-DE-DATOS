/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fotografias.modelo;

/**
 *
 * @author maria
 */
public class Cliente {
    private int idCliente;
    private String nombre;
    private String primerAp;
    private String segundoAp;
    private String direccion;
    private String telefono;
    private String email;
    private String tipoCliente;
    
    public Cliente (){}
    public Cliente(int idCliente, String nombre, String primerAp,String segundoAp, String direccion,
            String telefono, String email, String tipoCliente){
        this.idCliente=idCliente;
        this.nombre= nombre;
        this.primerAp= primerAp;
        this.segundoAp= segundoAp;
        this.direccion= direccion;
        this.telefono = telefono;
        this.email = email;
        this.tipoCliente=tipoCliente;
        
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    @Override
    public String toString() {
        return "Cliente{" + "idCliente=" + idCliente + ", nombre=" 
                + nombre + ", primerAp=" + primerAp + ", segundoAp=" 
                + segundoAp + ", direccion=" + direccion + ", telefono=" 
                + telefono + ", email=" + email + ", tipoCliente=" 
                + tipoCliente + '}';
    }
    
    
}
