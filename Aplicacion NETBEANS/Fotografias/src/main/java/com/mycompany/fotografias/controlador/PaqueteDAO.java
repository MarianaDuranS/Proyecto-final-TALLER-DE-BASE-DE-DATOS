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
    
    private final ConexionBD conexionBD;
    
    public PaqueteDAO(){}
    
    //ALTAS
    public boolean agregarPaquete(Paquete p){
        String sql ="INSERT INTO paquete(descripcion,contenido,precio)"
                +"VALUES(?,?,?,?)";
        
        try{
        Connection conn= null;
        PreparedStatement pstmt = conn.prepareStatement(sql);
        
        pstmt.setString(1, p.getDescripcion());
        pstmt.setString(2, p.getContenido());
        pstmt.setDouble(3, p.getPrecio());
        
        int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al agregar paquete: " + e.getMessage());
            return false;
        }
    }
    //BAJAS
    public boolean eliminarPaquete(int numPaquete){
        String sql = "DELETE FROM Paquete WHERE num_paquete=?";
        Connection conn = null;
        
        try{
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, numPaquete);
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar paquete: " + e.getMessage());
            return false;
        }
    }
    //CAMBIOS
    public boolean modificarPaquete(Paquete p){
        String sql = "UPDATE paquete SET descripcion =?, contenido=?, precio =?"
                +"WHERE num_paquete=?";
        
        Connection conn = null;
        
        try{
            conn= conexionBD.getConexion();
            
        }catch(SQLException e){
            System.out.println("");
            return false;
            
        } 
    }
    //CONSULTAS

}
