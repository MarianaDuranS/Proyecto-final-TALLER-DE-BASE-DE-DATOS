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
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author maria
 */
public class ClienteDAO {
    
    private final ConexionBD conexionBD;

    public ClienteDAO() {
        this.conexionBD = new ConexionBD();
    }
    
    //ALTAS
    public boolean agregarCliente(Cliente c) {
        String sql = "INSERT INTO clientes (nombre, primer_ap, segundo_ap, direccion, telefono, email, tipo_cliente) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);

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
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al agregar cliente"+e.getMessage());
            return false;
        }
    }
    //BAJAS
   public boolean eliminarCliente(int idCliente) {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idCliente);
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente" + e.getMessage());
            return false;
        }
    }
    //CAMBIOS
    public boolean modificarCliente(Cliente c) {
        String sql = "UPDATE clientes SET nombre = ?, primer_ap = ?, segundo_ap = ?, "
                   + "direccion = ?, telefono = ?, email = ?, tipo_cliente = ? "
                   + "WHERE id_cliente = ?";
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);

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
            pstmt.setInt(8, c.getIdCliente());
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            return filasAfectadas > 0;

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
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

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
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.err.println("Error al consultar clientes" + e.getMessage());
        }
        return listaClientes;
    }
   
   
   public Cliente obtenerClientePorId(int idCliente) {
        String sql = "SELECT id_cliente, nombre, primer_ap, segundo_ap, direccion, telefono, email, tipo_cliente "
                   + "FROM clientes WHERE id_cliente = ?";
        Cliente c = null;
        Connection conn = null;
        try {
            conn = conexionBD.getConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idCliente);
            
            ResultSet rs = pstmt.executeQuery();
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
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.err.println("Error al obtener cliente por ID: " + e.getMessage());
        }
        return c;
    }
    
   
}
