/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;

/**
 *
 * @author Mr.Robot
 */
public class TestConexion {
    public static void main(String[] args) {
        Connection con = Conexion.getConexion();
        if (con != null) {
            System.out.println("Conexión exitosa ✅");
        } else {
            System.out.println("No se pudo conectar ❌");
        }
    }
}