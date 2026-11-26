package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Login {
    public boolean ingresar() {
        Scanner entrada = new Scanner(System.in);
        int intentos = 0;

        while (intentos < 3) {
            try {
                Conexion con = new Conexion();
                Connection conexion = con.getConnection();

                System.out.println("=============================");
                System.out.println("           LOGIN             ");
                System.out.println("=============================");
                System.out.print("Usuario: ");
                String usuario = entrada.nextLine();
                System.out.print("Clave: ");
                String clave = entrada.nextLine();

                PreparedStatement ps = conexion.prepareStatement("select * from usuario where usuario = ? and clave = ?");
                ps.setString(1, usuario);
                ps.setString(2, clave);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    System.out.println("Bienvenido " + rs.getString("usuario") + ".\n");
                    conexion.close();
                    return true;
                } else {
                    intentos++;
                    System.out.println("Usuario o clave incorrectos. Intentos restantes: " + (3 - intentos) + "\n");
                }

                conexion.close();
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
                return false;
            }
        }

        System.out.println("Demasiados intentos fallidos.");
        return false;
    }
}
