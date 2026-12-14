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
    
    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}
