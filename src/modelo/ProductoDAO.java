package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.util.CConexion;

public class ProductoDAO {

    // 1. LISTAR TODOS LOS PRODUCTOS
    public List<Producto> listar() throws Exception {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Productos";
        
        try (Connection conexion = new CConexion().establecerConexion();
             Statement statement = conexion.createStatement();
             ResultSet result_Set = statement.executeQuery(sql)) {

            while (result_Set.next()) {
                Producto p = new Producto();
                p.setID_Producto(result_Set.getInt("ID_Producto"));
                p.setCategoria(result_Set.getString("Categoria"));
                p.setNombre(result_Set.getString("Nombre"));
                p.setMarca(result_Set.getString("Marca"));
                // en la BD la columna es Unidad_Medida, en el POJO es Unidad
                p.setUnidad(result_Set.getString("Unidad_Medida"));
                // en la BD la columna es Cantidad_Por_Unidad, en el POJO es Cantidad
                p.setCantidad(result_Set.getDouble("Cantidad_Por_Unidad"));
                p.setPrecio(result_Set.getDouble("Precio"));
                lista.add(p);
            }
        }
        return lista;
    }

    // 2. BUSCAR PRODUCTO POR ID
    public Producto buscar(int idProducto) throws Exception {
        String sql = "SELECT * FROM Productos WHERE ID_Producto = ?";
        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, idProducto);
            try (ResultSet result_Set = prepared_Statement.executeQuery()) {
                if (result_Set.next()) {
                    Producto p = new Producto();
                    p.setID_Producto(result_Set.getInt("ID_Producto"));
                    p.setCategoria(result_Set.getString("Categoria"));
                    p.setNombre(result_Set.getString("Nombre"));
                    p.setMarca(result_Set.getString("Marca"));
                    p.setUnidad(result_Set.getString("Unidad_Medida"));
                    p.setCantidad(result_Set.getDouble("Cantidad_Por_Unidad"));
                    p.setPrecio(result_Set.getDouble("Precio"));
                    return p;
                }
                return null;
            }
        }
    }

    // 3. CREAR NUEVO PRODUCTO
    public boolean crear(Producto p) throws Exception {
        String sql = "INSERT INTO Productos "
                   + "(Categoria, Nombre, Marca, Unidad_Medida, Cantidad_Por_Unidad, Precio) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setString(1, p.getCategoria());
            prepared_Statement.setString(2, p.getNombre());
            prepared_Statement.setString(3, p.getMarca());
            prepared_Statement.setString(4, p.getUnidad());
            prepared_Statement.setDouble(5, p.getCantidad());
            prepared_Statement.setDouble(6, p.getPrecio());
            return prepared_Statement.executeUpdate() > 0;
        }
    }

    // 4. ACTUALIZAR PRODUCTO EXISTENTE
    public boolean actualizar(Producto p) throws Exception {
        String sql = "UPDATE Productos SET "
                   + "Categoria = ?, "
                   + "Nombre = ?, "
                   + "Marca = ?, "
                   + "Unidad_Medida = ?, "
                   + "Cantidad_Por_Unidad = ?, "
                   + "Precio = ? "
                   + "WHERE ID_Producto = ?";
        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setString(1, p.getCategoria());
            prepared_Statement.setString(2, p.getNombre());
            prepared_Statement.setString(3, p.getMarca());
            prepared_Statement.setString(4, p.getUnidad());
            prepared_Statement.setDouble(5, p.getCantidad());
            prepared_Statement.setDouble(6, p.getPrecio());
            prepared_Statement.setInt(7, p.getID_Producto());
            return prepared_Statement.executeUpdate() > 0;
        }
    }

    // 5. ELIMINAR PRODUCTO POR ID
    public boolean eliminar(int idProducto) throws Exception {
        String sql = "DELETE FROM Productos WHERE ID_Producto = ?";
        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, idProducto);
            return prepared_Statement.executeUpdate() > 0;
        }
    }
}
