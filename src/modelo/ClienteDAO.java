package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.util.CConexion;

/**
 *
 * @author Franklin
 */
public class ClienteDAO {
    
    // 1. LISTAR TODOS LOS CLIENTES
    public List<Cliente> listar() throws Exception {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Clientes";

        try (Connection conexion = new CConexion().establecerConexion();
             Statement statement = conexion.createStatement();
             ResultSet result_Set = statement.executeQuery(sql)) {

            while (result_Set.next()) {
                Cliente c = new Cliente();
                c.setID_Cliente(result_Set.getInt("ID_Cliente"));
                c.setNombres(result_Set.getString("Nombres"));
                c.setApellidos(result_Set.getString("Apellidos"));
                c.setRUC(result_Set.getString("RUC"));
                c.setTelefono(result_Set.getString("Telefono"));
                c.setCorreo(result_Set.getString("Correo"));
                lista.add(c);
            }
        }
        return lista;
    }
    
    // 2. BUSCAR UN CLIENTE POR SU ID
    public Cliente buscar(int idCliente) throws Exception {
        String sql = "SELECT * FROM Clientes WHERE ID_Cliente = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, idCliente);

            try (ResultSet result_Set = prepared_Statement.executeQuery()) {
                if (result_Set.next()) {
                    Cliente c = new Cliente();
                    c.setID_Cliente(result_Set.getInt("ID_Cliente"));
                    c.setNombres(result_Set.getString("Nombres"));
                    c.setApellidos(result_Set.getString("Apellidos"));
                    c.setRUC(result_Set.getString("RUC"));
                    c.setTelefono(result_Set.getString("Telefono"));
                    c.setCorreo(result_Set.getString("Correo"));                    
                    return c;
                }
                return null;
            }
        }
    }
    
    // 3. CREAR NUEVO CLIENTE
    public boolean crear(Cliente c) throws Exception {
        String sql = "INSERT INTO Clientes (Nombres, Apellidos, RUC, Telefono, Correo) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setString(1, c.getNombres());
            prepared_Statement.setString(2, c.getApellidos());
            prepared_Statement.setString(3, c.getRUC());
            prepared_Statement.setString(4, c.getTelefono());
            prepared_Statement.setString(5, c.getCorreo());

            return prepared_Statement.executeUpdate() > 0;
        }
    }
    
    // 4. ACTUALIZAR CLIENTE EXISTENTE
    public boolean actualizar(Cliente c) throws Exception {
        String sql = "UPDATE Clientes SET "
                   + "Nombres = ?, Apellidos = ?, RUC = ?, Telefono = ?, Correo = ? "
                   + "WHERE ID_Cliente = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setString(1, c.getNombres());
            prepared_Statement.setString(2, c.getApellidos());
            prepared_Statement.setString(3, c.getRUC());            
            prepared_Statement.setString(4, c.getTelefono());
            prepared_Statement.setString(5, c.getCorreo());
            prepared_Statement.setInt(6, c.getID_Cliente());

            return prepared_Statement.executeUpdate() > 0;
        }
    }
    
    // 5. ELIMINAR CLIENTE POR SU ID
    public boolean eliminar(int idCliente) throws Exception {
        String sql = "DELETE FROM Clientes WHERE ID_Cliente = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, idCliente);
            return prepared_Statement.executeUpdate() > 0;
        }
    }
}
