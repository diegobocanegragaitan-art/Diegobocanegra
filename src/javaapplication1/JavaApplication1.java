package JavaApplication1;

import java.sql.*;
import java.util.Scanner;

public class JavaApplication1 {

    // =========================
    // DATOS DE CONEXIÓN
    // =========================
    public static final String url = "jdbc:postgresql://localhost:5433/act";
    public static final String user = "postgres";
    public static final String pass = "1234";

    // =========================
    // CONEXIÓN
    // =========================
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }

    // =========================
    // INSERTAR
    // =========================
    public static void insertarDato(String nombre) {
        String sql = "INSERT INTO frutas(nombre) VALUES(?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.executeUpdate();
            System.out.println("✔ Datos guardados");

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // =========================
    // MOSTRAR
    // =========================
    public static void mostrarDatos() {
        String sql = "SELECT * FROM frutas";

        try {
            Connection conn = getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");

                System.out.println("ID: " + id + " | Nombre: " + nombre);
            }

            rs.close();
            st.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // =========================
    // ELIMINAR
    // =========================
    public static void borrarDato(int id) {
        String sql = "DELETE FROM frutas WHERE id=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✔ Dato eliminado");

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // =========================
    // ACTUALIZAR
    // =========================
    public static void actualizarDatos(String nombre, int id) {
        String sql = "UPDATE frutas SET nombre=? WHERE id=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("✔ Dato actualizado");

        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // =========================
    // MAIN (MENÚ)
    // =========================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENU CRUD ---");
            System.out.println("1. Insertar");
            System.out.println("2. Mostrar");
            System.out.println("3. Eliminar");
            System.out.println("4. Actualizar");
            System.out.println("5. Salir");
            System.out.print("Seleccione: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Digite nombre: ");
                    String nombre = sc.nextLine();
                    insertarDato(nombre);
                    break;

                case 2:
                    mostrarDatos();
                    break;

                case 3:
                    System.out.print("Digite ID a eliminar: ");
                    int idEliminar = sc.nextInt();
                    borrarDato(idEliminar);
                    break;

                case 4:
                    System.out.print("Digite ID a actualizar: ");
                    int idActualizar = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();

                    actualizarDatos(nuevoNombre, idActualizar);
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 5);

        sc.close();
    }
}