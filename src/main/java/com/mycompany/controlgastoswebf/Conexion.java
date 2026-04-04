package com.mycompany.controlgastoswebf;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConnection() {
        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/control_gastos";
            String user = "root";
            String password = "Aa7847645."; // 👈 TU CONTRASEÑA AQUÍ

            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);

            System.out.println("Conexión exitosa");

        } catch (Exception e) {
            System.out.println("Error de conexión:");
            e.printStackTrace(); // 👈 MUY IMPORTANTE PARA VER ERRORES
        }

        return con;
    }
}