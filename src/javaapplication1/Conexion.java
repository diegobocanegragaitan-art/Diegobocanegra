package javaapplication1;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.sql.*;

public class Conexion {

    public static final String url = "jdbc:postgresql://localhost:5433/act";
    public static final String user = "postgres";
    public static final String pass = "1234";

    // =========================
    // CONEXIÓN
    // =========================
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }

    // =========================
    // INSERTAR
    // =========================
    public void insertarDato(String nombre) {
        String sql = "INSERT INTO frutas(nombre) VALUES(?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.executeUpdate();
            System.out.println("Datos guardados");

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    // =========================
    // CONSULTAR (PARA TABLA)
    // =========================
    public ResultSet consultar() {
        ResultSet rs = null;

        try {
            Connection conn = getConnection();
            Statement st = conn.createStatement();
            rs = st.executeQuery("SELECT * FROM frutas");

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }

        return rs;
    }

    // =========================
    // ELIMINAR
    // =========================
    public void borrarDato(int id) {
        String sql = "DELETE FROM frutas WHERE id=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Dato eliminado");

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    // =========================
    // ACTUALIZAR
    // =========================
    public void actualizarDatos(String nombre, int id) {
        String sql = "UPDATE frutas SET nombre=? WHERE id=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Dato actualizado");

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }
}