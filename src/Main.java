import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:oracle:thin:@//localhost:1521/xe"; // Cambia según tu BD
        String usuario = "JAVA";
        String contraseña = "12345";
        System.out.println("Introduce el id del equipo a buscar: ");
        int id = sc.nextInt();
        sc.nextLine();
        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña);
             Statement stmt = conn.createStatement()){

            String sql = "SELECT e.nombre AS empleado_nombre, e.salario, d.nombre AS depto_nombre " +
                    "FROM EMPLEADO e JOIN DEPARTAMENTO d ON d.id = e.departamento_id " +
                    "WHERE e.id = " + id;

            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                String empleado = rs.getString("empleado_nombre");
                double salario = rs.getDouble("salario");
                String departamento = rs.getString("depto_nombre");
                System.out.println("Datos: ");
                System.out.println("Nombre del empleado: " + empleado);
                System.out.println("Salario: " + salario);
                System.out.println("Nombre del departamento: " + departamento);
            }
        } catch (SQLException e) {
            System.out.println("Error al mostrar la tabla: " + e.getMessage());
        }
        sc.close();
    }
}