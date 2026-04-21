// Importes necesarios para el programa
import java.sql.*;
import java.util.Scanner;

// Clase Main para la ejecucion del programa
public class Main {
    public static void main(String[] args) {
        // Creacion de un Scanner para pedir el ID del empleado al usuario
        Scanner sc = new Scanner(System.in);

        // Datos para conectarse a la base de datos
        String url = "jdbc:oracle:thin:@//localhost:1521/xe"; // Cambia según tu BD
        String usuario = "JAVA";
        String contraseña = "12345";

        // Solicitar al usuario el ID del empleado que quiere buscar
        System.out.println("Introduce el id del equipo a buscar: ");
        int id = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer del scanner

        // Try-catch con recursos para intentar conectarse
        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña);
             // Objeto Statement para ejecutar consultas SQL
             Statement stmt = conn.createStatement()){

            // Consulta SQL con JOIN para obtener datos del empleado y su departamento
            String sql = "SELECT e.nombre AS empleado_nombre, e.salario, d.nombre AS depto_nombre " +
                    "FROM EMPLEADO e JOIN DEPARTAMENTO d ON d.id = e.departamento_id " +
                    "WHERE e.id = " + id;

            // Ejecutar la consulta y obtener los resultados
            ResultSet rs = stmt.executeQuery(sql);

            // Recorrer los resultados (solo debería haber uno si el ID es único)
            while (rs.next()) {
                String empleado = rs.getString("empleado_nombre");
                double salario = rs.getDouble("salario");
                String departamento = rs.getString("depto_nombre");

                // Mostrar los datos del empleado junto con su departamento
                System.out.println("Datos: ");
                System.out.println("Nombre del empleado: " + empleado);
                System.out.println("Salario: " + salario);
                System.out.println("Nombre del departamento: " + departamento);
            }

        } catch (SQLException e) {
            // Capturar y mostrar cualquier error de base de datos
            System.out.println("Error al mostrar la tabla: " + e.getMessage());
        }

        // Cerrar el Scanner para liberar recursos
        sc.close();
    }
}
