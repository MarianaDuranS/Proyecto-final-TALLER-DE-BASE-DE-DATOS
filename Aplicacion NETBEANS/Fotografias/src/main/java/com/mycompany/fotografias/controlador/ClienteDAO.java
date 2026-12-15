/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fotografias.controlador;

import com.mycompany.fotografias.config.ConexionBD;
import com.mycompany.fotografias.modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author maria
 */
public class ClienteDAO {
    
    //ALTAS
    public boolean agregarCliente(Cliente c) {
        String sql = "{call sp_registrar_cliente(?, ?, ?, ?, ?, ?, ?)}";
        
        try (Connection conn = ConexionBD.getConexion();
           CallableStatement pstmt = conn.prepareCall(sql)) {

            pstmt.setString(1, c.getNombre());
            pstmt.setString(2, c.getPrimerAp());
            
            if (c.getSegundoAp() == null || c.getSegundoAp().trim().isEmpty()) {
                pstmt.setNull(3, java.sql.Types.VARCHAR);
            } else {
                pstmt.setString(3, c.getSegundoAp());
            }

            pstmt.setString(4, c.getDireccion());
            pstmt.setString(5, c.getTelefono());
            pstmt.setString(6, c.getEmail());
            pstmt.setString(7, c.getTipoCliente());
            
            pstmt.execute();
            return true;

        } catch (SQLException e) {
            System.out.println("Error al agregar cliente"+e.getMessage());
            return false;
        }
    }
    //BAJAS
    public boolean eliminarCliente(int idCliente) {
        String sqlConsultas = "DELETE FROM consultas WHERE id_cliente = ?";
        String sqlCliente = "DELETE FROM clientes WHERE id_cliente = ?";

        Connection conn = null;

        try {
            conn = ConexionBD.getConexion();
            conn.setAutoCommit(false);

            try (PreparedStatement pstmt = conn.prepareStatement(sqlConsultas)) {
                pstmt.setInt(1, idCliente);
                pstmt.executeUpdate();
            }

            int filas;
            try (PreparedStatement pstmt = conn.prepareStatement(sqlCliente)) {
                pstmt.setInt(1, idCliente);
                filas = pstmt.executeUpdate();
            }

            if (filas == 0) {
                conn.rollback();
                return false;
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

            System.out.println("Error al eliminar cliente: " + e.getMessage());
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
    //CAMBIOS
    public boolean modificarCliente(Cliente c) {
        String sql = "{call sp_actualizar_cliente(?, ?, ?, ?, ?, ?, ?, ?)}";
        try (Connection conn = ConexionBD.getConexion();
            CallableStatement pstmt = conn.prepareCall(sql)) {

            pstmt.setInt(1, c.getIdCliente());
            pstmt.setString(2, c.getNombre());
            pstmt.setString(3, c.getPrimerAp());

            if (c.getSegundoAp() == null || c.getSegundoAp().trim().isEmpty()) {
                pstmt.setNull(4, java.sql.Types.VARCHAR);
            } else {
                pstmt.setString(4, c.getSegundoAp());
            }

            pstmt.setString(5, c.getDireccion());
            pstmt.setString(6, c.getTelefono());
            pstmt.setString(7, c.getEmail());
            pstmt.setString(8, c.getTipoCliente());

            pstmt.execute();
            return true;

        } catch (SQLException e) {
            System.err.println("Error al modificar cliente" + e.getMessage());
            return false;
        }
    }
    //CONSULTAS
   public List<Cliente> obtenerTodosLosClientes() {
        List<Cliente> listaClientes = new ArrayList<>();
        String sql = "SELECT id_cliente, nombre, primer_ap, segundo_ap, direccion, telefono, email, tipo_cliente "
                   + "FROM clientes ORDER BY primer_ap ASC";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setNombre(rs.getString("nombre"));
                c.setPrimerAp(rs.getString("primer_ap"));
                c.setSegundoAp(rs.getString("segundo_ap"));
                c.setDireccion(rs.getString("direccion"));
                c.setTelefono(rs.getString("telefono"));
                c.setEmail(rs.getString("email"));
                c.setTipoCliente(rs.getString("tipo_cliente"));

                listaClientes.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar clientes" + e.getMessage());
        }
        return listaClientes;
    }
   
   
   public Cliente obtenerClientePorId(int idCliente) {
        String sql = "SELECT id_cliente, nombre, primer_ap, segundo_ap, direccion, telefono, email, tipo_cliente "
                   + "FROM clientes WHERE id_cliente = ?";
        Cliente c = null;
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idCliente);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    c = new Cliente();
                    c.setIdCliente(rs.getInt("id_cliente"));
                    c.setNombre(rs.getString("nombre"));
                    c.setPrimerAp(rs.getString("primer_ap"));
                    c.setSegundoAp(rs.getString("segundo_ap"));
                    c.setDireccion(rs.getString("direccion"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setEmail(rs.getString("email"));
                    c.setTipoCliente(rs.getString("tipo_cliente"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener cliente por ID: " + e.getMessage());
        }
        return c;
    }
    
   
}
