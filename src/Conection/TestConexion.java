/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conection;

import java.sql.Connection;

public class TestConexion {
    public static void main(String[] args) {
        try {
            Connection conn = ConnectionManager.getConnection();
            if (conn != null) {
                System.out.println("✅ Conexión establecida correctamente");
            } else {
                System.out.println("❌ No se pudo establecer la conexión");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
