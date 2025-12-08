/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases_DAO;

import Clases_Conexion.Conexion;
import Clases_Modelo.Vehiculos;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jonat
 */
public class DAO_Vehiculo {
    public List<Vehiculos> listar() {
        List<Vehiculos> lista = new ArrayList<>();
        
        String sql = "{call sp_listar_vehiculos()}";
        
        Connection con = Conexion.getConexion();
        
        try {
            CallableStatement cs = con.prepareCall(sql);
            ResultSet rs = cs.executeQuery();
            
            while (rs.next()) {
                Vehiculos v = new Vehiculos();
                v.setIdVehiculos(rs.getString("id_vehiculos"));
                v.setCodInterno(rs.getString("cod_interno"));
                v.setCodigo(rs.getString("codigo"));
                v.setMarca(rs.getString("marca"));
                v.setModelo(rs.getString("modelo"));
                v.setClase(rs.getString("clase"));
                v.setAñoFabricacion(rs.getInt("año_fabricacion")); 
                v.setNroMotor(rs.getString("nro_motor"));
                v.setNroChasis(rs.getString("nro_chasis"));
                
                lista.add(v);
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error al listar con SP: " + e.toString());
        }
        return lista;
    }
    public boolean registrar(Vehiculos v) {
        String sql = "{call sp_registrar_vehiculo(?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        Connection con = Conexion.getConexion();

        try {
            CallableStatement cs = con.prepareCall(sql);

            cs.setString(1, v.getIdVehiculos());
            cs.setString(2, v.getCodInterno());
            cs.setString(3, v.getCodigo());
            cs.setString(4, v.getMarca());
            cs.setString(5, v.getModelo());
            cs.setString(6, v.getClase());
            cs.setInt(7, v.getAñoFabricacion());
            cs.setString(8, v.getNroMotor());
            cs.setString(9, v.getNroChasis());

            cs.execute();

            con.close();
            return true; 

        } catch (SQLException e) {
            System.err.println("Error al registrar: " + e.toString());
            return false; 
        }
    }
    public boolean modificar(Vehiculos v) {
        String sql = "{call sp_actualizar_vehiculo(?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        Connection con = Conexion.getConexion();

        try {
            java.sql.CallableStatement cs = con.prepareCall(sql);

            cs.setString(1, v.getIdVehiculos());
            cs.setString(2, v.getCodInterno());
            cs.setString(3, v.getCodigo());
            cs.setString(4, v.getMarca());
            cs.setString(5, v.getModelo());
            cs.setString(6, v.getClase());
            cs.setInt(7, v.getAñoFabricacion());
            cs.setString(8, v.getNroMotor());
            cs.setString(9, v.getNroChasis());

            int filasAfectadas = cs.executeUpdate();

            con.close();

            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al modificar: " + e.toString());
            return false;
        }
    }
    public boolean eliminar(String id) {
    String sql = "{call sp_eliminar_vehiculo(?)}";
    Connection con = Conexion.getConexion();
    
    try {
        java.sql.CallableStatement cs = con.prepareCall(sql);
        cs.setString(1, id); 
        
        int filasAfectadas = cs.executeUpdate();
        
        con.close();
        
        return filasAfectadas > 0;
        
    } catch (SQLException e) {
        System.err.println("Error al eliminar: " + e.toString());
        return false;
    }
    }
    public List<Vehiculos> buscar(String texto) {
    List<Vehiculos> lista = new ArrayList<>();
    String sql = "{call sp_buscar_vehiculo_filtro(?)}";
    
    Connection con = Conexion.getConexion();
    
    try {
        java.sql.CallableStatement cs = con.prepareCall(sql);
        cs.setString(1, texto); 
        
        ResultSet rs = cs.executeQuery();
        
        while (rs.next()) {
            Vehiculos v = new Vehiculos();
            v.setIdVehiculos(rs.getString("id_vehiculos"));
            v.setCodInterno(rs.getString("cod_interno"));
            v.setCodigo(rs.getString("codigo"));
            v.setMarca(rs.getString("marca"));
            v.setModelo(rs.getString("modelo"));
            v.setClase(rs.getString("clase"));
            v.setAñoFabricacion(rs.getInt("año_fabricacion"));
            v.setNroMotor(rs.getString("nro_motor"));
            v.setNroChasis(rs.getString("nro_chasis"));
            
            lista.add(v);
        }
        con.close();
    } catch (SQLException e) {
        System.err.println("Error al buscar: " + e.toString());
    }
    return lista;
}
}

