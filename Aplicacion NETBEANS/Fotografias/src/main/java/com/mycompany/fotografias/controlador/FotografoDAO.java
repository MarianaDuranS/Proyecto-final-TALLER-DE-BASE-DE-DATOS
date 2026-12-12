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
    private final ConexionBD conexionBD;
    
    public FotografoDAO(){
    this.conexionBD = new ConexionBD();
    }
    
    //ALTAS
    public boolean agregarFotografo(Fotografo f) {
        String sql = "INSERT INTO fotografo (nombre, primer_ap, segundo_ap, telefono, direccion, tipo_fotografo) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);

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
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al agregar fotografo: " + e.getMessage());
            return false;
        }
    }
    //BAJAS
    public boolean eliminarFotografo(int idFotografo) {
        String sql = "DELETE FROM fotografo WHERE id_fotografo = ?";
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idFotografo);
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar fotografo: " + e.getMessage());
            return false;
        }
    }
    //CAMBIOS
    public boolean modificarFotografo(Fotografo f) {
        String sql = "UPDATE fotografo SET nombre = ?, primer_ap = ?, segundo_ap = ?, "
                   + "telefono = ?, direccion = ?, tipo_fotografo = ? "
                   + "WHERE id_fotografo = ?";
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);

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
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al modificar fotografo: " + e.getMessage());
            return false;
        }
    }
    //CONSULTAS
    public List<Fotografo> obtenerTodosLosFotografos() {
        List<Fotografo> listaFotografos = new ArrayList<>();
        String sql = "SELECT id_fotografo, nombre, primer_ap, segundo_ap, telefono, direccion, tipo_fotografo "
                   + "FROM fotografo ORDER BY primer_ap ASC";
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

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
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.err.println("Error al consultar fotografos: " + e.getMessage());
        }
        return listaFotografos;
    }
    
    public Fotografo obtenerFotografoPorId(int idFotografo) {
        String sql = "SELECT id_fotografo, nombre, primer_ap, segundo_ap, telefono, direccion, tipo_fotografo "
                   + "FROM fotografo WHERE id_fotografo = ?";
        Fotografo f = null;
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idFotografo);
            
            ResultSet rs = pstmt.executeQuery();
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
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.err.println("Error al obtener fotografo por ID: " + e.getMessage());
        }
        return f;
    }
    
    
    
}
