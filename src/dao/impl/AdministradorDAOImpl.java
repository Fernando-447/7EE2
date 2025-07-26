/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import conexion.Conexion;
import dao.interfaces.IAdministadorDAO;
import java.util.ArrayList;
import java.util.List;
import modelo.Administrador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Mr.Robot
 */
public class AdministradorDAOImpl implements IAdministadorDAO {
    @Override
    public List<Administrador> listar () {
        List<Administrador> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM Administrador ORDER BY cveAdm";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            con = Conexion.getConexion();
            ps  = con.prepareStatement(sql);
            rs  = ps.executeQuery();
            
            while (rs.next()) {
                lista.add(mapAdministrador(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al solicitar lista de administradores:  " + e.getMessage());
        } finally {
            cerrar(rs);
            cerrar(ps);
            cerrar(con);
        }
        
        return lista;
    }
    
    private Administrador mapAdministrador(ResultSet rs) {
        Administrador a = null;
        
        try {
            a = new Administrador();
            a.setCveAdm(rs.getByte("cveAdm"));
            a.setNomAdm(rs.getString("nomAdm"));
            a.setApePat(rs.getString("apePat"));
            a.setApeMat(rs.getString("apeMat"));
            a.setNumTraAdm(rs.getShort("numTraAdm"));
            a.setCorreo(rs.getString("correo"));
            a.setContraseña(rs.getString("contraseña"));
            
        } catch (SQLException e) {
            System.out.println("Error al mapear al administrador: " + e.getMessage());
        }
        return a;
    }
    
    private void cerrar(AutoCloseable ac) {
        if (ac != null) {
            try {
                ac.close();
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
