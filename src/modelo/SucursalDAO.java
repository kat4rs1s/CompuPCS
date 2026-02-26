
package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.util.CConexion;
/**
 *
 * @author Franklin
 */
public class SucursalDAO {
    // 1. LISTAR TODOS LOS REGISTROS DE LAS SUCURSALES
    public List<Sucursal> listar() throws Exception {
        List<Sucursal> lista = new ArrayList<>();
        String sql = "SELECT * FROM Sucursales";

        try (Connection conexion = new CConexion().establecerConexion();
             Statement statement = conexion.createStatement();
             ResultSet result_Set = statement.executeQuery(sql)) {

            while (result_Set.next()) {
                Sucursal s = new Sucursal();
                s.setID_Sucursal(result_Set.getInt("ID_Sucursal"));
                s.setNombre(result_Set.getString("Nombre"));
                s.setDireccion(result_Set.getString("Direccion"));
                s.setTelefono(result_Set.getString("Telefono"));
                lista.add(s);
            }
        }

        return lista;
    }
    
    // 2. BUSCAR UNA SUCURSAL POR SU ID
    public Sucursal buscar(int idSucursal) throws Exception {
        String sql = "SELECT * FROM Sucursales WHERE ID_Sucursal = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, idSucursal);

            try (ResultSet result_Set = prepared_Statement.executeQuery()) {
                if (result_Set.next()) {
                    Sucursal s = new Sucursal();
                    s.setID_Sucursal(result_Set.getInt("ID_Sucursal"));
                    s.setNombre(result_Set.getString("Nombre"));
                    s.setDireccion(result_Set.getString("Direccion"));
                    s.setTelefono(result_Set.getString("Telefono"));
                    return s;
                }
                return null;
            }
        }
    }
    
    // 3. CREAR NUEVA SUCURSAL
    public boolean crear(Sucursal s) throws Exception {
        String sql = "INSERT INTO Sucursales (Nombre, Direccion, Telefono) "
                   + "VALUES (?, ?, ?)";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setString(1, s.getNombre());
            prepared_Statement.setString(2, s.getDireccion());
            prepared_Statement.setString(3, s.getTelefono());

            return prepared_Statement.executeUpdate() > 0;
        }
    }
    
    // 4. ACTUALIZAR SUCURSAL EXISTENTE
    public boolean actualizar(Sucursal s) throws Exception {
        String sql = "UPDATE Sucursales SET "
                   + "Nombre = ?, Direccion = ?, Telefono = ? "
                   + "WHERE ID_Sucursal = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setString(1, s.getNombre());
            prepared_Statement.setString(2, s.getDireccion());
            prepared_Statement.setString(3, s.getTelefono());
            prepared_Statement.setInt(4, s.getID_Sucursal());

            return prepared_Statement.executeUpdate() > 0;
        }
    }
    
    // 5. ELIMINAR SUCURSAL POR SU ID
    public boolean eliminar(int idSucursal) throws Exception {
        String sql = "DELETE FROM Sucursales WHERE ID_Sucursal = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, idSucursal);
            return prepared_Statement.executeUpdate() > 0;
        }
    }
}
