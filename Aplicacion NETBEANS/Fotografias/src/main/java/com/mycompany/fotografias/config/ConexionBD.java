/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fotografias.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author maria
 */
public class ConexionBD {
    
    private static final String URL ="jdbc:oracle:thin:@//localhost:1521/XEPDB1";
    private static final String USUARIO = "Fotografias";
    private static final String PASSWORD = "carmelo";
    
    private Connection conexion;
    
    public ConexionBD(){
        
        try{
        conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("CONEXION EXITOSA");
        }catch(SQLException e){
            System.out.println("Error en la conexion"+e.getMessage());
        }
    }
    
    public Connection getConexion(){
        return conexion;
    }
    
    public void cerrarConexion(){
        
        try{
            if(conexion != null && !conexion.isClosed()){
                conexion.close();
                System.out.println("Conexion cerrada correctamente");
            }
        }catch(SQLException e){
           System.out.println("Error al cerrar la conexion"+e.getMessage());
        }
       
    }
}
