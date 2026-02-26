package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.util.CConexion;

/**
 *
 * @author Franklin
 */
public class InventarioDAO {
    // 1. LISTAR TODOS LOS REGISTROS DE LOS INVENTARIOS
    public List<Inventario> listar() throws Exception {
        List<Inventario> lista = new ArrayList<>();
        String sql = "SELECT * FROM Inventarios";

        try (Connection conexion = new CConexion().establecerConexion();
             Statement statement = conexion.createStatement();
             ResultSet result_Set = statement.executeQuery(sql)) {

            while (result_Set.next()) {
                Inventario i = new Inventario();
                i.setID_Inventario(result_Set.getInt("ID_Inventario"));
                i.setID_Sucursal(result_Set.getInt("ID_Sucursal"));
                i.setID_Producto(result_Set.getInt("ID_Producto"));
                i.setStock(result_Set.getInt("Stock"));
                lista.add(i);
            }
        }

        return lista;
    }
    
    // 2. BUSCAR UN INVENTARIO POR SU ID
    public Inventario buscar(int idInventario) throws Exception {
        String sql = "SELECT * FROM Inventarios WHERE ID_Inventario = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, idInventario);

            try (ResultSet result_Set = prepared_Statement.executeQuery()) {
                if (result_Set.next()) {
                    Inventario i = new Inventario();
                    i.setID_Inventario(result_Set.getInt("ID_Inventario"));
                    i.setID_Sucursal(result_Set.getInt("ID_Sucursal"));
                    i.setID_Producto(result_Set.getInt("ID_Producto"));
                    i.setStock(result_Set.getInt("Stock"));
                    return i;
                }
                return null;
            }
        }
    }
    
    // 3. CREAR NUEVO INVENTARIO
    public boolean crear(Inventario i) throws Exception {
        String sql = "INSERT INTO Inventarios (ID_Sucursal, ID_Producto, Stock) "
                   + "VALUES (?, ?, ?)";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, i.getID_Sucursal());
            prepared_Statement.setInt(2, i.getID_Producto());
            prepared_Statement.setInt(3, i.getStock());

            return prepared_Statement.executeUpdate() > 0;
        }
    }
    
    // 4. ACTUALIZAR INVENTARIO EXISTENTE
    public boolean actualizar(Inventario i) throws Exception {
        String sql = "UPDATE Inventarios SET "
                   + "ID_Sucursal = ?, ID_Producto = ?, Stock = ? "
                   + "WHERE ID_Inventario = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, i.getID_Sucursal());
            prepared_Statement.setInt(2, i.getID_Producto());
            prepared_Statement.setInt(3, i.getStock());
            prepared_Statement.setInt(4, i.getID_Inventario());

            return prepared_Statement.executeUpdate() > 0;
        }
    }
    
    // 5. ELIMINAR INVENTARIO POR SU ID
    public boolean eliminar(int idInventario) throws Exception {
        String sql = "DELETE FROM Inventarios WHERE ID_Inventario = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, idInventario);
            return prepared_Statement.executeUpdate() > 0;
        }
    }
}
