package com.mycompany.controlgastoswebf.dao;

import com.mycompany.controlgastoswebf.Conexion;
import com.mycompany.controlgastoswebf.modelo.Gasto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class GastoDAO {

    // GUARDAR GASTO
    public boolean guardarGasto(Gasto gasto) {

        String sql = "INSERT INTO gastos(nombre, categoria, monto, descripcion) VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.getConnection()) {

            // VALIDAR CONEXIÓN
            if (con == null) {
                System.out.println("Error: conexión a la base de datos es null");
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, gasto.getNombre());
                ps.setString(2, gasto.getCategoria());
                ps.setDouble(3, gasto.getMonto());
                ps.setString(4, gasto.getDescripcion());

                ps.executeUpdate();
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 MUESTRA ERROR REAL
            return false;
        }
    }

    // LISTAR GASTOS
    public List<Gasto> listarGastos() {

        List<Gasto> lista = new ArrayList<>();

        String sql = "SELECT * FROM gastos";

        try (Connection con = Conexion.getConnection()) {

            // VALIDAR CONEXIÓN
            if (con == null) {
                System.out.println("Error: conexión a la base de datos es null");
                return lista;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Gasto g = new Gasto(
                            rs.getString("nombre"),
                            rs.getString("categoria"),
                            rs.getDouble("monto"),
                            rs.getString("descripcion")
                    );

                    lista.add(g);
                }
            }

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 TAMBIÉN AQUÍ
        }

        return lista;
    }
}