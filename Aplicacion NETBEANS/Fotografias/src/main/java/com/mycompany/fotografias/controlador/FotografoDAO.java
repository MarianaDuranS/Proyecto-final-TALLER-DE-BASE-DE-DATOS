/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fotografias.controlador;

import com.mycompany.fotografias.config.ConexionBD;
import com.mycompany.fotografias.modelo.Fotografo;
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
public class FotografoDAO {
    
    //ALTAS
    public boolean agregarFotografo(Fotografo f) {
        String sql = "INSERT INTO fotografos (nombre, primer_ap, segundo_ap, telefono, direccion, tipo_fotografo) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, f.getNombre());
            pstmt.setString(2, f.getPrimerAp());
            
            if (f.getSegundoAp() == null || f.getSegundoAp().trim().isEmpty()) {
                pstmt.setNull(3, java.sql.Types.VARCHAR);
            } else {
                pstmt.setString(3, f.getSegundoAp());
            }
            pstmt.setString(4, f.getTelefono());
            pstmt.setString(5, f.getDireccion());
            pstmt.setString(6, f.getTipoFotografo());
            
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al agregar fotografos: " + e.getMessage());
            return false;
        }
    }
    //BAJAS
    public boolean eliminarFotografo(int idFotografo) {
        String sql = "DELETE FROM fotografos WHERE id_fotografo = ?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idFotografo);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar fotografos: " + e.getMessage());
            return false;
        }
    }
    //CAMBIOS
    public boolean modificarFotografo(Fotografo f) {
        String sql = "UPDATE fotografos SET nombre = ?, primer_ap = ?, segundo_ap = ?, "
                   + "telefono = ?, direccion = ?, tipo_fotografo = ? "
                   + "WHERE id_fotografo = ?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, f.getNombre());
            pstmt.setString(2, f.getPrimerAp());
            
            if (f.getSegundoAp() == null || f.getSegundoAp().trim().isEmpty()) {
                pstmt.setNull(3, java.sql.Types.VARCHAR);
            } else {
                pstmt.setString(3, f.getSegundoAp());
            }
            
            pstmt.setString(4, f.getTelefono());
            pstmt.setString(5, f.getDireccion());
            pstmt.setString(6, f.getTipoFotografo());
            pstmt.setInt(7, f.getIdFotografo());
            
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al modificar fotografos: " + e.getMessage());
            return false;
        }
    }
    //CONSULTAS
    public List<Fotografo> obtenerTodosLosFotografos() {
        List<Fotografo> listaFotografos = new ArrayList<>();
        String sql = "SELECT id_fotografo, nombre, primer_ap, segundo_ap, telefono, direccion, tipo_fotografo "
                   + "FROM fotografos ORDER BY primer_ap ASC";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Fotografo f = new Fotografo();
                f.setIdFotografo(rs.getInt("id_fotografo"));
                f.setNombre(rs.getString("nombre"));
                f.setPrimerAp(rs.getString("primer_ap"));
                f.setSegundoAp(rs.getString("segundo_ap"));
                f.setTelefono(rs.getString("telefono"));
                f.setDireccion(rs.getString("direccion"));
                f.setTipoFotografo(rs.getString("tipo_fotografo"));
                
                listaFotografos.add(f);
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar fotografos: " + e.getMessage());
        }
        return listaFotografos;
    }
    
    public Fotografo obtenerFotografoPorId(int idFotografo) {
        String sql = "SELECT id_fotografo, nombre, primer_ap, segundo_ap, telefono, direccion, tipo_fotografo "
                   + "FROM fotografos WHERE id_fotografo = ?";
        Fotografo f = null;
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idFotografo);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    f = new Fotografo();
                    f.setIdFotografo(rs.getInt("id_fotografo"));
                    f.setNombre(rs.getString("nombre"));
                    f.setPrimerAp(rs.getString("primer_ap"));
                    f.setSegundoAp(rs.getString("segundo_ap"));
                    f.setTelefono(rs.getString("telefono"));
                    f.setDireccion(rs.getString("direccion"));
                    f.setTipoFotografo(rs.getString("tipo_fotografo"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener fotografos por ID: " + e.getMessage());
        }
        return f;
    }
    
    
    
}
