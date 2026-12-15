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
    public boolean agregarConsultaEvento(Consulta c) {
        String sqlDisponible = "SELECT fn_fotografo_disponible(?, ?, ?) FROM dual";

        String sql = "INSERT INTO consultas (fecha_consulta, id_cliente, servicio_solicitado, "
                + "fecha_evento_solicitado, hora_evento_solicitado, locacion, "
                + "id_fotografo_tentativo, id_paquete_tentativo, estimacion) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conn = null;

        try {
            conn = ConexionBD.getConexion();
            conn.setAutoCommit(false);

            try (PreparedStatement pstmt = conn.prepareStatement(sqlDisponible)) {
                pstmt.setInt(1, c.getIdFotografoTentativo());
                pstmt.setDate(2, c.getFechaEventoSolicitado());
                pstmt.setString(3, c.getHoraEventoSolicitado().toString());

                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next() && rs.getInt(1) == 0) {
                        conn.rollback();
                        return false;
                    }
                }
            }

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setDate(1, c.getFechaConsulta());
                pstmt.setInt(2, c.getIdCliente());
                pstmt.setString(3, c.getServicioSolicitado());
                pstmt.setDate(4, c.getFechaEventoSolicitado());
                pstmt.setString(5, c.getHoraEventoSolicitado().toString());
                pstmt.setString(6, c.getLocacion());
                pstmt.setInt(7, c.getIdFotografoTentativo());
                pstmt.setInt(8, c.getIdPaqueteTentativo());
                pstmt.setDouble(9, c.getEstimacion());

                if (pstmt.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                }
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
            }

            System.out.println("Error al agregar la consulta: " + e.getMessage());
            return false;

        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
            }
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
            System.out.println("Error al eliminar las consultas: " + e.getMessage());
            return false;
        }
    }
    //CAMBIOS

    public boolean modificarConsultaEvento(Consulta c) {
        String sqlActual = "SELECT id_fotografo_tentativo, "
                + "fecha_evento_solicitado, hora_evento_solicitado "
                + "FROM consultas WHERE id_consulta = ?";

        String sqlDisponible = "SELECT fn_fotografo_disponible(?, ?, ?) FROM dual";

        String sql = "UPDATE consultas SET fecha_consulta = ?, id_cliente = ?, "
                + "servicio_solicitado = ?, fecha_evento_solicitado = ?, "
                + "hora_evento_solicitado = ?, locacion = ?, "
                + "id_fotografo_tentativo = ?, id_paquete_tentativo = ?, "
                + "estimacion = ? WHERE id_consulta = ?";

        Connection conn = null;

        try {
            conn = ConexionBD.getConexion();
            conn.setAutoCommit(false);

            boolean mismoFotografoFechaHora = false;

            try (PreparedStatement pstmt = conn.prepareStatement(sqlActual)) {
                pstmt.setInt(1, c.getIdConsulta());

                try (ResultSet rs = pstmt.executeQuery()) {
                    if (!rs.next()) {
                        conn.rollback();
                        return false;
                    }

                    mismoFotografoFechaHora
                            = rs.getInt("id_fotografo_tentativo")
                            == c.getIdFotografoTentativo()
                            && rs.getDate("fecha_evento_solicitado")
                                    .equals(c.getFechaEventoSolicitado())
                            && rs.getString("hora_evento_solicitado")
                                    .equals(c.getHoraEventoSolicitado().toString());
                }
            }

            if (!mismoFotografoFechaHora) {
                try (PreparedStatement pstmt = conn.prepareStatement(sqlDisponible)) {
                    pstmt.setInt(1, c.getIdFotografoTentativo());
                    pstmt.setDate(2, c.getFechaEventoSolicitado());
                    pstmt.setString(3, c.getHoraEventoSolicitado().toString());

                    try (ResultSet rs = pstmt.executeQuery()) {
                        if (rs.next() && rs.getInt(1) == 0) {
                            conn.rollback();
                            return false;
                        }
                    }
                }
            }

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setDate(1, c.getFechaConsulta());
                pstmt.setInt(2, c.getIdCliente());
                pstmt.setString(3, c.getServicioSolicitado());
                pstmt.setDate(4, c.getFechaEventoSolicitado());
                pstmt.setString(5, c.getHoraEventoSolicitado().toString());
                pstmt.setString(6, c.getLocacion());
                pstmt.setInt(7, c.getIdFotografoTentativo());
                pstmt.setInt(8, c.getIdPaqueteTentativo());
                pstmt.setDouble(9, c.getEstimacion());
                pstmt.setInt(10, c.getIdConsulta());

                if (pstmt.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                }
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
            }

            System.out.println("Error al modificar consultas: " + e.getMessage());
            return false;

        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
            }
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
                c.setHoraEventoSolicitado(java.sql.Time.valueOf(rs.getString("hora_evento_solicitado")));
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
                    c.setHoraEventoSolicitado(java.sql.Time.valueOf(rs.getString("hora_evento_solicitado")));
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
    
    public Double obtenerPrecioPaquete(int numPaquete) {
        String sql = "SELECT fn_precio_paquete(?) FROM dual";

        try (Connection conn = ConexionBD.getConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, numPaquete);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener el precio: " + e.getMessage());
        }

        return null;
    }

    public List<Object[]> obtenerConsultasDetalle() {
        List<Object[]> lista = new ArrayList<>();

        String sql = "SELECT id_consulta, fecha_consulta, cliente, "
                + "servicio_solicitado, fecha_evento_solicitado, "
                + "hora_evento_solicitado, locacion, fotografo, paquete, estimacion "
                + "FROM vista_consultas_detalle "
                + "ORDER BY fecha_evento_solicitado, hora_evento_solicitado";

        try (Connection conn = ConexionBD.getConexion(); PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Object[]{
                    rs.getInt("id_consulta"),
                    rs.getDate("fecha_consulta"),
                    rs.getString("cliente"),
                    rs.getString("servicio_solicitado"),
                    rs.getDate("fecha_evento_solicitado"),
                    rs.getString("hora_evento_solicitado"),
                    rs.getString("locacion"),
                    rs.getString("fotografo"),
                    rs.getString("paquete"),
                    rs.getDouble("estimacion")
                });
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener la agenda: " + e.getMessage());
        }

        return lista;
    }
    
    
    
}
