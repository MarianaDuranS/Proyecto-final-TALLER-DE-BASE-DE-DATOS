/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fotografias.modelo;

import java.sql.Date;
import java.sql.Time;

/**
 *
 * @author maria
 */
public class Consulta {
    private int idConsulta;
    private Date fechaConsulta;
    private int idCliente;
    private String servicioSolicitado;
    private Date fechaEventoSolicitado;
    private Time horaEventoSolicitado;
    private String location;
    private int idFotografoTentativo;
    private int idPaqueteTentativo;
    private double estimacion;
    
    public Consulta(){}

    public Consulta(int idConsulta, Date fechaConsulta, int idCliente, String servicioSolicitado, Date fechaEventoSolicitado, Time horaEventoSolicitado, String location, int idFotografoTentativo, int idPaqueteTentativo, double estimacion) {
        this.idConsulta = idConsulta;
        this.fechaConsulta = fechaConsulta;
        this.idCliente = idCliente;
        this.servicioSolicitado = servicioSolicitado;
        this.fechaEventoSolicitado = fechaEventoSolicitado;
        this.horaEventoSolicitado = horaEventoSolicitado;
        this.location = location;
        this.idFotografoTentativo = idFotografoTentativo;
        this.idPaqueteTentativo = idPaqueteTentativo;
        this.estimacion = estimacion;
    }

    public int getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(int idConsulta) {
        this.idConsulta = idConsulta;
    }

    public Date getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(Date fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getServicioSolicitado() {
        return servicioSolicitado;
    }

    public void setServicioSolicitado(String servicioSolicitado) {
        this.servicioSolicitado = servicioSolicitado;
    }

    public Date getFechaEventoSolicitado() {
        return fechaEventoSolicitado;
    }

    public void setFechaEventoSolicitado(Date fechaEventoSolicitado) {
        this.fechaEventoSolicitado = fechaEventoSolicitado;
    }

    public Time getHoraEventoSolicitado() {
        return horaEventoSolicitado;
    }

    public void setHoraEventoSolicitado(Time horaEventoSolicitado) {
        this.horaEventoSolicitado = horaEventoSolicitado;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getIdFotografoTentativo() {
        return idFotografoTentativo;
    }

    public void setIdFotografoTentativo(int idFotografoTentativo) {
        this.idFotografoTentativo = idFotografoTentativo;
    }

    public int getIdPaqueteTentativo() {
        return idPaqueteTentativo;
    }

    public void setIdPaqueteTentativo(int idPaqueteTentativo) {
        this.idPaqueteTentativo = idPaqueteTentativo;
    }

    public double getEstimacion() {
        return estimacion;
    }

    public void setEstimacion(double estimacion) {
        this.estimacion = estimacion;
    }

    @Override
    public String toString() {
        return "Consulta{" + "idConsulta=" + idConsulta + ", fechaConsulta=" + fechaConsulta + ", idCliente=" + idCliente + ", servicioSolicitado=" + servicioSolicitado + ", fechaEventoSolicitado=" + fechaEventoSolicitado + ", horaEventoSolicitado=" + horaEventoSolicitado + ", location=" + location + ", idFotografoTentativo=" + idFotografoTentativo + ", idPaqueteTentativo=" + idPaqueteTentativo + ", estimacion=" + estimacion + '}';
    }
    
    
    
    
}
