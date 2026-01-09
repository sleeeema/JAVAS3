package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection con;

    public static Connection getConnection() {
        if (con == null) {
            try {
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestion_ocp", "root", "");
            } catch (SQLException ex) {
                System.out.println("Erreur de connexion : " + ex.getMessage());
            }
        }
        return con;
    }
}