/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fotografias.controlador;

import com.mycompany.fotografias.config.ConexionBD;
import com.mycompany.fotografias.modelo.Paquete;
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
public class PaqueteDAO {
    
    //ALTAS
    public boolean agregarPaquete(Paquete p){
        String sql ="INSERT INTO paquetes(descripcion,contenido,precio)"
                +"VALUES(?,?,?)";
        
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, p.getDescripcion());
        pstmt.setString(2, p.getContenido());
        pstmt.setDouble(3, p.getPrecio());
        
        return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al agregar paquetes: " + e.getMessage());
            return false;
        }
    }
    //BAJAS
    public boolean eliminarPaquete(int numPaquete){
        String sql = "DELETE FROM paquetes WHERE num_paquete=?";
        
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, numPaquete);
            
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar paquetes: " + e.getMessage());
            return false;
        }
    }
    //CAMBIOS
    public boolean modificarPaquete(Paquete p){
        String sql = "UPDATE paquetes SET descripcion =?, contenido=?, precio =?"
                +" WHERE num_paquete=?";
        
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, p.getDescripcion());
            pstmt.setString(2, p.getContenido());
            pstmt.setDouble(3, p.getPrecio());
            pstmt.setInt(4, p.getNumPaquete());
            
            return pstmt.executeUpdate() > 0;
            
        }catch(SQLException e){
            System.out.println("Error al modificar paquetes"+e.getMessage());
            return false;
            
        } 
    }
    //CONSULTAS
    public List<Paquete> obtenerTodosLosPaquetes(){
        List<Paquete> listaPaquetes = new ArrayList<>();
        String sql = "SELECT num_paquete, descripcion, contenido, precio "
                   + "FROM paquetes ORDER BY num_paquete ASC";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while(rs.next()){
                Paquete p = new Paquete();
                p.setNumPaquete(rs.getInt("num_paquete"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setContenido(rs.getString("contenido"));
                p.setPrecio(rs.getDouble("precio"));

                listaPaquetes.add(p);
            }
            
        }catch(SQLException e){
            System.out.println("Error al consultar paquetes"+e.getMessage());
        }
        return listaPaquetes;
    }
    
    public Paquete obtenerPaquetePorId(int numPaquete){
        String sql = "SELECT num_paquete, descripcion, contenido, precio "
                   + "FROM paquetes WHERE num_paquete = ?";
        Paquete p = null;
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, numPaquete);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if(rs.next()){
                    p = new Paquete();
                    p.setNumPaquete(rs.getInt("num_paquete"));
                    p.setDescripcion(rs.getString("descripcion"));
                    p.setContenido(rs.getString("contenido"));
                    p.setPrecio(rs.getDouble("precio"));
                }
            }
        }catch(SQLException e){
            System.out.println("Error al consultar paquetes"+e.getMessage());
        }
        return p;
    }
}
