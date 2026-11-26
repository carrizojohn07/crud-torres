package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Modificar {
    public void mod() {
        Scanner entrada = new Scanner(System.in);

        try {
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            System.out.print("Ingrese el código de la compra a modificar: ");
            int cod = entrada.nextInt();

            PreparedStatement ps = conexion.prepareStatement("select * from compra where id = ?");
            ps.setInt(1, cod);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(" Codigo: " + rs.getInt("id") +
                                   "\n Producto: " + rs.getString("producto") +
                                   "\n Cantidad: " + rs.getInt("cantidad") +
                                   "\n Precio: " + rs.getDouble("precio") + "\n");

                entrada.nextLine();
                System.out.print("Nuevo producto: ");
                String producto = entrada.nextLine();
                System.out.print("Nueva cantidad: ");
                int cantidad = entrada.nextInt();
                System.out.print("Nuevo precio: ");
                double precio = entrada.nextDouble();

                ps = conexion.prepareStatement("update compra set producto = ?, cantidad = ?, precio = ? where id = ?");
                ps.setString(1, producto);
                ps.setInt(2, cantidad);
                ps.setDouble(3, precio);
                ps.setInt(4, cod);

                int resultado = ps.executeUpdate();
                if (resultado > 0) {
                    System.out.println("Registro modificado con exito.\n");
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
