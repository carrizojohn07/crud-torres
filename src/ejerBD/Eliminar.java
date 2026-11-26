package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Eliminar {
    public void eli() {
        Scanner entrada = new Scanner(System.in);

        try {
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            System.out.print("Ingrese el código de la compra a eliminar: ");
            int cod = entrada.nextInt();

            PreparedStatement ps = conexion.prepareStatement("select * from compra where id = ?");
            ps.setInt(1, cod);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(" Codigo: " + rs.getInt("id") +
                                   "\n Producto: " + rs.getString("producto") +
                                   "\n Cantidad: " + rs.getInt("cantidad") +
                                   "\n Precio: " + rs.getDouble("precio") + "\n");

                ps = conexion.prepareStatement("delete from compra where id = ?");
                ps.setInt(1, cod);

                int resultado = ps.executeUpdate();
                if (resultado > 0) {
                    System.out.println("Compra eliminada con exito.\n");
                }
            } else {
                System.out.println("No existe el registro.\n");
            }

            conexion.close();
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
