/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fotografias.controlador;

import com.mycompany.fotografias.config.ConexionBD;
import com.mycompany.fotografias.modelo.Consulta;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author maria
 */
public class ConsultaDAO {
    private final ConexionBD conexionBD;
    
    public ConsultaDAO(){
        this.conexionBD = new ConexionBD();
    }
    
    //ALTAS
    public boolean agregarConsultaEvento(Consulta c){
        return false;
    }
    //BAJAS
    public boolean eliminarConsultaEvento(int idConsulta){
        return false;
    }
    //CAMBIOS
    public boolean modificarConsultaEvento(Consulta c){
        return false;
    }
    //CONSULTAS
    public List<Consulta> obtenerTodasLasConsultasEventos(){
        List<Consulta> listaConsultasEventos = new ArrayList<>();
        return listaConsultasEventos;
    }
    public Consulta obtenerConsultaEventoPorId(int idConsulta){
        Consulta c =null;
        return c;
    }
}
