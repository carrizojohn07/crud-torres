package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Insertar {
    public void ins() {
        Scanner entrada = new Scanner(System.in);

        try {
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            System.out.println("--- Ingresar nueva compra ---");
            System.out.print("Producto: ");
            String producto = entrada.nextLine();
            System.out.print("Cantidad: ");
            int cantidad = entrada.nextInt();
            System.out.print("Precio: ");
            double precio = entrada.nextDouble();

            PreparedStatement ps = conexion.prepareStatement("insert into compra (producto, cantidad, precio) values (?, ?, ?)");
            ps.setString(1, producto);
            ps.setInt(2, cantidad);
            ps.setDouble(3, precio);

            int resultado = ps.executeUpdate();
            if (resultado > 0) {
                System.out.println("Compra registrada con exito.\n");
            } else {
                System.out.println("No se pudo registrar la compra.\n");
            }

            conexion.close();
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
