/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fotografias.controlador;

import com.mycompany.fotografias.config.ConexionBD;
import com.mycompany.fotografias.modelo.Consulta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author maria
 */
public class ConsultaDAO {
    
    //ALTAS
    public boolean agregarConsultaEvento(Consulta c){
        String sql = "INSERT INTO consultas (fecha_consulta, id_cliente, servicio_solicitado, "
                + "fecha_evento_solicitado, hora_evento_solicitado, locacion, "
                + "id_fotografo_tentativo, id_paquete_tentativo, estimacion) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setDate(1, c.getFechaConsulta());
            pstmt.setInt(2, c.getIdCliente());
            pstmt.setString(3, c.getServicioSolicitado());
            pstmt.setDate(4, c.getFechaEventoSolicitado());
            pstmt.setTime(5, c.getHoraEventoSolicitado());
            pstmt.setString(6, c.getLocacion());
            pstmt.setInt(7, c.getIdFotografoTentativo());
            pstmt.setInt(8, c.getIdPaqueteTentativo());
            pstmt.setDouble(9, c.getEstimacion());
            
            return pstmt.executeUpdate()>0;
           
        }catch(SQLException e){
            System.out.println("Error al agregar la consultas"+e.getMessage());
            return false;
        }
   
    }
    //BAJAS
    public boolean eliminarConsultaEvento(int idConsulta){
        String sql="DELETE FROM consultas WHERE id_consulta = ?";
        
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setInt(1,idConsulta);
            
            return pstmt.executeUpdate()>0;
            
        }catch(SQLException e){
            System.out.println("Error al eliminar lan consultas: " + e.getMessage());
            return false;
        }
    }
    //CAMBIOS
    public boolean modificarConsultaEvento(Consulta c){
        String sql = "UPDATE consultas SET fecha_consulta = ?, id_cliente = ?, "
                   + "servicio_solicitado = ?, fecha_evento_solicitado = ?, "
                   + "hora_evento_solicitado = ?, locacion = ?, id_fotografo_tentativo = ?, "
                   + "id_paquete_tentativo = ?, estimacion = ? "
                   + "WHERE id_consulta = ?";
        
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, c.getFechaConsulta());
            pstmt.setInt(2, c.getIdCliente());
            pstmt.setString(3, c.getServicioSolicitado());
            pstmt.setDate(4, c.getFechaEventoSolicitado());
            pstmt.setTime(5, c.getHoraEventoSolicitado());
            pstmt.setString(6, c.getLocacion());
            pstmt.setInt(7, c.getIdFotografoTentativo());
            pstmt.setInt(8, c.getIdPaqueteTentativo());
            pstmt.setDouble(9, c.getEstimacion());
            pstmt.setInt(10, c.getIdConsulta());
            
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar consultas: " + e.getMessage());
            return false;
        }
    }
    //CONSULTAS
    public List<Consulta> obtenerTodasLasConsultasEventos(){
        List<Consulta> listaConsultasEventos = new ArrayList<>();
        
        String sql = "SELECT id_consulta, fecha_consulta, id_cliente, servicio_solicitado, "
                   + "fecha_evento_solicitado, hora_evento_solicitado, locacion, "
                   + "id_fotografo_tentativo, id_paquete_tentativo, estimacion "
                   + "FROM consultas ORDER BY fecha_consulta DESC";
        
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()){
            
            while (rs.next()) {
                Consulta c = new Consulta();
                c.setIdConsulta(rs.getInt("id_consulta"));
                c.setFechaConsulta(rs.getDate("fecha_consulta"));
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setServicioSolicitado(rs.getString("servicio_solicitado"));
                c.setFechaEventoSolicitado(rs.getDate("fecha_evento_solicitado"));
                c.setHoraEventoSolicitado(rs.getTime("hora_evento_solicitado"));
                c.setLocacion(rs.getString("locacion"));
                c.setIdFotografoTentativo(rs.getInt("id_fotografo_tentativo"));
                c.setIdPaqueteTentativo(rs.getInt("id_paquete_tentativo"));
                c.setEstimacion(rs.getDouble("estimacion"));
                
                listaConsultasEventos.add(c);
            }
        }catch(SQLException e){
            System.out.println("Error al mostrar las consultas: " + e.getMessage());
        }
        return listaConsultasEventos;
    }
    public Consulta obtenerConsultaEventoPorId(int idConsulta){
        String sql = "SELECT id_consulta, fecha_consulta, id_cliente, servicio_solicitado, "
                + "fecha_evento_solicitado, hora_evento_solicitado, locacion, "
                + "id_fotografo_tentativo, id_paquete_tentativo, estimacion "
                + "FROM consultas WHERE id_consulta = ?";
        
        Consulta c =null;
        
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setInt(1,idConsulta);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    c = new Consulta();
                    c.setIdConsulta(rs.getInt("id_consulta"));
                    c.setFechaConsulta(rs.getDate("fecha_consulta"));
                    c.setIdCliente(rs.getInt("id_cliente"));
                    c.setServicioSolicitado(rs.getString("servicio_solicitado"));
                    c.setFechaEventoSolicitado(rs.getDate("fecha_evento_solicitado"));
                    c.setHoraEventoSolicitado(rs.getTime("hora_evento_solicitado"));
                    c.setLocacion(rs.getString("locacion"));
                    c.setIdFotografoTentativo(rs.getInt("id_fotografo_tentativo"));
                    c.setIdPaqueteTentativo(rs.getInt("id_paquete_tentativo"));
                    c.setEstimacion(rs.getDouble("estimacion"));
                }
            }
            
        }catch(SQLException e){
            System.out.println("Errror al obtener consultas por ID"+e.getMessage());
        }
        return c;
    }
}
