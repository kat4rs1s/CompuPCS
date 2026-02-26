
package modelo.util;

import java.sql.*;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class CConexion {
    
    Connection conectar = null;
    
    String user = "sa";
    String pass = "1234567";
    String base_de_datos = "TechNova";
    String ip = "localhost";
    String puerto = "1433";
    
    public Connection establecerConexion(){
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            String cadena = "jdbc:sqlserver://"+ip+":"+puerto+";"+"databaseName="+base_de_datos+";"+
                            "encrypt=true;trustServerCertificate=true";
            conectar = DriverManager.getConnection(cadena, user,pass);
            
            //JOptionPane.showMessageDialog(null, "Se conectó correctamente a la base de datos");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR... No se conectó correctamente a la base de datos");
        }
        return conectar;
    }
    
}
