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
    private final ConexionBD conexionBD;
    
    public ConsultaDAO(){
        this.conexionBD = new ConexionBD();
    }
    
    //ALTAS
    public boolean agregarConsultaEvento(Consulta c){
        String sql = "INSERT INTO consulta (fecha_consulta, id_cliente, servicio_solicitado, "
                + "fecha_evento_solicitado, hora_evento_solicitado, locacion, "
                + "id_fotografo_tentativo, id_paquete_tentativo, estimacion) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        Connection conn = null;
        try{
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setDate(1, c.getFechaConsulta());
            pstmt.setInt(2, c.getIdCliente());
            pstmt.setString(3, c.getServicioSolicitado());
            pstmt.setDate(4, c.getFechaEventoSolicitado());
            pstmt.setTime(5, c.getHoraEventoSolicitado());
            pstmt.setString(6, c.getLocacion());
            pstmt.setInt(7, c.getIdFotografoTentativo());
            pstmt.setInt(8, c.getIdPaqueteTentativo());
            pstmt.setDouble(9, c.getEstimacion());
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas>0;
           
        }catch(SQLException e){
            System.out.println("Error al agregar la consulta"+e.getMessage());
            return false;
        }
  
    }
    //BAJAS
    public boolean eliminarConsultaEvento(int idConsulta){
        String sql="DELETE FROM consulta WHERE id_consulta = ?";
        
        Connection conn=null;
        try{
            conn= conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,idConsulta);
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas>0;
            
        }catch(SQLException e){
            System.out.println("Error al eliminar lan consulta: " + e.getMessage());
            return false;
        }
    }
    //CAMBIOS
    public boolean modificarConsultaEvento(Consulta c){
        String sql = "UPDATE consulta SET fecha_consulta = ?, id_cliente = ?, "
                   + "servicio_solicitado = ?, fecha_evento_solicitado = ?, "
                   + "hora_evento_solicitado = ?, locacion = ?, id_fotografo_tentativo = ?, "
                   + "id_paquete_tentativo = ?, estimacion = ? "
                   + "WHERE id_consulta = ?";
        
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);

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
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar consulta: " + e.getMessage());
            return false;
        }
    }
    //CONSULTAS
    public List<Consulta> obtenerTodasLasConsultasEventos(){
        List<Consulta> listaConsultasEventos = new ArrayList<>();
        
        String sql = "SELECT id_consulta, fecha_consulta, id_cliente, servicio_solicitado, "
                   + "fecha_evento_solicitado, hora_evento_solicitado, locacion, "
                   + "id_fotografo_tentativo, id_paquete_tentativo, estimacion "
                   + "FROM consulta ORDER BY fecha_consulta DESC";
        
        Connection conn = null;
        try{
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            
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
            rs.close();
            pstmt.close();
        }catch(SQLException e){
            System.out.println("Error al mostrar las consulta: " + e.getMessage());
        }
        return listaConsultasEventos;
    }
    public Consulta obtenerConsultaEventoPorId(int idConsulta){
        String sql = "SELECT id_consulta, fecha_consulta, id_cliente, servicio_solicitado, "
                + "fecha_evento_solicitado, hora_evento_solicitado, locacion, "
                + "id_fotografo_tentativo, id_paquete_tentativo, estimacion "
                + "FROM consulta WHERE id_consulta = ?";
        
        Consulta c =null;
        Connection conn = null;
        
        try{
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,idConsulta);
            
            ResultSet rs = pstmt.executeQuery();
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
            rs.close();
            pstmt.close();
            
        }catch(SQLException e){
            System.out.println("Errror al obtener consulta por ID"+e.getMessage());
        }
        return c;
    }
}
